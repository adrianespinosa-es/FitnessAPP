
package com.adrian.fitnessapp.data

data class UserProfile(
    val nom: String = "Laia Soler",
    val email: String = "laia.soler@exemple.com",
    val edat: Int = 25,
    val dataNaixement: String = "14/05/1999",
    val genere: String = "Dona",
    val alcada: Int = 165,
    val pes: Double = 60.0,
    val objectiuPes: Double = 55.0,
    val objectiuPrincipal: String = "Guanyar massa muscular",
    val objectiusSecundaris: List<String> = listOf(
        "Millorar la salut",
        "Mantenir el pes"
    ),
    val nivellActivitat: String = "Moderat",
    val descripcioActivitat: String = "Entreno 3-4 vegades per setmana",
    val preferenciesAlimentaries: String = "Omnívor/a",
    val horesDeSon: String = "7-8 hores"
) {
    val alçada: Int
        get() = alcada

    val objectiu: String
        get() = objectiuPrincipal
}
