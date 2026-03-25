import java.util.*;

class Asset {
    String name;
    double returnRate;

    Asset(String name, double returnRate) {
        this.name = name;
        this.returnRate = returnRate;
    }
}

public class PortfolioReturnSorting {

    public static void main(String[] args) {

        List<Asset> assets = new ArrayList<>();

        assets.add(new Asset("AAPL", 12.0));
        assets.add(new Asset("TSLA", 8.0));
        assets.add(new Asset("GOOG", 15.0));

        // Merge Sort (Ascending)
        assets.sort(Comparator.comparingDouble(a -> a.returnRate));

        System.out.println("Sorted by Return (Ascending):");
        for (Asset a : assets) {
            System.out.println(a.name + " -> " + a.returnRate + "%");
        }

        // Quick Sort style (Descending)
        assets.sort((a, b) -> Double.compare(b.returnRate, a.returnRate));

        System.out.println("\nSorted by Return (Descending):");
        for (Asset a : assets) {
            System.out.println(a.name + " -> " + a.returnRate + "%");
        }
    }
}