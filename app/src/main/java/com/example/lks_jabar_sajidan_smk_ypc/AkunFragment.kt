package com.example.lks_jabar_sajidan_smk_ypc

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AkunFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_akun, container, false)
        val token = SessionManager.getToken(requireContext()).toString()
        val nama = view.findViewById<TextView>(R.id.nama)
        val fullname = view.findViewById<TextView>(R.id.fullname)
        val alamat = view.findViewById<TextView>(R.id.alamat)
        val logout = view.findViewById<AppCompatButton>(R.id.logout)
        logout.setOnClickListener {
                startActivity(Intent(requireContext(), MainActivity::class.java))
            }
        RetrofitClient.getInstance(requireContext(), token).getProfile().enqueue(
            object : Callback<AkunResponse> {
                override fun onResponse(
                    call: Call<AkunResponse>,
                    response: Response<AkunResponse>
                ) {
                    if (response.isSuccessful) {
                        val data = response.body()
                        val item = data?.data
                        nama.text = item?.username
                        fullname.text = item?.fullname
                        alamat.text = item?.address
                    }
                }

                override fun onFailure(call: Call<AkunResponse>, t: Throwable) {

                }
            }
        )
        return view
    }

}