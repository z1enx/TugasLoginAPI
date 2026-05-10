package pb.psti.tugasloginapi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PasienAdapter(private val listPasien: List<Pasien>) : RecyclerView.Adapter<PasienAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNamaPasien)
        val tvDetail: TextView = view.findViewById(R.id.tvDetailPasien)
        val tvAlamat: TextView = view.findViewById(R.id.tvAlamat)
        val tvTelepon: TextView = view.findViewById(R.id.tvTelepon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pasien, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pasien = listPasien[position]
        holder.tvNama.text = pasien.nama
        holder.tvDetail.text = "${pasien.jenisKelamin} | ${pasien.tanggalLahir}"
        holder.tvAlamat.text = pasien.alamat
        holder.tvTelepon.text = pasien.noTelepon
    }

    override fun getItemCount(): Int = listPasien.size
}