package com.example.lks_jabar_sajidan_smk_ypc

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.FileProvider
import androidx.core.graphics.createBitmap
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text
import java.io.File
import java.io.FileOutputStream

class InvoiceActivity : AppCompatActivity() {
    lateinit var file: File
    lateinit var f : File
     var totalBayar = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_invoice)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val linear = findViewById<LinearLayout>(R.id.linear)
        val content = findViewById<LinearLayout>(R.id.content)
        val nama = intent.getStringArrayListExtra("listnama")
        val jml = intent.getStringArrayListExtra("listjml")
        val price = intent.getIntegerArrayListExtra("listprice")
        for (i in 0 until nama!!.size){
            val linearLayout = LinearLayout(this)
            linearLayout.orientation = LinearLayout.HORIZONTAL
            val textNama = TextView(this)
            val params = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            textNama.layoutParams = params
            textNama.setText(nama!![0].toString())
            linearLayout.addView(textNama)


            val textHarga = TextView(this)
            val paramsHarga= LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            textHarga.layoutParams = paramsHarga
            textHarga.setText(price!![0].toString())
            linearLayout.addView(textHarga)

            val textJml = TextView(this)
            val paramsJml = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            textJml.layoutParams = paramsJml
            textJml.setText(jml!![0].toString())
            linearLayout.addView(textJml)


            val textTotal = TextView(this)
            val paramsTotal = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            textTotal.layoutParams = paramsTotal
            var totalHarga: Int = (price!![0] * jml!![0].toInt())
            textTotal.setText(totalHarga.toString())
            linearLayout.addView(textTotal)

            totalBayar += totalHarga

            linear.addView(linearLayout)
        }
        val total = findViewById<TextView>(R.id.totalBayar)
        total.text = totalBayar.toString()

        val shared = findViewById<AppCompatButton>(R.id.share)
        val save = findViewById<AppCompatButton>(R.id.save)
        save.setOnClickListener {
            val bitmap = createBitmap(content.width, content.height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            content.draw(canvas)
            val pdfDocument = PdfDocument()
            val info = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
            val page = pdfDocument.startPage(info)
            val canvas2 = page.canvas
            canvas2.drawBitmap(bitmap, 0f, 0f, null)
            pdfDocument.finishPage(page)
            if (android.os.Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED))
            {
                file = File(android.os.Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "lksmart3")
                if (!file.exists()){
                    file.mkdir()
                }
                f = File(file.absoluteFile.toString() + "/invoices.pdf")
                val out = FileOutputStream(f)
                Toast.makeText(applicationContext, "PDF Berhasil dibuat", Toast.LENGTH_SHORT).show()
                pdfDocument.writeTo(out)
            }
        }
        shared.setOnClickListener {
            val url = FileProvider.getUriForFile(applicationContext, "lksmart3", f.absoluteFile)
            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_STREAM, Uri.parse(url.toString()))
            intent.setType("application/pdf")
            startActivity(Intent.createChooser(intent, "Share via"))
        }
    }
}