package com.example.medicare

import android.os.Binder
import android.os.Bundle
import android.os.PersistableBundle
import android.renderscript.ScriptGroup.Binding
import android.view.View
import android.view.inputmethod.InputBinding
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class Doctor_Info : AppCompatActivity() {
    private lateinit var binding: Doctor_Info
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doctor)
    }
}