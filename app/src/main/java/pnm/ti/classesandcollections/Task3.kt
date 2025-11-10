package pnm.ti.classesandcollections

fun main() {
    val kegiatanSandra = mutableListOf(
        JadwalSandra("Bangun tidur", Waktu.PAGI, 1),
        JadwalSandra("Sarapan", Waktu.PAGI, 10),
        JadwalSandra("Belajar Kotlin", Waktu.SIANG, 40),
        JadwalSandra("Nonton Drama", Waktu.MALAM, 60)
    )

    println("Daftar Aktivitas Sandra:")
    kegiatanSandra.forEach { println(it) }
}
