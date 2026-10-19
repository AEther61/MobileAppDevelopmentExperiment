package com.example.experiment1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * 实验三 · 5. 使用 RecyclerView 实现列表视图效果
 *
 * 列表项 = 图片 + 名称。点击某一项就往数据源末尾追加一条相同记录，
 * 用 notifyItemInserted 做局部刷新，保证滚动和点击位置都不错位。
 */
class RecyclerViewActivity : ComponentActivity() {

    private val items = defaultAnimals.toMutableList()
    private lateinit var adapter: AnimalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycler_view)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        adapter = AnimalAdapter(items) { position ->
            items.add(items[position].copy())
            adapter.notifyItemInserted(items.size - 1)
            recyclerView.scrollToPosition(items.size - 1)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}

private class AnimalAdapter(
    private val items: List<Animal>,
    private val onClick: (Int) -> Unit,
) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    class AnimalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.ivImage)
        val name: TextView = view.findViewById(R.id.tvName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recycler_animal, parent, false)
        return AnimalViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        val animal = items[position]
        holder.image.setImageResource(animal.imageRes)
        holder.name.text = animal.name

        holder.itemView.setOnClickListener {
            // 用 bindingAdapterPosition 而不是闭包里的 position，列表增删后也点得对
            val currentPosition = holder.bindingAdapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                onClick(currentPosition)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}
