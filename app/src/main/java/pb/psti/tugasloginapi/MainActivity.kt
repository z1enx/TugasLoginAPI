package pb.psti.tugasloginapi

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvUserName = findViewById<TextView>(R.id.tvUserName)
        val rvPasien = findViewById<RecyclerView>(R.id.rvPasien)
        val progressBar = findViewById<ProgressBar>(R.id.progressBarMain)

        rvPasien.layoutManager = LinearLayoutManager(this)

        // Ambil Token dan Nama dari SharedPreferences
        val sharedPref = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        val token = sharedPref.getString("TOKEN", null)
        val userName = sharedPref.getString("USER_NAME", "User")

        tvUserName.text = userName

        // Cek jika token tidak ada, kembalikan ke Login
        if (token == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        // Request Data Pasien dengan format "Bearer {token}"
        progressBar.visibility = View.VISIBLE
        val bearerToken = "Bearer $token"

        ApiClient.instance.getPasien(bearerToken).enqueue(object : Callback<PasienResponse> {
            override fun onResponse(call: Call<PasienResponse>, response: Response<PasienResponse>) {
                progressBar.visibility = View.GONE

                if (response.isSuccessful && response.body()?.success == true) {
                    val listPasien = response.body()?.data ?: emptyList()
                    val adapter = PasienAdapter(listPasien)
                    rvPasien.adapter = adapter
                } else {
                    Toast.makeText(this@MainActivity, "Gagal mengambil data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<PasienResponse>, t: Throwable) {
                progressBar.visibility = View.GONE
                Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}