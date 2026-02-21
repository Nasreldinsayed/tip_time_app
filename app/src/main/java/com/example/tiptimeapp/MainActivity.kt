package com.example.tiptimeapp

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tiptimeapp.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import kotlin.math.floor

class MainActivity : AppCompatActivity() {
    private var total = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        total = savedInstanceState?.getDouble("total") ?: 0.0
        binding.tipAmount.text = "Tip Amount: $${total.toString()}"


        binding.calculateButton.setOnClickListener {

            val cost = binding.costOfServiceEditText.text.toString().toDouble()

            val checked = binding.groupRadioButton.checkedRadioButtonId
            val tip = when (checked) {
                R.id.option_amazing -> .2
                R.id.option_good -> .18
                else -> .15
            }

            total = cost * tip

            if (binding.roundUpSwitch.isChecked)

                total = floor(total)

            binding.tipAmount.text = "Tip Amount: $$total"

            Snackbar
                .make(binding.root, "Reset", BaseTransientBottomBar.LENGTH_LONG)
                .setAction("reset") {
                    binding.costOfServiceEditText.text?.clear()
                    binding.groupRadioButton.check(R.id.option_amazing)
                    binding.roundUpSwitch.isChecked = true
                    binding.tipAmount.text = "Tip Amount"


                }

                .show()

        }


    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total", total)

    }

}