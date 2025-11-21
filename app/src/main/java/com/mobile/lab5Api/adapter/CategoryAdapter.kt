package com.mobile.lab5Api.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mobile.lab5Api.R
import com.mobile.lab5Api.model.Category

class CategoryAdapter(
    private val context: Context,
    private val array: List<Category>
) : RecyclerView.Adapter<CategoryAdapter.MyViewHolder>() {

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val images: ImageView = itemView.findViewById(R.id.image_cate)
        val tenSp: TextView = itemView.findViewById(R.id.tvNameCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val category = array[position]

        holder.tenSp.text = category.name

        Glide.with(context)
            .load(category.images)
            .override(200, 300)
            .centerCrop()
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_foreground)
            .into(holder.images)

    }

    override fun getItemCount(): Int = array.size
}

