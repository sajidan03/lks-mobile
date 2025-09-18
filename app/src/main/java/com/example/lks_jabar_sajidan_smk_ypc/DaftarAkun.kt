package com.example.lks_jabar_sajidan_smk_ypc

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DaftarAkun : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_daftar_akun)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val progressBar = findViewById<ProgressBar>(R.id.loaderregister)
        val username = findViewById<EditText>(R.id.username)
        val konfirmasi = findViewById<EditText>(R.id.konfir)
        val fullname = findViewById<EditText>(R.id.namaLengkap)
        val alamat = findViewById<EditText>(R.id.alamat)
        val password = findViewById<EditText>(R.id.password)
        val login = findViewById<TextView>(R.id.labelLogin)
        val token = SessionManager.getToken(applicationContext).toString()
        val daftar = findViewById<AppCompatButton>(R.id.daftar)
        login.setOnClickListener {
            finish()
        }
        daftar.setOnClickListener {
            if (username.text.length == 0 || password.text.length == 0 || alamat.text.length == 0 || fullname.text.length == 0){
                Toast.makeText(applicationContext, "Harap isi semua kolom yang diperlukan!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }else{
                if (password.text.toString() != konfirmasi.text.toString()){
                    Toast.makeText(applicationContext, "Password tidak boleh sama!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }else{
                    progressBar.visibility = View.VISIBLE
                    RetrofitClient.getInstance(applicationContext, token).daftarRequest(
                        username.text.toString(),
                        fullname.text.toString(),
                        alamat.text.toString(),
                        password.text.toString()
                    ).enqueue(
                        object : Callback<DaftarResponse> {
                            override fun onResponse(
                                call: Call<DaftarResponse>,
                                response: Response<DaftarResponse>
                            ) {
                                Log.d("Register respon", "${response.body()}")
                                if (response.isSuccessful){
                                    progressBar.visibility = View.GONE
                                    val data = response.body()?.message
                                    Log.d("Register respon", "$data")
                                    Toast.makeText(applicationContext, "Daftar berhasil", Toast.LENGTH_SHORT).show()
                                    startActivity(Intent(this@DaftarAkun, MainActivity::class.java))
                                }else if (response.message() == "400"){
                                    Toast.makeText(applicationContext, "Username telah terdaftar gunakan yang lain", Toast.LENGTH_SHORT).show()
                                }
                            }
                            override fun onFailure(call: Call<DaftarResponse>, t: Throwable) {
                                Log.d("Register respon", "$t")
                            }
                        }
                    )
                }
            }

        }
    }
}