package ch5queTest;

public class obj {
    static void main() {
            linkedque<assesmentQUE> or= new linkedque <>();
            or.enqueue(new assesmentQUE(1,"zada" , "Pasta" , 3));
            or.enqueue(new assesmentQUE (8,"fadumo" , "pizza" , 6));
            or.enqueue(new assesmentQUE(9,"maryan" , "bariis" , 3));

            System.out.println("All orders: " + or.size());
            //display orders
            System.out.println("display orders: ");
            or.display();

            System.out.println("--------------");
            System.out.println("first order: ");
            System.out.println(or.first());
            System.out.println("--------------");

            System.out.println("processed order: ");
            System.out.println(or.dequeue());
            System.out.println("--------------");

            System.out.println("remaining orders:");
            System.out.println(or.size());


            System.out.println("next process: ");
            System.out.println(or.first());


            System.out.println("last order:");
            System.out.println(or.last());


            System.out.println("clear orders:");
            or.clear();


            System.out.println("remaining orders:");
            System.out.println(or.size());

        }
    }




