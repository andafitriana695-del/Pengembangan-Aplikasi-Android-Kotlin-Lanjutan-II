package id.ac.polbeng.andafitriana.viewdata

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import id.ac.polbeng.andafitriana.viewdata.databinding.ActivityRecylerBinding

class RecylerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecylerBinding

    // Deklarasi data buah dan gambar
    private val dataBuah = arrayOf("Alpukat", "Durian", "Jambu Air", "Manggis", "Strawberry")

    private val dataGambar = arrayOf(
        R.drawable.alpukat,
        R.drawable.durian,
        R.drawable.jambuair,
        R.drawable.manggis,
        R.drawable.strawberry
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecylerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi adapter dengan context (this)
        val adapter = BuahAdapter(this, dataBuah, dataGambar)

        // Set layout manager dan adapter untuk RecyclerView
        binding.recylerView.layoutManager = LinearLayoutManager(this)
        binding.recylerView.adapter = adapter
    }
}
