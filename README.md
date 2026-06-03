# Gestionnaire de Contacts - Java Collections

## Description

Application console en Java permettant de gérer une liste de contacts (ajout, suppression, recherche et affichage).

Le projet utilise les collections Java (`ArrayList` et `HashMap`) ainsi qu'un système d'exceptions personnalisées pour assurer une gestion fiable des données.

---

## Fonctionnalités

- Ajouter un contact (nom, prénom, numéro)
- Supprimer un contact existant
- Rechercher un contact par nom et prénom
- Afficher tous les contacts

---

## Structure du projet

```text
src/
├── Contact.java                        # Modèle du contact
├── ContactDejaExistantException.java   # Exception métier
├── ContactIntrouvableException.java    # Exception métier
└── Main.java                           # Menu et logique principale
```

---

## Technologies utilisées

- Java 17+
- Collections Java :
  - `ArrayList`
  - `HashMap`
- Expressions régulières (Regex) pour la validation des numéros
- Exceptions personnalisées (Checked Exceptions)

---

## Validation du numéro de téléphone

Le numéro doit respecter les règles suivantes :

- Contenir exactement **8 chiffres**
- Commencer par l'un des préfixes suivants :
  - `70`
  - `71`
  - `77`
  - `90`
  - `91`
  - `92`
  - `93`
  - `98`
  - `99`

### Exemple valide

```text
90123456
```

> Une version future pourra prendre en charge les numéros internationaux.

---

## Compilation et exécution

### Compilation

```bash
javac src/*.java -d out/
```

### Exécution

```bash
java -cp out/ Main
```

Ou simplement exécuter le fichier `Main.java` depuis votre IDE préféré.

---

## Objectif pédagogique

Ce projet a été réalisé dans le cadre de l'apprentissage :

- des collections Java ;
- de la programmation orientée objet (POO) ;
- de la gestion des exceptions personnalisées ;
- de la validation de données avec les expressions régulières.

---

## Auteur

Projet réalisé dans le cadre d'exercices pratiques sur Java.
