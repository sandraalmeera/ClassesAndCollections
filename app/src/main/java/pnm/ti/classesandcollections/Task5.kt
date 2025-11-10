package pnm.ti.classesandcollections

fun main() {
    val kegiatanSandra = mutableListOf(
        JadwalSandra("Bangun tidur", Waktu.PAGI, 1),
        JadwalSandra("Sarapan", Waktu.PAGI, 10),
        JadwalSandra("Belajar Kotlin", Waktu.SIANG, 40),
        JadwalSandra("Skincare Malam", Waktu.MALAM, 60),
        JadwalSandra("Menonton Film", Waktu.MALAM, 45)
    )

    val kelompokWaktu = kegiatanSandra.groupBy { it.waktu }

    println("Total aktivitas Sandra berdasarkan waktu:")
    kelompokWaktu.forEach { (kunci, data) ->
        println("$kunci: ${data.size} kegiatan")
    }
}
