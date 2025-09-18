package com.example.lks_jabar_sajidan_smk_ypc

import android.content.Intent
import android.os.Bundle
import android.provider.ContactsContract.Data
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MenuFragment : Fragment() {
    private val listid = mutableListOf<Int>()
    private val listnama = mutableListOf<String>()
    private val listprice = mutableListOf<Int>()
    private val listjml = mutableListOf<String>()
    lateinit var menuAdapter: MenuAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_menu, container, false)

        val dataModel = mutableListOf<DataBarang>()
        val total = view.findViewById<TextView>(R.id.total)
        val listview = view.findViewById<ListView>(R.id.listview)
        val token = SessionManager.getToken(requireContext()).toString()
        RetrofitClient.getInstance(requireContext(),token).getProducts().enqueue(
            object : Callback<MenuModel> {
                override fun onResponse(call: Call<MenuModel>, response: Response<MenuModel>) {
                    if (response.isSuccessful){
                        val data = response.body()
                        data!!.data?.forEach {
                            item->
                            dataModel.add (
                                DataBarang(
                                    item.id,
                                    item.name,
                                    item.price,
                                    item.image,
                                    item.rating
                                )
                            )
                            Log.d("Item data", "$item")
                            menuAdapter = MenuAdapter(
                                requireContext(),
                                R.layout.menu_item,
                                dataModel,
                                listid,
                                listnama,
                                listprice,
                                listjml,
                                total
                            )
                            listview.adapter = menuAdapter
                        }

                    }
                }

                override fun onFailure(call: Call<MenuModel>, t: Throwable) {
                    Log.d("Error failure", "$t")
                }
            }
        )
        val bayar = view.findViewById<AppCompatButton>(R.id.bayar)
        bayar.setOnClickListener {
            val intent = Intent(requireContext(), InvoiceActivity::class.java)
            intent.putExtra("listnama", ArrayList(listnama))
            intent.putExtra("listprice", ArrayList(listprice))
            intent.putExtra("listjml", ArrayList(listjml))
            startActivity(intent)
        }
        return view
    }
}