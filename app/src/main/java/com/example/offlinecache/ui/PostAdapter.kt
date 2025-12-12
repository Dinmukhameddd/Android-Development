package com.example.offlinecache.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.offlinecache.R
import com.example.offlinecache.data.local.PostEntity

class PostAdapter : RecyclerView.Adapter<PostAdapter.VH>() {

    private var items: List<PostEntity> = emptyList()
    private var fromCache: Boolean = false

    fun submit(posts: List<PostEntity>, fromCache: Boolean) {
        this.items = posts
        this.fromCache = fromCache
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return VH(v)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position], fromCache)
    }

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.postTitle)
        private val body: TextView = itemView.findViewById(R.id.postBody)
        private val source: TextView = itemView.findViewById(R.id.postSource)

        fun bind(post: PostEntity, fromCache: Boolean) {
            title.text = "#${post.id}  ${post.title}"
            body.text = post.body
            source.text = if (fromCache) "Source: CACHE" else "Source: ONLINE"
        }
    }
}
