# Profil développeur Compose — v2

## Description

Deuxième version de mon application Android « Profil développeur », réalisée avec Jetpack Compose et Material Design 3.
L'écran présente mon profil (Fabien Lubin, développeur full-stack en alternance) : un avatar avec un badge de disponibilité, le nom, le rôle, une courte description, la liste de mes compétences, mes projets et expériences, et une zone de contact.
Deux actions sont proposées : « Contacter » et « Portfolio ». Leurs clics remontent par des callbacks jusqu'à `MainActivity`, qui ne fait rien pour l'instant (fonctions vides commentées).

Les données sont locales : elles sont écrites en Kotlin dans `data/Profil.kt`. Il n'y a ni API, ni base de données, ni ViewModel.

## Organisation du code

```
app/src/main/java/com/example/profildeveloppeur/
├── MainActivity.kt            → Scaffold + appel de l'écran
├── ProfilDeveloppeur.kt       → EcranProfil (LazyColumn) + previews clair / sombre
├── data/Profil.kt             → data classes Profil et Projet + deux profils d'exemple
└── ui/
    ├── components/
    │   ├── EnTeteProfil.kt    → EnTeteProfil, AvatarAvecBadge
    │   ├── TechnologyChip.kt  → TechnologyChip, ListeCompetences (LazyRow)
    │   ├── ProjectCard.kt     → ProjectCard
    │   ├── CarteContact.kt    → CarteContact, ChampInformation
    │   └── TitreSection.kt    → TitreSection
    └── theme/                 → Color.kt, Theme.kt, Type.kt, Shape.kt
```

## Composants Compose utilisés

| Composant | Où | Rôle |
|---|---|---|
| `Text` | partout | nom, rôle, description, titres, contenu des cartes |
| `Button` | `EnTeteProfil` | action principale « Contacter » |
| `OutlinedButton` | `EnTeteProfil` | action secondaire « Portfolio » |
| `Icon` | boutons, titres de section, étiquettes, cartes, champs | accompagne une information ou une action |
| `Image` | `AvatarAvecBadge` | avatar *placeholder* (vecteur `avatar_placeholder.xml` teinté avec la couleur du thème) |
| `Card` | `ProjectCard` | regroupe un projet |
| `OutlinedCard` | `CarteContact` | regroupe les informations de contact |
| `OutlinedTextField` (`readOnly = true`) | `ChampInformation` | affiche e-mail, localisation et disponibilité avec un label et une icône, sans saisie possible |
| `Surface` | en-tête, badge, étiquettes, icône des cartes | zones colorées qui suivent le thème |
| `Scaffold` | `MainActivity` | structure de l'écran et `innerPadding` |

## Layouts utilisés

