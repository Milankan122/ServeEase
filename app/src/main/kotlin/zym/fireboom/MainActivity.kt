package zym.fireboom

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import zym.fireboom.screen.LoginScreen
import zym.fireboom.screen.MainScreen

private val PREFS_NAME = "intXFA"
private val KEY_USERNAME = "username"
private val KEY_IS_LOGGED_IN = "is_logged_in"

private lateinit var sharedPrefs: SharedPreferences

var username: String?
get() = sharedPrefs.getString(KEY_USERNAME, null)
set(value) {
    sharedPrefs.edit().putString(KEY_USERNAME, value).apply()
}

var isLoggedIn: Boolean
get() = sharedPrefs.getBoolean(KEY_IS_LOGGED_IN, false)
set(value) {
    sharedPrefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()
}
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sharedPrefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        setContent { start()}
       // start()
}}

@Composable
fun Greeting(name: String) {
    Column {
        Text(text = "Hello, " + name + "!")
        Button(onClick = {
        }) {
            Text("Go to Second Activity")
        }
    }
}

@Preview
@Composable
fun GreetingPreview() {
    Greeting("Compose")
}

@Preview
@Composable
fun CardPreview() {
    Column {
        Text("Title")
        Text("Body")
    }
}
@Composable
fun start() {
    val context = LocalContext.current
    val intent = Intent(context, LoginScreen()::class.java)
    if (!isLoggedIn) {
        context.startActivity(intent)
    }
}
