package com.example.gramavasathi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class FarmListActivity : AppCompatActivity() {

    private lateinit var dbRef: DatabaseReference
    private lateinit var adapter: FarmAdapter
    private var farmList = mutableListOf<Farm>()
    private var filteredList = mutableListOf<Farm>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_farm_list)

        val rvFarms = findViewById<RecyclerView>(R.id.rvFarms)
        val searchView = findViewById<SearchView>(R.id.searchView)

        rvFarms.layoutManager = LinearLayoutManager(this)
        adapter = FarmAdapter(filteredList)
        rvFarms.adapter = adapter

        dbRef = FirebaseDatabase.getInstance().getReference("Farms")
        
        loadFarms()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })
    }

    private fun loadFarms() {
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                farmList.clear()
                if (snapshot.exists()) {
                    for (farmSnap in snapshot.children) {
                        val farm = farmSnap.getValue(Farm::class.java)
                        if (farm != null) farmList.add(farm)
                    }
                } else {
                    // Seed initial data if empty
                    seedData()
                }
                filteredList.clear()
                filteredList.addAll(farmList)
                adapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    private fun seedData() {
        val initialFarms = listOf(
            Farm("f1", "Halli Mane Farm", "Traditional village experience", "Cow Milking, Field Plowing", "farm1"),
            Farm("f2", "Green Valley Stay", "Eco-friendly organic stay", "Birdwatching, Local Cooking", "farm2"),
            Farm("f3", "Sunrise Agro Stay", "Watch the sunrise over fields", "Trekking, Bullock Cart Ride", "farm1")
        )
        for (f in initialFarms) {
            dbRef.child(f.id).setValue(f)
        }
    }

    private fun filter(query: String?) {
        val q = query?.lowercase() ?: ""
        filteredList.clear()
        if (q.isEmpty()) {
            filteredList.addAll(farmList)
        } else {
            for (farm in farmList) {
                if (farm.name.lowercase().contains(q) || farm.activities.lowercase().contains(q)) {
                    filteredList.add(farm)
                }
            }
        }
        adapter.notifyDataSetChanged()
    }

    data class Farm(
        val id: String = "",
        val name: String = "",
        val description: String = "",
        val activities: String = "",
        val image: String = "" // Placeholder for drawable name
    )

    class FarmAdapter(private val list: List<Farm>) : RecyclerView.Adapter<FarmAdapter.FarmViewHolder>() {
        class FarmViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val name: TextView = itemView.findViewById(R.id.txtFarmName)
            val activities: TextView = itemView.findViewById(R.id.txtActivities)
            val desc: TextView = itemView.findViewById(R.id.txtFarmDesc)
            val btn: Button = itemView.findViewById(R.id.btnDetails)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FarmViewHolder {
            val v = LayoutInflater.from(parent.context).inflate(R.layout.item_farm, parent, false)
            return FarmViewHolder(v)
        }

        override fun onBindViewHolder(holder: FarmViewHolder, position: Int) {
            val farm = list[position]
            holder.name.text = farm.name
            holder.activities.text = "Activities: ${farm.activities}"
            holder.desc.text = farm.description
            holder.btn.setOnClickListener {
                val intent = Intent(it.context, FarmDetailActivity::class.java)
                intent.putExtra("farmName", farm.name)
                intent.putExtra("farmDesc", farm.description)
                it.context.startActivity(intent)
            }
        }
        override fun getItemCount(): Int = list.size
    }
}