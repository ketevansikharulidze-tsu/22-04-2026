package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.databinding.FragmentLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    lateinit var binding: FragmentLoginBinding

    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

        loginBtn.setOnClickListener {

            val email = loginEmailET.text.toString()
            val password = loginPasswordET.text.toString()

            if (email.isNullOrEmpty() || password.isEmpty()){
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { res ->
                if (res.isSuccessful){
                    loadFragment(ProfileFragment())
                } else {
                    Log.d("error","Error: ${res.exception?.message}")
                }
            }

        }

        loginForgotPasswordTV.setOnClickListener {
            loadFragment(ForgotPasswordFragment())
        }

        loginRegisterBtn.setOnClickListener {
            loadFragment(RegisterFragment())
        }
    }

    private fun loadFragment(f: Fragment){
        parentFragmentManager
            .beginTransaction()
            .replace(R.id.main, f)
            .commit()
    }
}