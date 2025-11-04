package com.ne.samplenewars

import android.app.AlarmManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*
/*
  Roman Urdu:
  Ye Activity user se medicine ka naam, din, aur time leta hai.
  Time picker ab sahi tarah se kaam karega aur set alarm bhi week-wise chalega.
*/

class ActivityReminderCustom : AppCompatActivity() {

    private lateinit var editMedName: EditText
    private lateinit var setAlarmBtn: Button
    private lateinit var timeView: TextView
    private lateinit var spinnerUnits: Spinner
    private lateinit var checkboxes: List<CheckBox>

    private var selectedHour = 9
    private var selectedMinute = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reminder)

        // Views bind karte hain
        editMedName = findViewById(R.id.edit_med_name)
        setAlarmBtn = findViewById(R.id.setAlarmBtn)
        timeView = findViewById(R.id.tv_medicine_time)
        spinnerUnits = findViewById(R.id.spinner_dose_units)

        // TimeView ko clickable aur focusable banate hain
        timeView.isClickable = true
        timeView.isFocusable = true

        checkboxes = listOf(
            findViewById(R.id.dv_sunday),
            findViewById(R.id.dv_monday),
            findViewById(R.id.dv_tuesday),
            findViewById(R.id.dv_wednesday),
            findViewById(R.id.dv_thursday),
            findViewById(R.id.dv_friday),
            findViewById(R.id.dv_saturday)
        )

        // Time picker on click
        timeView.setOnClickListener {
            showTimePicker()
        }

        // Set alarm click
        setAlarmBtn.setOnClickListener {
            val name = editMedName.text.toString().ifBlank { "Your Pill" }
            val selectedDays = checkboxes
                .mapIndexedNotNull { i, cb -> if (cb.isChecked) i + 1 else null }

            if (selectedDays.isEmpty()) {
                Toast.makeText(this, "Please select at least one day!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            scheduleWeeklyReminder(name, selectedDays)
            Toast.makeText(this, "Weekly reminder set for $name ✅", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showTimePicker() {
        val timePicker = TimePickerDialog(
            this,
            { _, hourOfDay, minute ->
                selectedHour = hourOfDay
                selectedMinute = minute
                val formattedTime = String.format("%02d:%02d", hourOfDay, minute)
                timeView.text = formattedTime
            },
            selectedHour,
            selectedMinute,
            true
        )
        timePicker.show()
    }

    private fun scheduleWeeklyReminder(medName: String, days: List<Int>) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager

        for (day in days) {
            val intent = Intent(this, ReminderReceiverCustom::class.java).apply {
                putExtra("medicineName", medName)
            }

            val pendingIntent = PendingIntent.getBroadcast(
                this,
                day,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val calendar = Calendar.getInstance().apply {
                set(Calendar.DAY_OF_WEEK, day)
                set(Calendar.HOUR_OF_DAY, selectedHour)
                set(Calendar.MINUTE, selectedMinute)
                set(Calendar.SECOND, 0)
                if (before(Calendar.getInstance())) add(Calendar.WEEK_OF_YEAR, 1)
            }

            alarmManager.setRepeating(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                AlarmManager.INTERVAL_DAY * 7,
                pendingIntent
            )
        }
    }
}
