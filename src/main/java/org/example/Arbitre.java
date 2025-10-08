package org.example;

public class Arbitre extends Thread {
    private final Race race;

    public Arbitre(Race race) {
        this.race = race;
    }

    @Override
    public void run() {
        while (!race.isCourseFinie()) {
            synchronized (race) {
                race.afficherClassementProvisoire();
                System.out.println();
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
