# Profil développeur interactif

## Description

Troisième version de mon application Android « Profil développeur » (Jetpack Compose, Material Design 3).
La fiche profil devient un petit portfolio interactif. On peut maintenant :

- **rechercher un projet** par son titre, une technologie, l'entreprise ou le type (stage, alternance, client…) ou un mot de la description. La recherche ignore les majuscules et les accents, et la liste se met à jour pendant la frappe ;
- **ajouter ou retirer un projet des favoris** avec le cœur de chaque carte. Un favori a un cœur plein et une bordure colorée ;
- **afficher uniquement les favoris** avec le filtre « Favoris uniquement » ;
- voir le **nombre de projets affichés** (« Aucun projet affiché », « 1 projet affiché », « 4 projets affichés »), qui suit la recherche et le filtre. Un message s'affiche quand aucun projet ne correspond ;
- **afficher ou masquer les informations de contact**.

Les données restent locales, écrites en Kotlin dans `data/Profil.kt`. Elles reprennent les informations de mon portfolio [fabienlubin.fr](https://fabienlubin.fr). Il n'y a ni API, ni base de données, ni persistance.

## États gérés par l'application

État principal, dans `ProfilUiState` et géré par `ProfilViewModel` :

| Propriété | Type | Rôle |
|---|---|---|
| `profil` | `Profil` | données du profil : nom, rôle, compétences, projets, contact |
| `recherche` | `String` | texte du champ de recherche |
| `favorisUniquement` | `Boolean` | filtre « Favoris uniquement » activé ou non |
| `idsFavoris` | `Set<Int>` | identifiants des projets favoris |
| `projetsAffiches` | `List<Projet>` | liste réellement affichée après recherche et filtre. Le nombre affiché est sa taille |

État local, dans le composable `CarteContact` : `contactVisible` (`Boolean`), qui indique si les informations de contact sont dépliées.

## État local

> Quel état avez-vous conservé directement dans un composable et pourquoi ?

J'ai gardé l'état **« informations de contact affichées / masquées »** (`contactVisible`) dans le composable `CarteContact`, avec `rememberSaveable { mutableStateOf(false) }`.

Cet état ne sert qu'à l'affichage de cette carte. Aucun autre élément de l'écran n'en a besoin, et il n'y a aucune règle métier derrière. Le placer dans le ViewModel alourdirait l'état principal sans rien apporter. J'ai choisi `rememberSaveable` plutôt que `remember` pour que la carte reste dépliée après une rotation de l'écran.

## State Hoisting

> Pourquoi votre composable d'écran principal peut-il être considéré comme stateless ?

`EcranProfil` ne crée et ne stocke aucun état principal. Il n'y a aucun `remember`, `mutableStateOf` ou ViewModel dans ce composable.

- Il **reçoit les valeurs** à afficher en paramètres : `profil`, `recherche`, `favorisUniquement`, `idsFavoris`, `projetsAffiches`.
- Il **remonte les actions** de l'utilisateur par des callbacks : `onRechercheChange`, `onFiltreFavorisClick`, `onFavoriClick(idProjet)`, `onContacterClick`, `onPortfolioClick`.

L'état est donc « remonté » (*hoisted*) au-dessus de l'écran. `EcranProfil` ne sait pas d'où viennent les données. C'est ce qui permet aux previews de lui passer des valeurs écrites à la main, sans ViewModel.
Les composants enfants suivent le même principe. Par exemple, `ProjectCard` reçoit `estFavori` et `onFavoriClick`, et `BarreRecherche` reçoit `recherche` et `onRechercheChange`.

## ViewModel

> Quel est le rôle de votre ViewModel dans cette application ?

`ProfilViewModel` **détient et fait évoluer l'état principal** de l'écran. Il expose une fonction par action de l'utilisateur :

- `onRechercheChange(texte)` met à jour le texte de recherche ;
- `onFiltreFavorisClick()` active ou désactive le filtre des favoris ;
- `onFavoriClick(idProjet)` ajoute le projet aux favoris, ou l'en retire s'il y est déjà.

Après chaque action, il recalcule `projetsAffiches` avec la fonction `filtrerProjets`. La liste reste donc toujours cohérente avec la recherche, le filtre et les favoris. Par exemple, retirer un favori pendant que le filtre est actif le fait disparaître de la liste.
Le ViewModel survit aux changements de configuration (rotation), donc la recherche et les favoris ne sont pas perdus. Il ne dépend d'aucun composant Compose : il ne manipule que des données.

## StateFlow

> Comment l'interface est-elle informée lorsqu'un état change ?

Dans le ViewModel, l'état est stocké dans un `MutableStateFlow` **privé** (`_uiState`) : lui seul peut le modifier. L'interface voit seulement sa version **publique en lecture seule** : `uiState: StateFlow<ProfilUiState>`, obtenue avec `asStateFlow()`.

Quand l'utilisateur agit (il tape une lettre, touche un cœur ou le filtre) :

1. l'écran appelle un callback, qui appelle la fonction du ViewModel ;
2. le ViewModel crée un **nouvel** `ProfilUiState` avec `copy()` et le publie avec `_uiState.update { … }` ;
3. dans `ProfilContainer`, `collectAsState()` reçoit ce nouvel état et le transforme en `State` Compose ;
4. Compose voit que l'état a changé et **recompose** les composables qui l'utilisent. La liste, le compteur et les cœurs se mettent à jour.

L'interface ne va jamais chercher les données elle-même : elle observe le `StateFlow`, et c'est lui qui la prévient.

## Organisation du code

```
app/src/main/java/com/example/profildeveloppeur/
├── MainActivity.kt                → thème + Scaffold, appelle ProfilContainer
├── ProfilDeveloppeur.kt           → EcranProfil (écran stateless) + previews
├── data/Profil.kt                 → data classes Profil / Projet (avec id) + données locales
└── ui/
    ├── profil/
    │   ├── ProfilUiState.kt       → état UI + fonction filtrerProjets
    │   ├── ProfilViewModel.kt     → ViewModel, StateFlow, actions
    │   └── ProfilContainer.kt     → lien ViewModel ↔ écran
    ├── components/
    │   ├── RechercheProjets.kt    → BarreRecherche, FiltreEtCompteur, MessageAucunProjet
    │   ├── ProjectCard.kt         → carte projet avec bouton favori
    │   ├── CarteContact.kt        → contact dépliable (état local)
    │   ├── EnTeteProfil.kt        → avatar, nom, rôle, boutons
    │   ├── TechnologyChip.kt      → compétences en LazyRow
    │   └── TitreSection.kt
    └── theme/                     → couleurs clair / sombre, typo, formes
```

| Élément | Rôle |
|---|---|
| `ProfilViewModel` | gère l'état principal et les actions (recherche, filtre, favoris) |
| `ProfilUiState` | regroupe en un seul objet immuable tout ce que l'écran affiche |
| `ProfilContainer` | récupère le ViewModel avec `viewModel()`, collecte le `StateFlow` avec `collectAsState()`, passe les valeurs et les fonctions du ViewModel à l'écran |
| `EcranProfil` | écran stateless : affiche l'état reçu et remonte les événements |
| `ProjectCard` | carte réutilisable d'un projet, avec le cœur favori |
| `BarreRecherche` / `FiltreEtCompteur` | champ de recherche, filtre favoris et nombre de projets affichés |
| `CarteContact` | seul composable stateful de l'écran (état local `contactVisible`) |

Flux de données :

```
ProfilViewModel ──publie un état──▶ ProfilContainer ──collecte et transmet──▶ EcranProfil
       ▲                                                                       │
       └──────────────────────────── événement (callback) ─────────────────────┘
```

## Previews

Les previews appellent directement `EcranProfil` (stateless) avec des valeurs écrites à la main, sans ViewModel :

1. `EcranProfilEtatInitialPreview` (thème clair) : recherche vide, tous les projets affichés, aucun favori.
2. `EcranProfilRechercheFavorisPreview` (thème sombre) : recherche « nuxt », filtre favoris activé, trois favoris. Deux projets sont affichés.
3. `EcranProfilAucunResultatPreview` : profil fictif, recherche sans résultat, avec le message « Aucun projet ne correspond… ».

Il y a aussi des previews de composants : carte projet favori / non favori, carte contact repliée / dépliée, recherche et filtre.

## Lancer le projet

1. Ouvrir le dossier dans Android Studio et laisser la synchronisation Gradle se terminer.
2. Lancer l'application sur un émulateur, ou ouvrir `ProfilDeveloppeur.kt` en mode *Split* pour voir les previews.
