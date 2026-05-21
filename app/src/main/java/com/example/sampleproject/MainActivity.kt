package com.example.sampleproject

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.sampleproject.databinding.ActivityMainBinding
import com.example.sampleproject.datamanager.RetrofitApiClient

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var quoteDialog: QuoteAlertDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val apiService = RetrofitApiClient.api
        val factory = MainViewModelFactory(apiService)

        viewModel = ViewModelProvider(this, factory)[MainViewModel::class.java]
        quoteDialog = QuoteAlertDialog(this)

        binding.buttonQue.isEnabled = false
        binding.buttonA.isEnabled = false
        binding.buttonH.isEnabled = false
        binding.tvLoading.visibility = View.VISIBLE

        viewModel.quote.observe(this) { quote ->
            if (quote != null) {
                binding.buttonQue.isEnabled = true
                binding.buttonA.isEnabled = true
                binding.buttonH.isEnabled = true
                binding.tvLoading.visibility = View.GONE
            } else {
                binding.tvLoading.text = "Failed to load. Please restart the app."
            }
        }

        setClickListeners()
    }

    private fun setClickListeners() {

        binding.buttonQue.setOnClickListener {
            quoteDialog.show(viewModel.quote.value?.queData ?: "No Data")
        }

        binding.buttonA.setOnClickListener {
            quoteDialog.show(viewModel.quote.value?.aData ?: "No Data")
        }

        binding.buttonH.setOnClickListener {
            quoteDialog.show(viewModel.quote.value?.hData ?: "No Data")
        }
    }
}