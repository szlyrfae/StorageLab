package com.athirah.storagelab

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.athirah.storagelab.databinding.ActivityTask4Binding

class Task4Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask4Binding

    // Access SharedPreferences
    private val prefs by lazy {
        getPreferences(Context.MODE_PRIVATE)
    }

    // Display output
    private fun show(msg: String) {
        b.tvOutput.append(msg + "\n")
        Log.d("LAB", msg)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask4Binding.inflate(layoutInflater)
        setContentView(b.root)

        // STEP 1: Save using apply()
        b.btnSave.setOnClickListener {

            val name = b.etName.text.toString()
            val age = b.etAge.text.toString().toIntOrNull() ?: 0

            prefs.edit {
                putString("name", name)
                putInt("age", age)
                putBoolean("dark", true)
            }

            show("Saved using KTX edit")
        }

        // STEP 2: Save using commit()
        b.btnCommit.setOnClickListener {

            val ok = prefs.edit()
                .putString("name", b.etName.text.toString())
                .commit()

            show("Commit succeeded = $ok")
        }

        // STEP 3: Load saved data
        b.btnLoad.setOnClickListener {

            val name = prefs.getString("name", "")
            val age = prefs.getInt("age", 0)

            show("Loaded: name=$name, age=$age")

            // Display all saved keys and values
            prefs.all.forEach { (key, value) ->
                show("$key = $value (${value?.javaClass?.simpleName})")
            }
        }

        // STEP 4: Clear all saved data
        b.btnClear.setOnClickListener {

            prefs.edit()
                .clear()
                .apply()

            show("All data cleared")
        }

        b.btnRemoveAge.setOnClickListener {
            prefs.edit()
                .remove("age")
                .apply()

            show("Age key removed")
        }

        b.btnClearAll.setOnClickListener {
            prefs.edit()
                .clear()
                .apply()

            show("All preferences cleared")
        }

        b.btnWrongType.setOnClickListener {

            // Save age as String
            prefs.edit()
                .putString("age", "25")
                .apply()

            try {
                // Try to read age as Integer
                val age = prefs.getInt("age", 0)

                show("Age = $age")

            } catch (e: ClassCastException) {

                show("Error: ${e.message}")
            }
        }
    }
}
