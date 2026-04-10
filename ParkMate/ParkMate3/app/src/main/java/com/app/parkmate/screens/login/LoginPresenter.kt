package com.app.parkmate.screens.login

class LoginPresenter(
    private val view: LoginActivity,
    private val model: LoginModel
): LoginContract.Presenter{

    override fun validateCredentials(username: String, password: String) {
        if(username.isNullOrEmpty() || password.isNullOrEmpty()){
            view.showEmptyMessage()
        }else{
            if(model.isValidCredentials(username, password)){
                view.showSuccessMessage()
                view.showDashboardScreen()
            }else{
                view.showInvalidCredentials()
            }
        }
    }
}