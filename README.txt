============================================================
       GESTIONNAIRE DE CONTACTS - Java Collections
============================================================

DESCRIPTION

Application console en Java permettant de gérer une liste
de contacts (ajout, suppression, recherche, affichage).
Elle utilise les collections Java (ArrayList + HashMap)
et un système d'exceptions personnalisées.

FONCTIONNALITES

  - Ajouter un contact (nom, prénom, numéro)
  - Supprimer un contact existant
  - Rechercher un contact par nom et prénom
  - Afficher tous les contacts

STRUCTURE DU PROJET

  src/
  ├── Contact.java                    → Modèle du contact
  ├── ContactDejaExistantException.java  → Exception métier
  ├── ContactIntrouvableException.java   → Exception métier
  └── Main.java                       → Menu et logique principale

TECHNOLOGIES

  - Java 17+
  - Collections : ArrayList, HashMap
  - Regex pour la validation du numéro
  - Exceptions personnalisées (checked)

VALIDATION DU NUMERO

  Le numéro doit être un numéro togolais valide :
  - Exactement 8 chiffres
  - Commencer par : 70, 71, 77, 90, 91, 92, 93, 98 ou 99
  - Exemple valide : 90123456
  Une version ultérieure prendra en compte les numéros internationaux.

UTILISATION

  Compiler :
    javac src/*.java -d out/

  Lancer :
    java -cp out/ Main
  Le principe est simple: executer le fichier Main.java

BUT DU PROJET

  Projet réalisé dans le cadre de l'apprentissage
  des collections Java.


