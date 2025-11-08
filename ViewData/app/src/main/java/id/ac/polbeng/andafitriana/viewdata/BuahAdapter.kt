package id.ac.polbeng.andafitriana.viewdata

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.ac.polbeng.andafitriana.viewdata.databinding.ListItemBinding

class BuahAdapter(
    private val context: Activity,
    private val dataBuah: Array<String>,
    private val dataGambar: Array<Int>
) : RecyclerView.Adapter<BuahAdapter.BuahHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuahHolder {
        val binding = ListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BuahHolder(binding)
    }

    // Set data ke RecyclerView
    override fun onBindViewHolder(holder: BuahHolder, position: Int) {
        holder.binding.tvNamaBuah.text = dataBuah[position]
        holder.binding.imgBuah.setImageResource(dataGambar[position])

        // Event klik item
        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailBuahActivity::class.java)
            intent.putExtra("nama", dataBuah[position])
            intent.putExtra("gambar", dataGambar[position])
            context.startActivity(intent)
        }
    }

    // Jumlah item
    override fun getItemCount(): Int = dataBuah.size

    // ViewHolder class
    inner class BuahHolder(val binding: ListItemBinding) :
        RecyclerView.ViewHolder(binding.root)
}
