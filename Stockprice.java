import java.util.*;

// Node for Linked List
class Node {
    double price;
    Node next;

    Node(double price) {
        this.price = price;
        next = null;
    }
}

// Linked List to store stock prices
class PriceList {

    Node head;

    void insert(double price) {

        Node newNode = new Node(price);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
    }

    ArrayList<Double> toArray() {

        ArrayList<Double> list = new ArrayList<>();

        Node temp = head;

        while (temp != null) {
            list.add(temp.price);
            temp = temp.next;
        }

        return list;
    }
}

// Merge Sort Algorithm
class Sorting {

    static void mergeSort(double arr[], int l, int r) {

        if (l < r) {

            int m = (l + r) / 2;

            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);

            merge(arr, l, m, r);
        }
    }

    static void merge(double arr[], int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        double L[] = new double[n1];
        double R[] = new double[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[l + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {

            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}

// Prediction using Moving Average
class Prediction {

    static double predict(ArrayList<Double> prices) {

        int window = 3;
        double sum = 0;

        int size = prices.size();

        for (int i = size - window; i < size; i++)
            sum += prices.get(i);

        return sum / window;
    }
}

// Stock Class
class Stock {

    String name;
    PriceList history = new PriceList();

    Stock(String name) {
        this.name = name;
    }

    void addPrice(double price) {
        history.insert(price);
    }
}

// Main Program
public class Stockprice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Stock Name: ");
        String stockName = sc.nextLine();

        Stock stock = new Stock(stockName);

        // Queue for simulated stock updates
        Queue<Double> priceQueue = new LinkedList<>();

        Random rand = new Random();

        double basePrice = 100 + rand.nextInt(50);

        // Generate 7 stock prices automatically
        for (int i = 0; i < 7; i++) {

            basePrice = basePrice + (rand.nextDouble() * 10 - 5);
            priceQueue.add(Math.round(basePrice * 100.0) / 100.0);
        }

        while (!priceQueue.isEmpty()) {
            stock.addPrice(priceQueue.poll());
        }

        ArrayList<Double> list = stock.history.toArray();

        double currentPrice = list.get(list.size() - 1);

        double predictedPrice = Prediction.predict(list);

        double arr[] = new double[list.size()];

        for (int i = 0; i < list.size(); i++)
            arr[i] = list.get(i);

        Sorting.mergeSort(arr, 0, arr.length - 1);

        System.out.println("\nStock Name: " + stock.name);
        System.out.println("Current Stock Price: " + currentPrice);
        System.out.println("Predicted Stock Price: " + predictedPrice);
    }
}