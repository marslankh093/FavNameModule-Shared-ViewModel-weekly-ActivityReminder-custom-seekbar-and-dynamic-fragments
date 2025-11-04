package com.ne.samplenewars

import android.os.Bundle
import android.util.Log
import android.widget.SeekBar
import androidx.appcompat.app.AppCompatActivity
import com.ne.samplenewars.databinding.ActivitySeekBinding


/*
  Roman Urdu:
  Ye activity custom seekbar aur plus/minus buttons handle karti hai.
  Value 1 se 100 ke darmiyan rehti hai.
*/

class ActivitySeek : AppCompatActivity() {

    private lateinit var binding: ActivitySeekBinding
    private var currentValue = 1  // starting value

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySeekBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Seekbar setup
        binding.customSeekBar.progress = currentValue
        binding.valueText.text = currentValue.toString()

        // SeekBar listener
        binding.customSeekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                currentValue = progress.coerceIn(1, 100)
                binding.valueText.text = currentValue.toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                Log.d("SEEK_LOG", "Current Kick Count: $currentValue ✅")
            }
        })

        // Minus button
        binding.btnMinus.setOnClickListener {
            if (currentValue > 1) {
                currentValue--
                binding.customSeekBar.progress = currentValue
                binding.valueText.text = currentValue.toString()
                Log.d("SEEK_LOG", "Kick count decreased: $currentValue ❌")
            }
        }

        // Plus button
        binding.btnPlus.setOnClickListener {
            if (currentValue < 100) {
                currentValue++
                binding.customSeekBar.progress = currentValue
                binding.valueText.text = currentValue.toString()
                Log.d("SEEK_LOG", "Kick count increased: $currentValue ❤️")
            }
        }
    }
}
