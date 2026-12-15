import character.Neznayka;
import character.Znayka;
import objects.Rocket;
import objects.RocketOperationException;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        Rocket rocket = new Rocket();
        Neznayka neznayka = new Neznayka();
        Znayka znayka = new Znayka();

        rocket.setNoiseLevel(random.nextInt(50));
        neznayka.setListenNoiseLevel(random.nextInt(50));

        System.out.println("Персонажи занимают места в ракете.");
        try {
            rocket.addPassenger(neznayka, "пищевой отсек");
            rocket.addPassenger(znayka, "кабина пилота");


            System.out.println("\nРакета отправляется в полёт.");
            rocket.startFlight();
        } catch (RocketOperationException e) {
            System.err.println(e.getMessage());
            return;
        } catch (IllegalArgumentException e) {
            System.err.println("Некорректные данные для операции с ракетой: " + e.getMessage());
            return;
        }

        System.out.println("\nСреди ночи Незнайка просыпается.");
        neznayka.wakeUp();
        neznayka.think("Почему я в ракете, а не дома в постели?");

        neznayka.listenToEngine(rocket.getNoiseLevel());
        if (neznayka.hasHeardEngineNoise()) {
            neznayka.say("Слышу шум двигателя. Значит, ракета летит");
            neznayka.realizeFlight();
            neznayka.describe("Лицо Незнайки расплылось в счастливой улыбке");
            neznayka.think("Значит, пока я спал, Знайка и остальные коротышки погрузились на корабль и отправились на Луну. \nВсе получилось точно, как я рассчитал!");

            neznayka.say("Я хотел бы найти Знайку и во всем признаться");
            neznayka.decideToWait();
            neznayka.say("Пока подожду, пока ракета отлетит подальше от Земли.");
        } else {
            neznayka.say("Я не слышу шума двигателя и пока не понимаю, что происходит.");
        }

        System.out.println("\nТекущее настроение Незнайки: " + neznayka.getMood());
        System.out.println("Состояние ракеты: " + rocket);
    }
}
