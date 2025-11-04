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
  Ye fragment Suff tab show karta hai jahan saare names aate hain.
  Heart pe click karne se wo naam Fav table me add hota hai.
*/

class SuffFragment : Fragment() {
    private lateinit var binding: FragmentListBinding
    private val viewModel: SharedNamesViewModel by activityViewModels()
    private lateinit var adapter: NamesAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentListBinding.inflate(inflater, container, false)
        adapter = NamesAdapter("suff") { _, name ->
            viewModel.addToFav(name)
            Log.d("SUFF_LOG", "$name Fav me add hua ❤️")
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.suffNames.observe(viewLifecycleOwner) {
            adapter.setSuffList(it)
        }

        viewModel.loadSuffNames()
        return binding.root
    }
}
