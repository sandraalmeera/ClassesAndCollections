package pnm.ti.classesandcollections

data class AktivitasSandra(
    val namaKegiatan: String,
    val durasiMenit: Int,
    val catatan: String? = null
)

fun main() {
    val kegiatan = AktivitasSandra(
        namaKegiatan = "Belajar Kotlin",
        durasiMenit = 30,
        catatan = "Harus paham Classes dan Collections!"
    )

    println("Program Sandra: $kegiatan")
}
