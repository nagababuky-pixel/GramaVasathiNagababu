package com.example.gramavasathi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExperienceListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_experience_list)

        val rvExperiences = findViewById<RecyclerView>(R.id.rvExperiences)
        rvExperiences.layoutManager = LinearLayoutManager(this)

        val experiences = listOf(
            Experience(getString(R.string.exp_cow_milking), getString(R.string.exp_cow_milking_desc)),
            Experience(getString(R.string.exp_field_plowing), getString(R.string.exp_field_plowing_desc)),
            Experience(getString(R.string.exp_local_cooking), getString(R.string.exp_local_cooking_desc))
        )

        rvExperiences.adapter = ExperienceAdapter(experiences)
    }

    data class Experience(val title: String, val description: String)

    class ExperienceAdapter(private val list: List<Experience>) :
        RecyclerView.Adapter<ExperienceAdapter.ExpViewHolder>() {

        class ExpViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val txtTitle: TextView = itemView.findViewById(R.id.txtExpTitle)
            val txtDesc: TextView = itemView.findViewById(R.id.txtExpDesc)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_experience, parent, false)
            return ExpViewHolder(view)
        }

        override fun onBindViewHolder(holder: ExpViewHolder, position: Int) {
            val exp = list[position]
            holder.txtTitle.text = exp.title
            holder.txtDesc.text = exp.description
        }

        override fun getItemCount(): Int = list.size
    }
}