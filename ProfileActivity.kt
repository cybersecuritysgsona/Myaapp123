package com.showcase

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        findViewById<ShowcaseHeader>(R.id.header).setup(1, "Customer Profile", "PROFILE", this)

        val name = findViewById<InputField>(R.id.fName)
        val mobile = findViewById<InputField>(R.id.fMobile)
        val cif = findViewById<InputField>(R.id.fCif)
        val dob = findViewById<InputField>(R.id.fDob)

        dob.trailing.setOnClickListener {
            pickDate("Select date", "dd/MM/yyyy") { dob.edit.setText(it) }
        }

        findViewById<View>(R.id.btnContinue).setOnClickListener {
            val n = name.text().trim()
            when {
                n.isEmpty() -> toast("Enter a sample full name")
                mobile.text().length != 10 -> toast("Enter a 10-digit sample number")
                cif.text().trim().isEmpty() -> toast("Enter a sample CIF / Customer ID")
                else -> startActivity(
                    Intent(this, CardActivity::class.java).putExtra("name", n)
                )
            }
        }
    }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}
