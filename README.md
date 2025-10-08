# Course d’Animaux

## Description
Simulation d’une course entre animaux dans la console. Chaque animal avance de manière aléatoire et indépendante, et le premier à franchir la ligne d’arrivée gagne.

---

## Classes principales

### `Animal` (abstract / sealed / Thread)
- Représente un animal avec nom, emoji et position.
- J'ai choisi d'extends sur `Thread` plutôt que sur `Runnable` pour une gestion **"autonome"**.
- La méthode `run()` gère l’avancement aléatoire et la déclaration de victoire via `Race`.

### `Race`
- Contient la liste des animaux, la distance, le vainqueur et l’état de la course.
- Méthodes pour ajouter un animal, déclarer un vainqueur et afficher progression/classement.
- `synchronized` et `volatile` garantissent qu’un seul vainqueur est déclaré correctement.

### `Display` (Thread)
- Affiche périodiquement la progression des animaux.
- Affiche uniquement le classement final à la fin pour éviter les répétitions.

### `Arbitre` (Thread)
- Affiche régulièrement le classement provisoire pendant la course.
- Permet au joueur de suivre l’évolution de chaque animal sans attendre la fin.

### `Main`
- Instancie la course, les animaux et le display.
- Lance tous les threads (`start()`) et attend leur fin (`join()`).

---

## Fonctionnement
1. Tous les animaux avancent "simultanément" à leur rythme.
2. Le `Display` suit la course toutes les 0,5 secondes.
3. L’`Arbitre` affiche le classement provisoire toutes les 0,5 secondes.
4. Dès qu’un animal atteint la distance, il est déclaré vainqueur.
5. Le classement final est affiché après la fin de la course.
