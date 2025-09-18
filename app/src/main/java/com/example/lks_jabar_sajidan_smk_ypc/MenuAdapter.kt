package com.example.lks_jabar_sajidan_smk_ypc

import android.content.Context
import android.media.Image
import android.provider.ContactsContract.Data
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Filterable
import android.widget.ImageView
import android.widget.TextView
import com.squareup.picasso.Picasso

class MenuAdapter(
    private val context: Context,
    private val resource: Int,
    private val dataModelList : List<DataBarang>,
    private val listid : MutableList<Int>,
    private val listnama : MutableList<String>,
    private val listprice : MutableList<Int>,
    private val listjml : MutableList<String>,
    private val total: TextView
    ): ArrayAdapter<DataBarang>(context, resource, dataModelList), Filterable {
        private var totalBayar = 0
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(resource, parent, false)
        val dataList : List<DataBarang> = dataModelList
        val image = view.findViewById<ImageView>(R.id.image)
        val hargaBarang = view.findViewById<TextView>(R.id.harga_barang)
        val namaBarang = view.findViewById<TextView>(R.id.nama_barang)
        val add = view.findViewById<ImageView>(R.id.add)
        val minus = view.findViewById<ImageView>(R.id.kurang)
        val jml = view.findViewById<TextView>(R.id.jml)
        val rating = view.findViewById<TextView>(R.id.rating)
        val dataModel = dataList[position]
        rating.text = dataModel.rating
        add.setOnClickListener {
            jml.text = (jml.text.toString().toInt() + 1).toString()
            update(dataModel, jml.text.toString())
            totalBayar += dataModel.price
            total.text = totalBayar.toString()
        }
        minus.setOnClickListener {
            if (jml.text.toString().toInt() > 0){
                jml.text = (jml.text.toString().toInt() - 1).toString()
                update(dataModel, jml.text.toString())
                totalBayar -= dataModel.price
                total.text = totalBayar.toString()
            }
        }
        namaBarang.text = dataModel.name
        hargaBarang.text = "Rp. ${dataModel.price}"
        Picasso.get()
            .load(dataModel.image)
            .into(image)
        return view
    }
    private fun update(dataBarang: DataBarang, jumlah: String){
        val index = listid.indexOf(dataBarang.id)
        if (index != -1){
            listprice[index] = dataBarang.price
            listjml[index] = jumlah
        }else{
            listid.add(dataBarang.id)
            listnama.add(dataBarang.name)
            listprice.add(dataBarang.price)
            listjml.add(jumlah)
        }
    }
}