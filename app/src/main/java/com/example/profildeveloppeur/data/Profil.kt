package com.example.profildeveloppeur.data

/**
 * Un projet ou une expérience affiché dans une ProjectCard.
 * L'id permet de distinguer deux projets (clé de liste, favoris).
 */
data class Projet(
    val id: Int,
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
    role = "Développeur full-stack",
    description = "Spécialisé Vue.js / Nuxt et FastAPI, et en mobile React Native, je conçois " +
        "des applications web et natives performantes et sécurisées, de la maquette à la " +
        "mise en production. En alternance en cyberdéfense, disponible en freelance.",
    competences = listOf(
        "Vue.js / Nuxt",
        "TypeScript",
        "React Native",
        "FastAPI",
        "Python",
        "Node.js",
        "Tailwind CSS",
        "Docker",
        "CI/CD",
        "Kotlin"
    ),
    projets = listOf(
        Projet(
            id = 1,
            titre = "France CyberDefense",
            contexte = "Alternance · déc. 2025 – aujourd'hui",
            description = "Outils internes pour les équipes de supervision, interfaces de " +
                "restitution et API pour exploiter les données de sécurité, génération de rapports.",
            technologies = listOf("Docker", "CI/CD")
        ),
        Projet(
            id = 2,
            titre = "Agreego",
            contexte = "Alternance · fév. – déc. 2025",
            description = "Fonctionnalités front-end et back-end pour des solutions internes, " +
                "API en Next.js et intégration de Google Maps.",
            technologies = listOf("Next.js", "Google Maps API")
        ),
        Projet(
            id = 3,
            titre = "HK-Tech",
            contexte = "Stage · juin – août 2024",
            description = "Interfaces web en Vue.js / Nuxt et modules FastAPI pour automatiser " +
                "des traitements de données, de la conception à la production.",
            technologies = listOf("Vue.js", "Nuxt", "Python", "FastAPI", "Docker")
        ),
        Projet(
            id = 4,
            titre = "L'Univers — Sedan",
            contexte = "Client · site vitrine",
            description = "Site du bar L'Univers : contrôle d'âge, carte des boissons, galerie " +
                "et page de localisation avec horaires.",
            technologies = listOf("Nuxt", "Vue 3", "Vercel")
        ),
        Projet(
            id = 5,
            titre = "fabienlubin.fr",
            contexte = "Projet personnel · code ouvert",
            description = "Mon portfolio, avec un formulaire de contact durci (validation " +
                "stricte, limitation de débit) et des tests de sécurité rejouables.",
            technologies = listOf("Nuxt 4", "Tailwind 4", "Nitro", "Zod")
        )
    ),
    email = "bonjour@fabienlubin.fr",
    localisation = "Reims (Grand Est) · missions à distance",
    disponibilite = "Disponible pour des missions freelance",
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
            id = 1,
            titre = "Appli de recettes",
            contexte = "Projet d'école · 2025",
            description = "Liste de recettes avec fiches détaillées et mode sombre.",
            technologies = listOf("Kotlin", "Compose")
        ),
        Projet(
            id = 2,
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
