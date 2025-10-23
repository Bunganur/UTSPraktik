package edu.unikom.praktekuts

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import edu.unikom.praktekuts.databinding.ActivityHasilDataBinding
import edu.unikom.praktekuts.databinding.BottomSheetBerhasilBinding
import com.google.android.material.bottomsheet.BottomSheetDialog

class HasilDataActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHasilDataBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        tampilkanData()

        binding.btnUbah.setOnClickListener {
            finish()
        }

        binding.btnDapatkanAkses.setOnClickListener {
            showBottomSheet()
        }
    }

    private fun tampilkanData() {
        val jenisTes = intent.getStringExtra("JENIS_TES")
        val tanggalTerkonfirmasi = intent.getStringExtra("TANGGAL_TERKONFIRMASI")
        val nik = intent.getStringExtra("NIK")
        val nama = intent.getStringExtra("NAMA")
        val tanggalLahir = intent.getStringExtra("TANGGAL_LAHIR")
        val jenisKelamin = intent.getStringExtra("JENIS_KELAMIN")
        val hubungan = intent.getStringExtra("HUBUNGAN")

        binding.tvHasilJenisTes.text = jenisTes
        binding.tvHasilTanggalTerkonfirmasi.text = tanggalTerkonfirmasi
        binding.tvHasilNIK.text = nik

        binding.tvHasilNama.text = nama
        binding.tvHasilTanggalLahir.text = tanggalLahir
        binding.tvHasilJenisKelamin.text = jenisKelamin
        binding.tvHasilHubungan.text = hubungan
    }

    private fun showBottomSheet() {
        val bottomSheetBinding = BottomSheetBerhasilBinding.inflate(layoutInflater)

        val dialog = BottomSheetDialog(this)
        dialog.setContentView(bottomSheetBinding.root)

        bottomSheetBinding.btnOK.setOnClickListener {

            val resultIntent = Intent()
            resultIntent.putExtra("ACTION", "CLEAR")

            setResult(Activity.RESULT_OK, resultIntent)

            dialog.dismiss()
            finish()
        }

        dialog.show()
    }
}