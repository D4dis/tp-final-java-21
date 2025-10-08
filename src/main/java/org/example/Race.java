package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Race {
    private final int distanceTotal;
    private volatile boolean courseFinie = false;
    private Animal vainqueur = null;
    private final List<Animal> animaux = new ArrayList<>();

    public Race(int distanceTotal) {
        this.distanceTotal = distanceTotal;
    }

    public int getDistanceTotal() {
        return distanceTotal;
    }

    public void ajouterAnimal(Animal a) {
        animaux.add(a);
    }

    public boolean isCourseFinie() {
        return courseFinie;
    }

    public synchronized void declarerVainqueur(Animal a) {
        if (!courseFinie) {
            courseFinie = true;
            vainqueur = a;
            System.out.println("\n🏁 " + a.getNom() + " (" + a.getEmoji() + ") a remporté la course\n");
        }
    }

    public List<Animal> getAnimaux() {
        return new ArrayList<>(animaux);
    }

    public void afficherProgression() {
        for (Animal a : animaux) {
            a.afficherLigne();
        }
        System.out.println();
    }

    public void afficherClassementProvisoire() {
        System.out.println("🔹 Classement provisoire par l'arbitre:");
        animaux.stream()
                .sorted(Comparator.comparingInt(Animal::getPosition).reversed())
                .forEach(a -> System.out.println(a.getNom() + " : " + a.getPosition() + "/" + distanceTotal));
    }

    public void afficherClassementFinal() {
        System.out.println("🏆 Classement final :");
        animaux.stream()
                .sorted(Comparator.comparingInt(Animal::getPosition).reversed())
                .forEach(a -> System.out.println(a.getNom() + " : " + a.getPosition() + "/" + distanceTotal));
    }
}