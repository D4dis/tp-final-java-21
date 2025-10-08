package org.example;

public class Main {
    public static void main(String[] args) {
        int distance = 30;
        Race race = new Race(distance);

        race.ajouterAnimal(new Tortue(race));
        race.ajouterAnimal(new Lapin(race));
        race.ajouterAnimal(new Cheval(race));


        System.out.println("\n🚦 Début de la course :");

        for (Animal a : race.getAnimaux()) {
            a.start();
        }

        Display display = new Display(race);
        display.start();

        Arbitre arbitre = new Arbitre(race);
        arbitre.start();

        for (Animal a : race.getAnimaux()) {
            try {
                a.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        try {
            arbitre.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        try {
            display.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
