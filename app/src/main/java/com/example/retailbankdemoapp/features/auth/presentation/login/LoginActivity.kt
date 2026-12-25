package com.example.retailbankdemoapp.features.auth.presentation.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.retailbankdemoapp.R
import com.example.retailbankdemoapp.databinding.ActivityLoginBinding
import com.example.retailbankdemoapp.features.home.presentation.HomeActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    private var isSessionCheckComplete = false

    override fun onCreate(savedInstanceState: Bundle?) {

        val splashScreen = installSplashScreen()

        splashScreen.setKeepOnScreenCondition {
            !isSessionCheckComplete
        }
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        observeSessionCheck()
        setupListeners()
        observeUiState()
        observeUiNavigation()
    }

    private fun observeSessionCheck() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                isSessionCheckComplete = state.isSessionCheckComplete
                if (state.isLoggedIn) {
                    navigateToHome()
                }
            }
        }
    }

    private fun setupListeners() {

        binding.btnLogin.setOnClickListener {

            viewModel.onEvent(
                LoginUiEvent.LoginClicked(
                    username = binding.etUsername.text.toString().trim(),
                    password = binding.etPassword.text.toString()
                )
            )
        }

        binding.etUsername.doAfterTextChanged {
            binding.tilUsername.error = null
        }

        binding.etPassword.doAfterTextChanged {
            binding.tilPassword.error = null
        }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.uiState.collect { state ->

                    binding.progressBar.isVisible = state.isLoading

                    binding.btnLogin.isEnabled = !state.isLoading

                    binding.btnLogin.text = getString(
                        if (state.isLoading) R.string.logging_in
                        else R.string.login
                    )

                    binding.tilUsername.error = state.usernameError

                    binding.tilPassword.error = state.passwordError

                    binding.tvLoginError.text = state.loginError

                    binding.tvLoginError.isVisible =
                        !state.loginError.isNullOrBlank()
                }
            }
        }
    }

    private fun observeUiNavigation() {

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.uiEffect.collect { effect ->

                    when (effect) {

                        LoginUiEffect.NavigateToHome -> {
                            navigateToHome()
                        }
                    }
                }
            }
        }
    }

    private fun navigateToHome() {

        val intent = Intent(this, HomeActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        startActivity(intent)
        finish()
    }
}
