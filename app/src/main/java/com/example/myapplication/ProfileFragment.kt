package com.example.myapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.FragmentProfileBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

class ProfileFragment : Fragment() {

    lateinit var binding : FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

        userUIDTV.text = Firebase.auth.currentUser!!.uid

        logOutBtn.setOnClickListener {
            Firebase.auth.signOut()
            parentFragmentManager
                .beginTransaction()
                .replace(R.id.main, LoginFragment())
                .commit()
        }


        profileLoadImageBtn.setOnClickListener {

            val url = profileUrlET.text.toString()

            Glide.with(requireContext())
                .load(url)
                .centerCrop()
                .into(profileImageView)

        }


    }

}