package com.example.jupiter_mirna.Message

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import com.example.jupiter_mirna.R
import androidx.appcompat.app.AppCompatActivity
import com.example.jupiter_mirna.Message.tutorial.TutorialMessageActivity
import com.example.jupiter_mirna.databinding.FragmentMessageBinding


class MessageFragment : Fragment() {

    private var _binding: FragmentMessageBinding? = null
    private val binding get() = _binding!!
    private val messageList = listOf(
        MessageModel("Alya", "Halo! Apa kabar?", "https://ui-avatars.com/api/?name=Alya&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "10:30 AM"),
        MessageModel("Budi", "Sudah makan?", "https://ui-avatars.com/api/?name=Budi&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "11:15 AM"),
        MessageModel("Citra", "Jangan lupa tugasnya ya!", "https://ui-avatars.com/api/?name=Citra&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "12:45 PM"),
        MessageModel("Dika", "Besok kita rapat jam 9", "https://ui-avatars.com/api/?name=Dika&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "1:20 PM"),
        MessageModel("Eka", "Nice job kemarin!", "https://ui-avatars.com/api/?name=Eka&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "2:10 PM"),
        MessageModel("Fajar", "Lagi ngapain?", "https://ui-avatars.com/api/?name=Fajar&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "3:05 PM"),
        MessageModel("Gita", "Boleh minta tolong?", "https://ui-avatars.com/api/?name=Gita&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "4:00 PM"),
        MessageModel("Hana", "Lihat email ya", "https://ui-avatars.com/api/?name=Hana&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "5:30 PM"),
        MessageModel("Irfan", "Oke noted", "https://ui-avatars.com/api/?name=Irfan&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "6:45 PM"),
        MessageModel("Joko", "Sampai jumpa besok", "https://ui-avatars.com/api/?name=Joko&background=B5552B&color=FFFFFF&rounded=true&size=128", timestamp = "7:15 PM")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentMessageBinding.inflate(inflater, container, false)

        return binding.root



    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.apply {
            title = "Message"

            setHasOptionsMenu(true)
        }
        val adapter = MessageAdapter( context = requireContext(), Messages = messageList)
        binding.listMessageItems.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.message_toolbar_menu, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_tutorial -> {
                val intent = Intent(requireContext(), TutorialMessageActivity::class.java)
                startActivity(intent)
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}