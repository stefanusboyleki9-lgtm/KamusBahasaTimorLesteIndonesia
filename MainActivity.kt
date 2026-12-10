package com.example.kamusbahasatimorlesteindonesia

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerBahasaSumber: Spinner
    private lateinit var spinnerBahasaTujuan: Spinner
    private lateinit var edtIndonesia: EditText
    private lateinit var edtTetun: EditText
    private lateinit var btnTerjemahkan: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi komponen
        spinnerBahasaSumber = findViewById(R.id.spinnerBahasaSumber)
        spinnerBahasaTujuan = findViewById(R.id.spinnerBahasaTujuan)
        edtIndonesia = findViewById(R.id.edtIndonesia)
        edtTetun = findViewById(R.id.edtTetun)
        btnTerjemahkan = findViewById(R.id.btnTerjemahkan)

        // Daftar bahasa
        val daftarBahasaSumber = arrayOf(
            "Indonesia",
            "Tetun",
        )

        val daftarBahasaTujuan = arrayOf(
            "Tetun",
            "Indonesia"
        )

        // Adapter spinner bahasa sumber
        val adapterSumber = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            daftarBahasaSumber
        )

        spinnerBahasaSumber.adapter = adapterSumber

        // Adapter spinner bahasa tujuan
        val adapterTujuan = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            daftarBahasaTujuan
        )

        spinnerBahasaTujuan.adapter = adapterTujuan

        // Posisi default
        spinnerBahasaSumber.setSelection(0)
        spinnerBahasaTujuan.setSelection(0)

        // Tombol terjemahan
        btnTerjemahkan.setOnClickListener {

            val teks = edtIndonesia.text.toString().trim()

            if (teks.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silahkan masukkan kalimat",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val bahasaSumber =
                spinnerBahasaSumber.selectedItem.toString()

            val bahasaTujuan =
                spinnerBahasaTujuan.selectedItem.toString()

            val hasil = terjemahkan(
                teks,
                bahasaSumber,
                bahasaTujuan
            )

            edtTetun.setText(hasil)
        }
    }

    private fun terjemahkan(
        teks: String,
        sumber: String,
        tujuan: String
    ): String {

        val kalimat = teks.lowercase().trim()

        // ========================
        // INDONESIA -> TETUN
        // ========================

        if (sumber == "Indonesia" && tujuan == "Tetun") {

            return when (kalimat) {

                "saya sedang makan" -> "Hau daudaun han"
                "saya sedang minum" -> "Hau daudaun hemu"
                "saya ingin mandi" -> "Hau hakarak hariis"
                "saya ingin beristirahat" -> "Hau hakarak deskansa"
                "saya sedang menunggu kamu" -> "Hau hein hela ó"
                "tolong panggil saya" -> "Favor bolu hau"
                "tolong dengarkan saya" -> "Favor rona hau"
                "saya akan datang besok" -> "Hau sei mai aban"
                "saya tidak punya waktu" -> "Hau la iha tempu"
                "saya sedang sibuk" -> "Hau daudaun okupadu"
                "jangan pergi dulu" -> "Keta bá lai"
                "silakan masuk" -> "Favor tama"
                "silakan duduk" -> "Favor tuur"
                "mari kita pergi" -> "Mai ita bá"
                "saya mau bertanya" -> "Hau hakarak husu"
                "apa maksudnya" -> "Signifika saida"
                "saya lupa" -> "Hau haluha"
                "saya ingat kamu" -> "Hau hanoin kona-ba ó"
                "jangan marah" -> "Keta hirus"
                "saya senang bertemu kamu" -> "Hau kontente hasoru ó"
                "ibu sedang memasak" -> "Inan daudaun tein"
                "ayah sedang bekerja" -> "Aman daudaun servisu"
                "adik saya sedang belajar" -> "Hau nia alin daudaun aprende"
                "kakak saya sudah pulang" -> "Hau nia maun fila ona"
                "keluarga saya sangat baik" -> "Hau nia família diak tebes"
                "saya mencintai keluarga saya" -> "Hau hadomi hau nia família"
                "kami tinggal di desa" -> "Ami hela iha suku"
                "rumah saya dekat sekolah" -> "Hau nia uma besik eskola"
                "anak itu sedang menangis" -> "Labarik ne'e daudaun tanis"
                "anak-anak sedang bermain" -> "Labarik sira daudaun halimar"
                "nenek saya sedang tidur" -> "Hau nia avó daudaun toba"
                "kakek saya sedang membaca" -> "Hau nia avó mane daudaun lee"
                "saya membantu ayah" -> "Hau ajuda aman"
                "kami pergi bersama keluarga" -> "Ami bá hamutuk ho família"
                "saya mempunyai tiga saudara" -> "Hau iha maun alin tolu"
                "ibu membeli ikan" -> "Inan sosa ikan"
                "ayah pergi ke kebun" -> "Aman bá to'os"
                "saya merindukan ibu" -> "Hau hanoin inan"
                "keluarga berkumpul bersama" -> "Família halibur hamutuk"
                "saya tinggal bersama orang tua" -> "Hau hela hamutuk ho inan aman"
                "saya belajar setiap malam" -> "Hau aprende kalan-kalan"
                "saya mengerjakan tugas sekolah" -> "Hau halo knaar eskola"
                "guru sedang mengajar" -> "Mestri daudaun hanorin"
                "saya ingin menjadi mahasiswa" -> "Hau hakarak sai estudante universidade"
                "saya pergi ke perpustakaan" -> "Hau bá biblioteka"
                "saya membawa tas sekolah" -> "Hau lori pasta eskola"
                "saya menulis nama saya" -> "Hau hakerek hau nia naran"
                "saya membaca pelajaran" -> "Hau lee matéria"
                "saya belajar bersama teman" -> "Hau aprende hamutuk ho belun"
                "ujian akan segera dimulai" -> "Ezame sei hahú kedas"
                "saya harus belajar lebih giat" -> "Hau tenke aprende maka'as liu"
                "saya ingin lulus ujian" -> "Hau hakarak pasa ezame"
                "saya datang terlambat" -> "Hau mai tarde"
                "saya pergi bekerja pagi-pagi" -> "Hau bá servisu sedu"
                "pekerjaan saya sudah selesai" -> "Hau nia servisu remata ona"
                "saya sedang mencari pekerjaan" -> "Hau buka hela servisu"
                "teman saya seorang guru" -> "Hau nia belun mestri ida"
                "saya ingin belajar komputer" -> "Hau hakarak aprende komputadór"
                "kami mengikuti pelatihan" -> "Ami tuir treinamentu"
                "saya mendapatkan nilai bagus" -> "Hau hetan nota diak"
                "saya suka makan ikan" -> "Hau gosta han ikan"
                "saya ingin minum kopi" -> "Hau hakarak hemu kafé"
                "ibu memasak sayur" -> "Inan tein modo"
                "makanan ini terlalu asin" -> "Hahán ne'e masin liu"
                "saya membeli buah-buahan" -> "Hau sosa ai-fuan sira"
                "kami makan di rumah" -> "Ami han iha uma"
                "saya belum minum air" -> "Hau seidauk hemu bee"
                "tolong ambilkan air" -> "Favor foti bee mai"
                "saya sedang mencuci piring" -> "Hau daudaun fase bikan"
                "saya sedang menyapu halaman" -> "Hau daudaun hamoos uma-kle'an"
                "saya membersihkan kamar" -> "Hau hamoos kuartu"
                "saya pergi ke pasar membeli beras" -> "Hau bá merkadu sosa foos"
                "adik sedang memasak nasi" -> "Alin daudaun tein etu"
                "saya suka makanan tradisional" -> "Hau gosta hahán tradisionál"
                "kopi ini sangat enak" -> "Kafé ne'e gostu tebes"
                "saya ingin membeli roti" -> "Hau hakarak sosa paun"
                "kami minum bersama" -> "Ami hemu hamutuk"
                "saya makan tiga kali sehari" -> "Hau han dala tolu loroloron"
                "tolong siapkan makanan" -> "Favor prepara hahán"
                "saya sedang membuat teh" -> "Hau daudaun halo xá"
                "hari ini saya sangat sibuk" -> "Ohin hau okupadu tebes"
                "besok saya pergi ke kota" -> "Aban hau bá cidade"
                "kemarin saya pergi ke pasar" -> "Horiseik hau bá merkadu"
                "saya bangun pukul lima pagi" -> "Hau hadeer tuku lima dadeer"
                "sekarang sudah malam" -> "Agora kalan ona"
                "saya akan pulang sore ini" -> "Hau sei fila lokraik ohin"
                "perjalanan ini sangat jauh" -> "Viajen ne'e dook tebes"
                "saya pergi naik sepeda motor" -> "Hau bá ho motór"
                "kami naik mobil" -> "Ami bá ho kareta"
                "tolong tunjukkan jalan" -> "Favor hatudu dalan"
                "saya tersesat di jalan" -> "Hau lakon iha dalan"
                "cuaca hari ini sangat panas" -> "Ohin nia tempu manas tebes"
                "hujan turun sejak pagi" -> "Udan monu husi dadeer"
                "saya merasa sangat bahagia" -> "Hau sente kontente tebes"
                "saya sedang merasa lelah" -> "Hau sente kole"
                "jangan takut" -> "Keta ta'uk"
                "semoga hari ini berjalan baik" -> "Espero katak ohin loron sei la'o diak"
                "saya ingin sukses" -> "Hau hakarak hetan susesu"
                "jangan menyerah dalam hidup" -> "Keta desiste iha moris"
                "masa depan masih panjang" -> "Futuru sei naruk"
                "selamat pagi" -> "Bondia"
                "ini teman saya" -> "Ida ne'e hau nia belun"
                "berapa harganya?" -> "Folin hira?"
                "bicara pelan-pelan" -> "Koalia neineik"
                "istirahatlah sebentar" -> "Deskansa lai"
                "saya berjanji" -> "Hau promete"
                "semoga sukses" -> "Sorte diak"
                "selamat siang" -> "Botarde"
                "jangan lupa datang" -> "Keta haluha mai"
                "berapa umur kamu" -> "Ita tinan hira"
                "tidak apa-apa" -> "La problema"
                "saya ingin tidur" -> "Hau hakarak toba"
                "minta maaf" -> "Deskulpa"
                "selamat malam" -> "Bonoite"
                "terima kasih" -> "Obrigadu"
                "apa kabar" -> "Diak ka lae"
                "dimana kamar mandi" -> "Sentina iha nebe"
                "saya suka bermain bola kaki" -> "Hau gosta joga bola"
                "nama saya roi" -> "Hau nia naran roi"
                "apa yang kamu lakukan" -> "Ita halo saida"
                "siapa namamu" -> "Ita nia naran saida"
                "tolong bantu saya" -> "Fafor ajuda hau"
                "saya tidak mengerti" -> "Hau la komprende"
                "tolong bicara dalam bahasa Tetun" -> "Favor koalia iha lian Tetun"

                else ->
                    "Tradusaun la hetan"
            }
        }

        // ========================
        // TETUN -> INDONESIA
        // ========================

        if (sumber == "Tetun" && tujuan == "Indonesia") {

            return when (kalimat) {

                "bondia" -> "Selamat pagi"
                "hau promete" -> "Saya berjanji"
                "folin hira?" -> "Berapa harganya?"
                "koalia neineik" -> "Bicara pelan-pelan"
                "deskansa lai" -> "Istirahatlah sebentar"
                "keta haluha mai" -> "Jangan lupa datang"
                "sorte diak" -> "Semoga sukses"
                "la problema" -> "Tidak apa-apa"
                "sentina iha nebe" -> "Dimana kamar mandi"
                "ita tinan hira" -> "Berapa umur kamu"
                "botarde" -> "Selamat siang"
                "hau hakarak toba" -> "Saya ingin tidur"
                "bonoite" -> "Selamat malam"
                "ida ne'e hau nia belun" -> "Ini teman saya."
                "fafor ajuda hau" -> "Tolong bantu saya"
                "obrigadu" -> "Terima kasih"
                "diak ka lae" -> "Apa kabar"
                "hau gosta joga bola" -> "Saya suka bermain bola"
                "hau nia matan at" -> "Mata saya rusak"
                "hau nia naran roi" -> "Nama saya roi"
                "hau la Komprende" -> "Saya tidak mengerti"
                "ita halo saida" -> "Apa yang kamu lakukan"
                "favor koalia iha lian Tetun" -> "Tolong bicara dalam bahasa Tetun"
                "hau hakarak han" -> "Saya ingin makan"
                "hau hakarak hemu" -> "Saya ingin minum"
                "hau hakarak bá" -> "Saya ingin pergi"
                "hau hakarak fila" -> "Saya ingin pulang"
                "hau hela iha ne'e" -> "Saya tinggal di sini"
                "hau mai hosi ne'ebá" -> "Saya datang dari sana"
                "ó bá ne'ebé" -> "Kamu pergi ke mana"
                "ó hela iha ne'ebé" -> "Kamu tinggal di mana"
                "sé mak ne'e" -> "Siapa ini"
                "saida mak ne'e" -> "Apa ini"
                "ida ne'e saida" -> "Ini apa"
                "hau la hatene" -> "Saya tidak tahu"
                "hau hatene ona" -> "Saya sudah tahu"
                "favor hein hau" -> "Tolong tunggu saya"
                "favor ajuda hau" -> "Tolong bantu saya"
                "bele repete tan" -> "Bisa ulangi lagi"
                "hau rona ona" -> "Saya sudah mendengar"
                "hau komprende ona" -> "Saya sudah mengerti"
                "ita bele koalia" -> "Kita bisa berbicara"
                "koalia ho hau" -> "Bicaralah dengan saya"
                "hau nia inan iha uma" -> "Ibu saya ada di rumah"
                "hau nia aman servisu" -> "Ayah saya bekerja"
                "hau iha maun ida" -> "Saya mempunyai seorang kakak laki-laki"
                "hau iha alin rua" -> "Saya mempunyai dua orang adik"
                "hau gosta hau nia família" -> "Saya menyayangi keluarga saya"
                "hau nia família boot" -> "Keluarga saya besar"
                "ami hela hamutuk" -> "Kami tinggal bersama"
                "ami han hamutuk" -> "Kami makan bersama"
                "ami bá igreja" -> "Kami pergi ke gereja"
                "ami fila hamutuk" -> "Kami pulang bersama"
                "hau nia belun diak" -> "Teman saya baik"
                "hau buka hau nia belun" -> "Saya mencari teman saya"
                "nia mak hau nia belun" -> "Dia adalah teman saya"
                "hau gosta nia" -> "Saya menyukainya"
                "ami aprende hamutuk" -> "Kami belajar bersama"
                "labarik ne'e kontente" -> "Anak ini senang"
                "labarik sira halimar" -> "Anak-anak bermain"
                "inan tein hahán" -> "Ibu memasak makanan"
                "aman lee surat-tahan" -> "Ayah membaca surat kabar"
                "hau ajuda hau nia inan" -> "Saya membantu ibu saya"
                "hau bá eskola loron-loron" -> "Saya pergi ke sekolah setiap hari"
                "eskola hahú ona" -> "Sekolah sudah dimulai"
                "eskola remata ona" -> "Sekolah sudah selesai"
                "hau aprende lian Tetun" -> "Saya belajar bahasa Tetun"
                "hau aprende lian Indonézia" -> "Saya belajar bahasa Indonesia"
                "hau hakerek iha kadernu" -> "Saya menulis di buku tulis"
                "hau lee livru ida" -> "Saya membaca sebuah buku"
                "mestri hanorin estudante sira" -> "Guru mengajar para siswa"
                "estudante sira aprende" -> "Para siswa belajar"
                "hau halo servisu" -> "Saya melakukan pekerjaan"
                "hau servisu iha eskola" -> "Saya bekerja di sekolah"
                "hau buka servisu" -> "Saya mencari pekerjaan"
                "servisu ne'e todan" -> "Pekerjaan ini berat"
                "hau remata servisu" -> "Saya menyelesaikan pekerjaan"
                "hau presiza aprende tan" -> "Saya perlu belajar lagi"
                "hau hakarak sai mestri" -> "Saya ingin menjadi guru"
                "hau hakarak sai doutór" -> "Saya ingin menjadi dokter"
                "estudante ida mai" -> "Seorang siswa datang"
                "hau lori livru" -> "Saya membawa buku"
                "favor ajuda hau aprende" -> "Tolong bantu saya belajar"
                "hau han etu" -> "Saya makan nasi"
                "hau hemu kafé" -> "Saya minum kopi"
                "hau hemu tua" -> "Saya minum tuak"
                "hahán ne'e gostu" -> "Makanan ini enak"
                "bee ne'e malirin" -> "Air ini dingin"
                "bee ne'e manas" -> "Air ini panas"
                "hau seidauk han" -> "Saya belum makan"
                "hau haan ona" -> "Saya sudah makan"
                "ita han hamutuk" -> "Kita makan bersama"
                "hau hakarak tein" -> "Saya ingin memasak"
                "hau sosa hahán" -> "Saya membeli makanan"
                "hau sosa modo" -> "Saya membeli sayuran"
                "hau fó hahán ba labarik" -> "Saya memberikan makanan kepada anak"
                "hau fase liman" -> "Saya mencuci tangan"
                "hau fase kanek" -> "Saya mencuci luka"
                "hau hamoos uma" -> "Saya membersihkan rumah"
                "hau fase roupa" -> "Saya mencuci pakaian"
                "hau hariis" -> "Saya mandi"
                "hau fase oin" -> "Saya mencuci muka"
                "hau prepara hahán" -> "Saya menyiapkan makanan"
                "loron ohin manas" -> "Hari ini panas"
                "udan monu" -> "Hujan turun"
                "anin boot" -> "Angin kencang"
                "rai maran" -> "Tanah kering"
                "rai bokon" -> "Tanah basah"
                "hau atu bá merkadu" -> "Saya akan pergi ke pasar"
                "hau bá ospital" -> "Saya pergi ke rumah sakit"
                "hau iha igreja" -> "Saya berada di gereja"
                "hau iha eskola" -> "Saya berada di sekolah"
                "uma ne'e furak" -> "Rumah ini indah"
                "dalan ne'e naruk" -> "Jalan ini panjang"
                "dalan ne'e badak" -> "Jalan ini pendek"
                "hau kole tebes" -> "Saya sangat lelah"
                "hau moras" -> "Saya sakit"
                "hau sente kontente" -> "Saya merasa senang"
                "hau sente triste" -> "Saya merasa sedih"
                "hau ta'uk" -> "Saya takut"
                "hau hakarak deskansa" -> "Saya ingin beristirahat"
                "ó bele mai aban" -> "Kamu bisa datang besok"
                "ita hasoru malu aban" -> "Kita bertemu besok"

                else ->
                    "Terjemahan tidak ditemukan"
            }
        }

        // ========================
        // JIKA KOMBINASI BAHASA
        // BELUM TERSEDIA
        // ========================

        return "Terjemahan untuk kombinasi bahasa ini belum tersedia"
    }
}
