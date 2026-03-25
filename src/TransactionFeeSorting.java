import java.util.*;

class Transaction {
    String id;
    double fee;

    Transaction(String id, double fee) {
        this.id = id;
        this.fee = fee;
    }
}

public class TransactionFeeSorting {
    public static void main(String[] args) {

        List<Transaction> list = new ArrayList<>();

        list.add(new Transaction("id1", 10.5));
        list.add(new Transaction("id2", 25.0));
        list.add(new Transaction("id3", 5.0));

        // Bubble Sort
        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }

        System.out.println("Sorted by Fee:");
        for (Transaction t : list) {
            System.out.println(t.id + " -> " + t.fee);
        }
    }
}