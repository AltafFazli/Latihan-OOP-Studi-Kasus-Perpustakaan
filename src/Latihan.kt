

class Mobil {
    var warna : String = "Merah"
    var kecepatan : Int = 0
    var jenis : String = "Sedan"

    fun jalan (){
        println("Mobil anda memiliki kecepatan $kecepatan Km/Jam, Bertipe $jenis, dan Berwarna $warna")
    }
    fun berhenti(){
        println("Mobil berhenti");
    }
}

class Mahasiswa(
    val nama : String,
    val nim : String,
    val jurusan : String,
    val nilaiTugas : Double,
    val nilaiUjian : Double,
) {
    init{
        perkenalan()
        validator()
        HitungNilaiAkhir()
        TampilkanData()
        tentukanGrade()
        infoMahasiswa()
    }

    //Tambahkan sebuah fungsi untuk memvalidasi, jik nim kurang dari 6 karakter
    //maka muncul keterangan nim tidak valid
    //pengecekan ini dijalankan otomatis pada saat membuat objek
    fun perkenalan (){
        println("Perkenalkan Nama saya $nama, dengan NIM $nim dari Jurusan $jurusan")
    }
    private fun validator(){
        if (nim.length < 6  ) {
            println("NIM tidak valid harus > 6 karakter")
        } else {
            println("Nim Valid untuk $nama")
        }
    }

    fun HitungNilaiAkhir(): Double {
        val nilaiAkhir = (nilaiTugas *0.4) + (nilaiUjian *0.6)
        return nilaiAkhir
    }

    fun tentukanGrade() : Char {
        val nilaiAkhir = HitungNilaiAkhir()
        return when {
            nilaiAkhir >= 85 -> 'A'
            nilaiAkhir >= 70 -> 'B'
            nilaiAkhir >= 55 -> 'C'
            nilaiAkhir >= 40 -> 'D'
            else -> 'E'

        }
    }

    fun Monev() : String {
        val nilaiAkhir = HitungNilaiAkhir()
        return when {
            nilaiAkhir < 60 -> "Tidak Lulus"
            else  -> "Lulus"
        }
    }

    fun infoMahasiswa(){
        println("Nama: $nama | NIM: $nim | Jurusan: $jurusan")
        println("Nilai Akhir: ${HitungNilaiAkhir()} | Grade : ${tentukanGrade()}")
        println("Anda ${Monev()}")
        println("--------------------------------------------")
    }

    fun TampilkanData(){
        println("Nilai Akhir $nama adalah ${HitungNilaiAkhir()} dan anda masuk ke dalam grade ${tentukanGrade()}")
    }
}

fun main() {
    /*var mobil1 = Mobil()
    var mobil2 = Mobil()
    var mobil3 = Mobil()

    mobil1.kecepatan = 180
    mobil2.jenis = "Sedan"
    mobil3.warna = "Biru"

    mobil1.jalan()
    mobil2.berhenti()*/

    val mhs1 = Mahasiswa("Sakha", "224443025", "AE", nilaiTugas = 80.0, nilaiUjian = 90.0)
    val mhs2 = Mahasiswa("Barra", "224443030", "AE", nilaiTugas = 50.0, nilaiUjian = 50.0)
    //mhs1.perkenalan()

}