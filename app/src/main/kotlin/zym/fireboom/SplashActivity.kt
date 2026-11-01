package zym.fireboom

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity

class SplashActivity : ComponentActivity() {

    private val PREFS_NAME = "intXFA"
    private val KEY_IS_LOGGED_IN = "is_logged_in"

    private lateinit var sharedPrefs: SharedPreferences

    var isLoggedIn: Boolean
        get() = sharedPrefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) {
            sharedPrefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // You might want to set a splash screen layout here if you have one
        // setContentView(R.layout.activity_splash)

        sharedPrefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        // Delay for a few seconds to show the splash screen
        Handler(Looper.getMainLooper()).postDelayed({
            if (isLoggedIn) {
                // User is logged in, go to MainActivity
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            } else {
                // User is not logged in, go to a login/onboarding activity
                // For now, let's just go to MainActivity for demonstration,
                // but in a real app, you'd go to a LoginActivity
                val intent = Intent(this, MainActivity::class.java) // Replace with LoginActivity.class
                startActivity(intent)
            }
            finish() // Close the splash activity so the user can't go back to it
        }, 2000) // 2000 milliseconds = 2 seconds
    }
}
