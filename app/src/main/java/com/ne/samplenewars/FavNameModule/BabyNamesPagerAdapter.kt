package com.ne.samplenewars.FavNameModule

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
/*
  Roman Urdu:
  Ye ViewPager ke liye adapter hai jo 2 fragments return karta hai.
*/

class BabyNamesPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 2
    override fun createFragment(position: Int): Fragment =
        if (position == 0) SuffFragment() else FavFragment()
}
