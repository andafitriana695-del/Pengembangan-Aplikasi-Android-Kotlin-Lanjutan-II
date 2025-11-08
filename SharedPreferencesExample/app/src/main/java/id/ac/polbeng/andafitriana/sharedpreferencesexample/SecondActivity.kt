package id.ac.polbeng.andafitriana.sharedpreferencesexample

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import id.ac.polbeng.andafitriana.sharedpreferencesexample.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load data saat pertama kali dibuka
        loadData()

        // Tombol Load Data ditekan
        binding.btnLoad.setOnClickListener {
            loadData()
        }
    }

    private fun loadData() {
        val filename = "$packageName-${MainActivity.PREF_FILE}"
        val pref = getSharedPreferences(filename, Context.MODE_PRIVATE)
        val firstName = pref.getString("firstName", "")
        val lastName = pref.getString("lastName", "")
        binding.tvOutput.text = "$firstName - $lastName"
    }
}
