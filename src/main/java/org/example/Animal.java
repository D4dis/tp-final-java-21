package org.example;

public sealed class Animal extends Thread permits Tortue, Lapin, Cheval {
    protected String nom;
    protected String emoji;
    protected int position = 0;
    protected Race race;

    public Animal(String nom, String emoji, Race race) {
        this.nom = nom;
        this.emoji = emoji;
        this.race = race;
    }

    @Override
    public void run() {
        while (!race.isCourseFinie() && position < race.getDistanceTotal()) {
            avancer();
            try {
                Thread.sleep((int) (Math.random() * 400));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        if (position >= race.getDistanceTotal()) {
            race.declarerVainqueur(this);
        }
    }

    protected void avancer() {
        if (race.isCourseFinie()) return;
        int pas = (int) (Math.random() * 3) + 1;
        position += pas;
        if (position > race.getDistanceTotal()) position = race.getDistanceTotal();
    }

    public void afficherLigne() {
        StringBuilder ligne = new StringBuilder();
        for (int i = 0; i < race.getDistanceTotal(); i++) {
            ligne.append(i == position ? emoji : "-");
        }
        System.out.println(nom + " : " + ligne);
    }

    public int getPosition() {
        return position;
    }

    public String getNom() {
        return nom;
    }

    public String getEmoji() {
        return emoji;
    }
}