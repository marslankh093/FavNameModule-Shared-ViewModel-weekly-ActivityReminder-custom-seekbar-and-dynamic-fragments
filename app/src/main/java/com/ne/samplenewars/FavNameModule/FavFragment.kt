package com.ne.samplenewars.FavNameModule

import android.os.Bundle
import android.util.Log
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.ne.samplenewars.databinding.FragmentListBinding

/*
  Roman Urdu:
  Ye fragment Fav tab show karta hai jahan favourite names dikhte hain.
  Heart pe click karne se wo naam Fav table se delete hota hai.
*/

class FavFragment : Fragment() {
    private lateinit var binding: FragmentListBinding
    private val viewModel: SharedNamesViewModel by activityViewModels()
    private lateinit var adapter: NamesAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentListBinding.inflate(inflater, container, false)
        adapter = NamesAdapter("fav") { id, name ->
            viewModel.deleteFromFav(id)
            Log.d("FAV_LOG", "$name Fav se delete hua ❌")
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.favNames.observe(viewLifecycleOwner) {
            adapter.setFavList(it)
        }

        viewModel.loadFavNames()
        return binding.root
    }
}
