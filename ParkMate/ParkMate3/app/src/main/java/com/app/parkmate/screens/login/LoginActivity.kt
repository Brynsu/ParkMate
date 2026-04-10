package com.app.parkmate.screens.login

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import com.app.parkmate.R
import com.app.parkmate.app.CustomApp
import com.app.parkmate.screens.dashboard.DashboardActivity
import com.app.parkmate.utils.getEditTextValue
import com.app.parkmate.utils.toast


class LoginActivity : Activity() {
    private lateinit var  presenter : LoginPresenter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val app = (application as CustomApp)
        val model = LoginModel(app)
        val btnnLogin = findViewById<Button>(R.id.loginBtn)
        btnnLogin.setOnClickListener {
            presenter = LoginPresenter(this, model)
            val username = getEditTextValue(R.id.edittextUsername)
            val password = getEditTextValue(R.id.edittextPassword)

            presenter.validateCredentials(username, password)
        }

        }

    fun showEmptyMessage() {
        toast("Fields cannot be empty")
    }

    fun showDashboardScreen() {
        setContentView(R.layout.activity_dashboard)
    }

    fun showInvalidCredentials() {
        toast("Invalid Credentials")
    }

    fun showSuccessMessage() {
        toast("Login Success")
    }


}