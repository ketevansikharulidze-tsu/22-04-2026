package com.example.myapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.myapplication.databinding.FragmentRegisterBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class RegisterFragment : Fragment() {

    lateinit var binding : FragmentRegisterBinding

    private val auth = Firebase.auth
//    private val auth2 = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRegisterBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

        registerBtn.setOnClickListener {

            val email = registerEmailET.text.toString()
            val password = registerPasswordET.text.toString()

            if (email.isNullOrEmpty() || password.isEmpty() || password.contains(' ')
                || !email.contains('@')){
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener {
                if (it.isSuccessful){
                    loadFragment(LoginFragment())
                } else {
                    Toast.makeText(requireContext(), "Error: ${
                        it.exception?.message
                    }", Toast.LENGTH_SHORT).show()
                }
            }
        }

        registerLoginBtn.setOnClickListener {
            loadFragment(LoginFragment())
        }

    }

    private fun loadFragment(f: Fragment){
        parentFragmentManager
            .beginTransaction()
            .replace(R.id.main, f)
            .commit()
    }
}