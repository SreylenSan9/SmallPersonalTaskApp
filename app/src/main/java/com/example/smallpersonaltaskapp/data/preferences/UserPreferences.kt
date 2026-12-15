package com.example.smallpersonaltaskapp.data.preferences

import android.content.Context
import com.example.smallpersonaltaskapp.ui.model.User

class UserPreferences (context: Context){

    private val prefs = context.getSharedPreferences(
        "user_prefs",
        Context.MODE_PRIVATE
    )
    companion object{
        private const val KEY_LOGGED_IN = "isLoggedIn"
        private const val KEY_LOGIN_TIME = "loginTime"
        private const val SESSION_DAYS = 10L
        private const val SESSION_MILLIS = SESSION_DAYS * 24 * 60 * 60 * 1000
    }

    fun saveUser(user: User){
        prefs.edit()
            .putInt("id",user.id)
            .putString("fullname",user.fullName)
            .putString("email",user.email)
            .putString("password",user.password)
            .putString("profileImageUri",user.profileImageUri)
            .apply()
    }

    fun getUser(): User? {
        val email = prefs.getString("email",null) ?: return null

        return User(
            id = prefs.getInt("id",1),
            fullName = prefs.getString("fullname","") ?: "",
            email = email,
            password = prefs.getString("password","") ?: "",
            profileImageUri = prefs.getString("profileImageUri",null)

        )
    }
    // edit function
    fun updateProfile(fullName:String,email: String,imageUri: String?){
        val old = getUser()?:return
        saveUser(old.copy(fullName = fullName, email = email, profileImageUri = imageUri))

    }

    fun checkLogin(email:String,password: String): Boolean{
        val user = getUser() ?: return false
        return  user.email == email && user.password== password
    }

    fun setLoggedIn(value : Boolean){
        if (value){
            prefs.edit()
                .putBoolean(KEY_LOGGED_IN,true)
                .putLong(KEY_LOGIN_TIME,System.currentTimeMillis())
                .apply()
        }else{
            logout()
        }

    }

    fun isLoggedIn(): Boolean {
        if (!prefs.getBoolean(KEY_LOGGED_IN, false)) return false

        val loginTime = prefs.getLong(KEY_LOGIN_TIME,0L)
        val expired = System.currentTimeMillis() - loginTime > SESSION_MILLIS
        if (expired) {
            logout()          // session ended, clear it
            return false
        }
        return true

    }
    fun logout() {
        prefs.edit()
            .putBoolean(KEY_LOGGED_IN, false)
            .remove(KEY_LOGIN_TIME)
            .apply()
    }
}

