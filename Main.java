import com.sun.jdi.IntegerValue;

import java.util.*;
class Task{
    int timeOutDD;
    String taskName;

    public Task(){
        Scanner in = new Scanner(System.in);
        System.out.println("Ввидите дни до ДД: ");
        int dayDD = in.nextInt();
        System.out.println("Ввидите часы до ДД: ");
        int hourDD = in.nextInt();
        System.out.println("Ввидите минуты до ДД: ");
        int minDD = in.nextInt();
        System.out.println("Назовите задачу: ");
        String taskName = in.next();

        if(Main.logic){
            in.close();
        }

        this.timeOutDD = minDD + hourDD * 60 + dayDD * 1440;
        this.taskName = taskName;
    }
}
class Main{
    static boolean logic = false; // 2

    public static void main(String[] args){
        //1
        List<String> products = new ArrayList<>();
        products.add("молоко");
        products.add("хлеб");
        products.add("сухарики");
        productsAdd(products, "шоколадка");
        productsRemove(products, "шоколадка");
        System.out.println(productsSearch(products, "сухарики"));

        // 2
        List<Task> taskList = new ArrayList<>();

        taskList.add(new Task());
        taskList.add(new Task());
        lastListAdd(taskList);

        taskList.sort(Comparator.comparingInt(Task -> Task.timeOutDD));

        for(Task t : taskList){
            System.out.println(t.timeOutDD / 1440 + " Дней, " + (t.timeOutDD % 1440) / 60 +  " Часов, " + (t.timeOutDD % 1440) % 60 + " Минут -- " + t.taskName +".");
        }


        // 3
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(1);
        numbers.add(2);
        numbers.add(22);
        numbers.add(993);
        numbers.add(993);
        numbers.add(43);
        System.out.println(getArray(numbers));
    }
    // 3
    public static List<Integer> getArray(List<Integer> numbers){
        Set<Integer> newNumbers = new HashSet<>(numbers);
        List<Integer> num = new ArrayList<>(newNumbers);
        num.sort(Integer::compareTo);
        return (num);
    }

    public static void productsAdd(List<String> products, String productName){
        products.add(productName);
        System.out.println("Продукт \"" + productName + "\", добавлен.");
    }
    public static void productsRemove(List<String> products, String productName){
        products.remove(productName);
        System.out.println("Продукт \"" + productName + "\", удалён.");
    }
    public static boolean productsSearch(List<String> products, String productName){
        return (products.contains(productName));
    }
    // 2

    public static void lastListAdd(List<Task> taskList){
        logic = true;
        taskList.add(new Task());

    }
}