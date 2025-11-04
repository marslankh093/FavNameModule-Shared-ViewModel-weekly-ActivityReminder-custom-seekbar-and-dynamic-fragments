package com.ne.samplenewars.FavNameModule

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayoutMediator
import com.ne.samplenewars.databinding.ActivityNamesBinding
/*
  Roman Urdu:
  Ye main activity ViewPager aur TabLayout set karti hai.
  2 tabs hain: "Suff Names" aur "Fav Names".
*/
class ActivityNames : AppCompatActivity() {
    private lateinit var binding: ActivityNamesBinding
    private val viewModel: SharedNamesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNamesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = BabyNamesPagerAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, pos ->
            tab.text = if (pos == 0) "Suff Names" else "Fav Names"
        }.attach()
    }
}