- **`Column`** : structure verticale de l'en-tête, du contenu des cartes et de la carte contact.
- **`Row`** : boutons côte à côte (`weight(1f)` pour qu'ils aient la même largeur), icône + titre dans `TitreSection`, icône + texte dans `TechnologyChip`, icône + titre dans `ProjectCard`.
- **`Box`** : `AvatarAvecBadge` superpose un badge « disponible » (`Alignment.BottomEnd`) sur l'avatar. Dans `ProjectCard`, une `Box` centre l'icône dans son carré coloré.
- **`Spacer`** : espaces verticaux dans l'en-tête et les cartes, espaces horizontaux entre une icône et son texte.
- **`Surface`** : la zone de l'en-tête (`primaryContainer`, coins `extraLarge`) est la zone visuelle principale de l'écran.
- **`LazyColumn`** et **`LazyRow`** : voir ci-dessous.

## Les listes : `LazyColumn` et `LazyRow`

**`LazyColumn` (écran entier).** `EcranProfil` est une `LazyColumn`. Les blocs uniques (en-tête, titres de section, compétences, contact) sont ajoutés avec `item { }`. Les projets sont ajoutés avec `items(profil.projets, key = { it.titre })` : la liste crée une `ProjectCard` par projet, et seules les cartes visibles sont composées. La `key` permet à Compose de reconnaître chaque projet si la liste change. Le contenu défile, ce qui évite qu'il soit coupé sur un petit écran.

**`LazyRow` (compétences).** `ListeCompetences` affiche une `TechnologyChip` par compétence dans une `LazyRow` horizontale. Elle a un `contentPadding` horizontal de 16.dp au lieu d'un `padding` : la première étiquette est alignée avec le reste de l'écran, et la liste défile jusqu'aux bords.

Une `LazyRow` peut être placée dans une `LazyColumn`, car elles défilent dans des directions différentes.

Chaque élément de liste est affiché par un composable réutilisable (`ProjectCard`, `TechnologyChip`) qui ne reçoit que ses données et un `modifier`.

## Choix du thème

- **Couleurs (`MaterialTheme.colorScheme`)** : j'ai remplacé le violet du modèle Android Studio par une palette bleu canard (primaire), indigo (secondaire) et ambre (accent). Chaque rôle (`primary`, `primaryContainer`, `secondaryContainer`, `tertiary`, `surfaceContainerLow`…) est défini pour le **thème clair** et pour le **thème sombre**, et les composants n'utilisent que ces rôles, jamais une couleur écrite en dur. Résultat : tout l'écran change de thème automatiquement.
- **Thème clair / sombre** : `ProfilDeveloppeurTheme` suit `isSystemInDarkTheme()`. Un fichier `values-night/themes.xml` évite un fond blanc au démarrage en mode sombre.
- **Couleurs dynamiques désactivées** (`dynamicColor = false` par défaut) : sur Android 12+, elles remplaceraient ma palette par les couleurs du fond d'écran. Je préfère garder une identité visuelle stable.
- **Typographie (`MaterialTheme.typography`)** : titres plus gras (`headlineMedium` pour le nom, `titleLarge` pour les sections, `titleMedium` pour les cartes), texte courant en `bodyMedium`, étiquettes en `labelLarge` / `labelMedium`.
- **Formes (`MaterialTheme.shapes`)** : coins arrondis définis dans `Shape.kt` et utilisés par rôle : `small` pour les étiquettes et les champs, `medium` pour les cartes projets, `large` pour la carte contact, `extraLarge` pour l'en-tête.

## Previews

- `ProfilClairPreview` : écran complet, thème clair, mon profil.
- `ProfilSombrePreview` : écran complet, thème sombre (`uiMode = UI_MODE_NIGHT_YES`), profil fictif de Camille (non disponible, donc sans badge).
- Previews de composants : `EnTeteProfilPreview`, `ListeCompetencesPreview`, `ProjectCardPreview`, `CarteContactPreview`.

## Captures d'écran

| Thème clair | Thème sombre |
|---|---|
| <img src="docs/capture-clair.png" alt="Profil développeur en thème clair" width="300"> | <img src="docs/capture-sombre.png" alt="Profil développeur en thème sombre" width="300"> |

## Quelles notions du chapitre Compose UI avez-vous réutilisées dans cette application ?

J'ai réutilisé les **composants fondamentaux** (`Text`, `Button`, `Icon`, `Image`, `Card`, `OutlinedTextField` en lecture seule) et les **layouts** (`Column`, `Row`, `Box` pour superposer le badge sur l'avatar, `Spacer`, `Surface`).
J'ai utilisé deux **listes modernes** : une `LazyColumn` pour tout l'écran et les projets, et une `LazyRow` pour les compétences. Chaque élément est affiché par une **carte réutilisable** (`ProjectCard`, `TechnologyChip`) qui reçoit ses données en paramètre.
Enfin, j'ai personnalisé **Material Design 3** (`colorScheme`, `typography`, `shapes`) avec un **thème clair et un thème sombre** que tous les composants utilisent. Les bonnes pratiques du premier devoir sont toujours là : paramètres, `modifier` passé par le parent, callbacks et previews.

## Lancer le projet

1. Ouvrir le dossier dans Android Studio.
2. Laisser la synchronisation Gradle se terminer.
3. Ouvrir `ProfilDeveloppeur.kt` en mode *Split* pour voir les previews, ou lancer l'application sur un émulateur.
4. Pour voir le thème sombre sur l'émulateur : *Paramètres → Affichage → Thème sombre*.
