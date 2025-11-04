package com.ne.samplenewars.FavNameModule

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ne.samplenewars.R
import com.ne.samplenewars.databinding.ItemNameBinding

/*
  Roman Urdu:
  Ye ek hi adapter dono fragments me use ho raha hai.
  "type" ke zariye decide hota hai ke ye Suff tab hai ya Fav tab.
*/

class NamesAdapter(
    private val type: String, // "suff" ya "fav"
    private val onHeartClick: (Long, String) -> Unit
) : RecyclerView.Adapter<NamesAdapter.NameViewHolder>() {

    private var suffList: List<SuffName> = emptyList()
    private var favList: List<FavName> = emptyList()

    fun setSuffList(list: List<SuffName>) {
        suffList = list
        notifyDataSetChanged()
    }

    fun setFavList(list: List<FavName>) {
        favList = list
        notifyDataSetChanged()
    }

    class NameViewHolder(val binding: ItemNameBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NameViewHolder {
        val binding = ItemNameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NameViewHolder, position: Int) {
        with(holder.binding) {
            if (type == "suff") {
                val item = suffList[position]
                nameText.text = item.name
                heartIcon.setImageResource(R.drawable.ic_heart_outline)
                heartIcon.setOnClickListener { onHeartClick(item.id, item.name) }
            } else {
                val item = favList[position]
                nameText.text = item.name
                heartIcon.setImageResource(R.drawable.ic_heart_filled)
                heartIcon.setOnClickListener { onHeartClick(item.id, item.name) }
            }
        }
    }

    override fun getItemCount(): Int = if (type == "suff") suffList.size else favList.size
}
