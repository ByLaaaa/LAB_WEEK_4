package com.example.lab_week_04

import android.content.Context
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

val TABS_TITLES = listOf(
    R.string.starbucks_title,
    R.string.janjijiwa_title,
    R.string.kopikenangan_title,
)

// List of description string resources for the assignment
val TABS_DESCRIPTIONS = listOf(
    R.string.starbucks_desc,
    R.string.janjijiwa_desc,
    R.string.kopikenangan_desc,
)

class CafeAdapter(
    private val context: Context, // Pass context to get strings
    fragmentManager: FragmentManager,
    lifecycle: Lifecycle
) : FragmentStateAdapter(fragmentManager, lifecycle) {

    override fun getItemCount(): Int {
        return TABS_TITLES.size
    }

    override fun createFragment(position: Int): Fragment {
        // Get the description string using the context
        val description = context.getString(TABS_DESCRIPTIONS[position])
        // Create a new instance of CafeDetailFragment with the correct description
        return CafeDetailFragment.newInstance(description)
    }
}