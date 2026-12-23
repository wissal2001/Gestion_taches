# Gestionnaire de tâches

Application console en Java pour organiser ses tâches.

## Fonctionnalités
- Ajouter une tâche avec une priorité (basse, moyenne, haute)
- Lister les tâches
- Marquer une tâche comme terminée
- Supprimer une tâche
- Sauvegarde dans le fichier `taches.txt`

## Prérequis
JDK 17 ou plus récent.

## Lancement
Depuis le dossier du projet :

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Utilisation
Au menu, tape un chiffre puis Entrée : `1` lister, `2` ajouter, `3` terminer, `4` supprimer, `0` quitter.

## Structure
| Fichier (`src/`) | Rôle |
|---|---|
| `Main.java` | Menu et saisie au clavier |
| `GestionnaireTaches.java` | Liste des tâches et sauvegarde |
| `Tache.java` | Une tâche : titre, priorité, état |
| `Priorite.java` | Les niveaux de priorité |

## Améliorations possibles
- Dates limites
- Tri par priorité
- Interface graphique
