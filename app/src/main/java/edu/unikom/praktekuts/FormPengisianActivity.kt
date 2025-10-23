package edu.unikom.praktekuts

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import edu.unikom.praktekuts.databinding.ActivityFormPengisianBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class FormPengisianActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormPengisianBinding
    private lateinit var hasilLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormPengisianBinding.inflate(layoutInflater)
        setContentView(binding.root)

        registerHasilLauncher()

        setupDatePickers()

        binding.btnSimpan.setOnClickListener {
            simpanData()
        }
    }

    private fun registerHasilLauncher() {
        hasilLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == Activity.RESULT_OK && result.data != null) {

                val action = result.data?.getStringExtra("ACTION")
                if (action == "CLEAR") {
                    clearForm()
                }
            }
        }
    }

    private fun setupDatePickers() {
        val calendar = Calendar.getInstance()

        binding.etTanggalTerkonfirmasi.setOnClickListener {
            showDatePickerDialog(calendar) { year, month, day ->
                val selectedDate = "$day/${month + 1}/$year"
                binding.etTanggalTerkonfirmasi.setText(selectedDate)
            }
        }

        binding.etTanggalLahir.setOnClickListener {
            showDatePickerDialog(calendar) { year, month, day ->
                val selectedDate = "$day/${month + 1}/$year"
                binding.etTanggalLahir.setText(selectedDate)
            }
        }
    }

    private fun showDatePickerDialog(calendar: Calendar, onDateSet: (Int, Int, Int) -> Unit) {
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                onDateSet(year, month, dayOfMonth)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.show()
    }

    private fun simpanData() {
        // Validasi: Ceklis harus dicentang
        if (!binding.checkboxSetuju.isChecked) {
            Toast.makeText(this, "Anda harus menyetujui pernyataan di atas", Toast.LENGTH_SHORT).show()
            return // Hentikan fungsi jika belum diceklis
        }

        // Ambil data dari RadioGroup Jenis Tes
        val selectedJenisTesId = binding.rgJenisTes.checkedRadioButtonId
        val jenisTes = if (selectedJenisTesId != -1) {
            findViewById<RadioButton>(selectedJenisTesId).text.toString()
        } else {
            "" // Atau beri pesan error
        }

        // Ambil data dari RadioGroup Jenis Kelamin
        val selectedJenisKelaminId = binding.rgJenisKelamin.checkedRadioButtonId
        val jenisKelamin = if (selectedJenisKelaminId != -1) {
            findViewById<RadioButton>(selectedJenisKelaminId).text.toString()
        } else {
            ""
        }

        // Ambil data dari RadioGroup Hubungan
        val selectedHubunganId = binding.rgHubungan.checkedRadioButtonId
        val hubungan = if (selectedHubunganId != -1) {
            findViewById<RadioButton>(selectedHubunganId).text.toString()
        } else {
            ""
        }

        // Ambil data dari EditText
        val tanggalTerkonfirmasi = binding.etTanggalTerkonfirmasi.text.toString()
        val nik = binding.etNIK.text.toString()
        val nama = binding.etNama.text.toString()
        val tanggalLahir = binding.etTanggalLahir.text.toString()

        // (Opsional) Tambahkan validasi lain jika inputan ada yang kosong

        // Buat Intent untuk pindah ke HasilDataActivity
        val intent = Intent(this, HasilDataActivity::class.java).apply {
            putExtra("JENIS_TES", jenisTes)
            putExtra("TANGGAL_TERKONFIRMASI", tanggalTerkonfirmasi)
            putExtra("NIK", nik)
            putExtra("NAMA", nama)
            putExtra("TANGGAL_LAHIR", tanggalLahir)
            putExtra("JENIS_KELAMIN", jenisKelamin)
            putExtra("HUBUNGAN", hubungan)
        }

        // Jalankan intent menggunakan launcher
        hasilLauncher.launch(intent)
    }

    private fun clearForm() {
        binding.rgJenisTes.clearCheck()
        binding.etTanggalTerkonfirmasi.setText("")
        binding.etNIK.setText("")
        binding.etNama.setText("")
        binding.etTanggalLahir.setText("")
        binding.rgJenisKelamin.clearCheck()
        binding.rgHubungan.clearCheck()
        binding.checkboxSetuju.isChecked = false
        Toast.makeText(this, "Form telah dibersihkan", Toast.LENGTH_SHORT).show()
    }
}