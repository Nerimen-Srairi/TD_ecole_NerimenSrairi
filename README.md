# TP Java — Gestion des personnes d’un établissement

Ce projet est un travail pratique de programmation orientée objet réalisé en Java. Il modélise les personnes d’un établissement, notamment les étudiants et les enseignants.

## Objectifs

Ce TP permet de mettre en pratique :

- la création de classes, d’attributs, de constructeurs, de getters et de méthodes ;
- l’héritage avec `extends` et l’appel au constructeur parent avec `super` ;
- les classes abstraites et les méthodes abstraites ;
- la redéfinition de méthodes avec `@Override` ;
- le polymorphisme à travers un tableau de type `Personne[]`.

## Structure du projet

Les classes Java se trouvent dans le package `ecole` :

```text
TP_Ecole_NomPrenom/
└── src/
    └── ecole/
        ├── Personne.java
        ├── Etudiant.java
        ├── Enseignant.java
        └── Main.java
```

- **Personne** : classe abstraite contenant le nom, le prénom et l’adresse e-mail communs. Elle déclare la méthode abstraite `getRole()` et fournit une méthode d’affichage des informations.
- **Etudiant** : hérite de `Personne` et ajoute un matricule, des notes, une méthode pour ajouter une note et une méthode pour calculer la moyenne.
- **Enseignant** : hérite de `Personne` et ajoute une spécialité ainsi qu’un nombre d’heures.
- **Main** : crée deux étudiants et deux enseignants, les place dans un tableau `Personne[]` et affiche leurs informations.

> Si vous avez réalisé la partie bonus, ajoutez également la classe `Cours` dans cette liste. Elle permet de représenter un cours, son enseignant responsable et les étudiants inscrits.

## polymorphisme

Le tableau est déclaré avec le type commun `Personne[]`, mais il contient des objets `Etudiant` et `Enseignant`. Lorsqu’on appelle `afficherInfos()`, Java exécute la version redéfinie par la classe réelle de chaque objet. Ainsi, le résultat dépend du rôle de l’objet, même si la variable est de type `Personne`.

## Réalisatrice

Nom et prénom : Srairi Nerimen 
Groupe : 2Lig 3
