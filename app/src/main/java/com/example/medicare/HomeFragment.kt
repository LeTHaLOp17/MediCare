package com.example.medicare

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.View.inflate
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class HomeFragment : Fragment(){


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find the CardView by its ID
        val yourCardView: CardView = view.findViewById(R.id.medi_1)

        // Set click listener for the CardView
        yourCardView.setOnClickListener {
            // Create the Intent
            val intent = Intent(activity, Medicine_Info::class.java)
            // Start the activity
            startActivity(intent)
        }




        val yourCardView2: CardView = view.findViewById(R.id.doc_2)
        yourCardView2.setOnClickListener {
            // Create the Intent
            val intent = Intent(activity, Doctor_Info::class.java)
            // Start the activity
            startActivity(intent)
        }
    }
}