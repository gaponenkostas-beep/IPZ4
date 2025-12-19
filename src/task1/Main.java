package task1;

public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        System.out.println("=== Створення списку ===");
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        System.out.println("Додано 5 елементів: 10, 20, 30, 40, 50");
        System.out.println("Розмір списку: " + list.size());

        System.out.println("\n=== Прямий обхід (від початку до кінця) ===");
        ForwardIterator<Integer> forwardIt = list.forwardIterator();
        while (forwardIt.hasNext()) {
            System.out.println("Елемент: " + forwardIt.next());
        }

        System.out.println("\n=== Зворотний обхід (від кінця до початку) ===");
        BackwardIterator<Integer> backwardIt = list.backwardIterator();
        while (backwardIt.hasPrevious()) {
            System.out.println("Елемент: " + backwardIt.previous());
        }

        System.out.println("\n=== Додаткова демонстрація зі String ===");
        LinkedList<String> namesList = new LinkedList<>();
        namesList.add("Анна");
        namesList.add("Богдан");
        namesList.add("Вікторія");
        namesList.add("Григорій");

        System.out.println("\nПрямий обхід:");
        ForwardIterator<String> namesForward = namesList.forwardIterator();
        while (namesForward.hasNext()) {
            System.out.println(namesForward.next());
        }

        System.out.println("\nЗворотний обхід:");
        BackwardIterator<String> namesBackward = namesList.backwardIterator();
        while (namesBackward.hasPrevious()) {
            System.out.println(namesBackward.previous());
        }
    }
}