package pnm.ti.classesandcollections

enum class Waktu {
    PAGI, SIANG, MALAM
}

data class JadwalSandra(
    val nama: String,
    val waktu: Waktu,
    val durasi: Int,
    val deskripsi: String? = null
)

fun main() {
    val jadwal = JadwalSandra(
        nama = "Berangkat Kuliah",
        waktu = Waktu.PAGI,
        durasi = 15,
        deskripsi = "Harus datang tepat waktu!"
    )
    println("Jadwalku Hari Ini: $jadwal")
}
