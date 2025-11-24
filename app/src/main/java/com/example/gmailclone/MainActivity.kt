package com.example.gmailclone

import android.graphics.Color
import android.os.Bundle
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gmailclone.databinding.ActivityMainBinding
import java.util.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var emailAdapter: EmailAdapter
    private val emailList = mutableListOf<Email>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        createMockData()

        emailAdapter = EmailAdapter(emailList)
        binding.recyclerView.adapter = emailAdapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        binding.btnMenu.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.menu_nav, popup.menu)
            popup.show()
        }

        binding.etSearch.setOnClickListener {
            Toast.makeText(this, "Start searching...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun createMockData() {
        val senders = listOf("Edurila.com", "Chris Abad", "Tuto.com", "Support", "Matt from Ionic", "Google Cloud", "Facebook", "LinkedIn")
        val subjects = listOf(
            "$19 Only (First 10 spots)",
            "Help make Campaign Monitor better",
            "8h de formation gratuite",
            "Société Ovh : suivi de vos services",
            "The New Ionic Creator Is Here!",
            "Google Cloud Platform Update",
            "You have a new friend request",
            "Someone viewed your profile"
        )
        val times = listOf("12:34 PM", "11:22 AM", "11:04 AM", "10:26 AM", "09:00 AM", "Yesterday", "Yesterday", "May 15")
        val random = Random()

        for (i in 0 until 15) { // Tạo 15 email giả
            val sender = senders[i % senders.size]
            val color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256))

            emailList.add(
                Email(
                    sender = sender,
                    subject = subjects[i % subjects.size],
                    summary = "This is a preview of the email content that is long enough to be truncated...",
                    time = times[i % times.size],
                    color = color
                )
            )
        }
    }
}