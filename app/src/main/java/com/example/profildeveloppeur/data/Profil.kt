package com.example.profildeveloppeur.data

/**
 * Un projet ou une expérience affiché dans une ProjectCard.
 */
data class Projet(
    val titre: String,
    val contexte: String,
    val description: String,
    val technologies: List<String>
)

/**
 * Toutes les informations affichées sur l'écran de profil.
 * Les données sont locales : elles sont écrites directement dans le code.
 */
data class Profil(
    val nom: String,
    val role: String,
    val description: String,
    val competences: List<String>,
    val projets: List<Projet>,
    val email: String,
    val localisation: String,
    val disponibilite: String,
    val disponible: Boolean
)

val profilFabien = Profil(
    nom = "Fabien Lubin",
    role = "Développeur full-stack en alternance",
    description = "En alternance chez France Cyber Défense, je conçois des applications " +
        "web et mobiles performantes et sécurisées, de la maquette à la mise en production.",
    competences = listOf(
        "Kotlin",
        "Jetpack Compose",
        "Vue.js / Nuxt",
        "FastAPI",
        "React Native",
        "TypeScript",
        "Docker",
        "Git"
    ),
    projets = listOf(
        Projet(
            titre = "Applications web internes",
            contexte = "Alternance · France Cyber Défense",
            description = "Conception et développement d'applications web sécurisées, " +
                "du front-end à l'API, jusqu'à la mise en production.",
            technologies = listOf("Vue.js / Nuxt", "FastAPI", "Docker")
        ),
        Projet(
            titre = "Portfolio fabienlubin.fr",
            contexte = "Projet personnel",
            description = "Site personnel qui présente mon parcours et mes réalisations.",
            technologies = listOf("Nuxt", "TypeScript")
        ),
        Projet(
            titre = "Profil développeur Compose",
            contexte = "Projet de cours · Android",
            description = "Cette application : une fiche profil construite avec des " +
                "composables réutilisables et Material Design 3.",
            technologies = listOf("Kotlin", "Jetpack Compose", "Material 3")
        )
    ),
    email = "mrcoolbayshare@gmail.com",
    localisation = "France",
    disponibilite = "Disponible pour des missions",
    disponible = true
)

// Profil fictif utilisé dans les previews pour vérifier que les composables
// fonctionnent avec d'autres données.
val profilCamille = Profil(
    nom = "Camille Martin",
    role = "Développeuse Android junior",
    description = "Passionnée par les interfaces mobiles, je construis des " +
        "applications claires et accessibles avec Kotlin et Jetpack Compose.",
    competences = listOf("Kotlin", "Jetpack Compose", "Material 3", "Git", "Figma"),
    projets = listOf(
        Projet(
            titre = "Appli de recettes",
            contexte = "Projet d'école · 2025",
            description = "Liste de recettes avec fiches détaillées et mode sombre.",
            technologies = listOf("Kotlin", "Compose")
        ),
        Projet(
            titre = "Stage développement mobile",
            contexte = "Stage · 2 mois",
            description = "Refonte de plusieurs écrans d'une application existante en Compose.",
            technologies = listOf("Kotlin", "Compose", "Git")
        )
    ),
    email = "camille.martin@example.com",
    localisation = "Lyon",
    disponibilite = "En recherche de stage",
    disponible = false
)
