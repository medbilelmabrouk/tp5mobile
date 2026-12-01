# Compte Rendu — TP5 : Intents Explicites et Implicites (Calcul d'IMC)

| Champ | Détail |
| :--- | :--- |
| **Établissement** | Faculté des Sciences de Sfax — Département d'informatique et de communication |
| **Année Universitaire** | 2026–2027 |
| **Filière** | LSI3 |
| **Matière** | Développement Mobile |
| **Enseignante** | Fourati Héla |
| **Étudiant** | Mohamed Bilel Mabrouk |
| **Lien GitHub** | `https://github.com/<votre-username>/med_bilel_mabrouk_TP5_IMC` |

---

## Objectifs du TP
- Passer d'une activité à une autre avec un **Intent Explicite** et transférer des données (`putExtra` / `getExtras`).
- Déclencher une application externe (composeur téléphonique sur le numéro `123`) avec un **Intent Implicite** (`Intent.ACTION_DIAL`).
- Manipuler les ressources de couleurs (`colors.xml`) et modifier dynamiquement la couleur d'un `TextView` via `setTextColor()`.

---

## I. Ressources & Interfaces Graphiques (IHM)

### 1. Couleurs (`res/values/colors.xml`)
Ajout des couleurs demandées : `colorPrimary`, `colorPrimaryDark`, `colorAccent`, `colorRed`, `colorGreen`, `colorOrange`.

### 2. Activité 1 (`activity_main.xml`)
Formulaire de calcul d'IMC dans un `LinearLayout` vertical :
- Titre `Calcul d'IMC`.
- Trois `EditText` (`etPrenom`, `etPoids`, `etTaille`).
- Un `RadioGroup` horizontal contenant `rbHomme` et `rbFemme`.
- Un `Button` `btnCalculer` (`"CALCULER"`).

> **[CAPTURE D'ÉCRAN 1 : `colors.xml` et interface `activity_main.xml` (Design / Émulateur)]**

### 3. Activité 2 (`activity_resultat.xml`)
Interface affichant :
- Deux `TextView` : `textIMC` (valeur de l'IMC calculée) et `textETAT` (interprétation OMS colorée dynamiquement).
- Deux `Button` : `btnBack` (`"RETOUR"`) et `btnCall` (`"Appeler 123"`).

> **[CAPTURE D'ÉCRAN 2 : Interface `activity_resultat.xml`]**

---

## II. Logique Java & Intents (`MainActivity.java` et `ResultatActivity.java`)

### 1. Calcul d'IMC et Intent Explicite (`MainActivity.java`)
- Calcul de l'IMC selon la formule : $\text{IMC} = \frac{\text{poids}}{\text{taille}^2}$.
- Création d'un `Intent` explicite vers `ResultatActivity.class` avec `putExtra("prenom", ...)`, `putExtra("civilite", ...)` et `putExtra("imc", ...)`.

> **[CAPTURE D'ÉCRAN 3 : Code complet de `MainActivity.java`]**

### 2. Affichage, couleur dynamique, Retour et Intent Implicite (`ResultatActivity.java`)
- Affichage du résultat dans `textIMC` et interprétation OMS dans `textETAT` avec `setTextColor()` :
  - `< 18.5` : `Maigreur` (`colorOrange`)
  - `18.5` à `25` : `Normal` (`colorGreen`)
  - `25` à `30` : `Surpoids` (`colorOrange`)
  - `> 30` : `Obésité` (`colorRed`)
- Bouton `btnBack` : appel à `finish()` pour revenir à `MainActivity`.
- Bouton `btnCall` : **Intent Implicite** `new Intent(Intent.ACTION_DIAL)` avec `Uri.parse("tel:123")` pour ouvrir le composeur téléphonique sur `123`.

> **[CAPTURE D'ÉCRAN 4 : Code complet de `ResultatActivity.java`]**

> **[CAPTURE D'ÉCRAN 5 : Exécution — Saisie dans `MainActivity`, résultat dans `ResultatActivity`, et ouverture du composeur sur `123`]**

---

## Conclusion
Ce TP5 m'a permis de combiner les **Intents explicites** (navigation interne avec passage de données) et les **Intents implicites** (`ACTION_DIAL` pour interagir avec le téléphone), tout en gérant les couleurs et la mise en forme dynamique en Java.
