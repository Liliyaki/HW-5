//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int salary = 15000;
        if (salary >= 20000) {
            System.out.println("Наконец-то я стал богатым");
            if (salary < 50000) {
                System.out.println("Но всё равно мне не хватает на новое авто");
            } else {
                System.out.println("Я могу позволить себе новый Mercedes");
            }
        } else {
            if (salary >= 10000) {
                System.out.println("С этим уровнем доходов я останусь без машины");
            } else {
                System.out.println("Пора затянуть пояса");
            }
        }
    }
}