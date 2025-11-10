package pnm.ti.classesandcollections

fun main() {
    val kegiatanSandra = mutableListOf(
        JadwalSandra("Bangun tidur", Waktu.PAGI, 1),
        JadwalSandra("Sarapan", Waktu.PAGI, 10),
        JadwalSandra("Belajar Kotlin", Waktu.SIANG, 40),
        JadwalSandra("Skincare Malam", Waktu.MALAM, 60),
        JadwalSandra("Menonton Film", Waktu.MALAM, 45)
    )

    println("Jadwal Sandra diurutkan berdasarkan durasi:")
    kegiatanSandra.sortedBy { it.durasi }.forEach { println(it) }

    println("\nProgram ini dibuat khusus untuk Sandra")
}
