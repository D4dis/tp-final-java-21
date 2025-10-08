package org.example;

public class Display extends Thread {
    private final Race race;

    public Display(Race race) {
        this.race = race;
    }

    @Override
    public void run() {
        while (!race.isCourseFinie()) {
            synchronized (race) {
                race.afficherProgression();
                System.out.println();
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        synchronized (race) {
            race.afficherClassementFinal();
        }
    }
}
