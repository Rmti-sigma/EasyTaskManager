import java.util.LinkedList;
import java.util.Scanner;

public class EasyManagerList {
        public static void menu() {
            System.out.println("=== МЕНЕДЖЕР ЗАДАЧ ===");
            System.out.println("1. Добавить задачу");
            System.out.println("2. Удалить задачу");
            System.out.println("3. Все задачи");
            System.out.println("4. Выполнить задачу");
            System.out.println("5. Показать выполненые задачи");
            System.out.println("6. Выход");
        }

        public static void main(String[] args)  {

            LinkedList<String> ListZadach = new LinkedList<>();
            LinkedList<String> CompletedTask = new LinkedList<>();
            Scanner scanner = new Scanner(System.in);

            while(true) {
                menu();
                int choice = scanner.nextInt();

                if (choice == 1) {
                    scanner.nextLine();
                    System.out.println("Введите задачу: ");
                    String task = scanner.nextLine();
                    ListZadach.add(task);
                    System.out.println("Задача добавлена! Ваша задача: " + task);
                } else if(choice == 2) {
                    scanner.nextLine();
                    System.out.println("Какую задачу вы хотите удалить? (1 = 0), ваши задачи: " + ListZadach + "Введите номер задачи:");
                    int DelTask = scanner.nextInt();
                    ListZadach.remove(DelTask);
                } else if(choice == 3) {
                    System.out.println("Все задачи: " + ListZadach);
                } else if(choice == 4) {
                    scanner.nextLine();
                    System.out.println("Какую задачу вы хотите выполнить? (1 = 0), ваши задачи" + ListZadach + "Введите номер задачи: ");
                    int TaskCompl = scanner.nextInt();
                    CompletedTask.add(ListZadach.get(TaskCompl));
                    ListZadach.remove(TaskCompl);
                } else if(choice == 5) {
                    System.out.println("Выполненые задачи: " + CompletedTask);
                } else if (choice == 6) {
                    break;
                }
            }
        } }

