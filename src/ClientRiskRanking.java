class Client {
    String name;
    int risk;

    Client(String name, int risk) {
        this.name = name;
        this.risk = risk;
    }
}

public class ClientRiskRanking {

    public static void main(String[] args) {

        Client[] clients = {
                new Client("ClientA", 20),
                new Client("ClientB", 50),
                new Client("ClientC", 80)
        };

        // Bubble Sort (Ascending)
        for (int i = 0; i < clients.length; i++) {
            for (int j = 0; j < clients.length - i - 1; j++) {
                if (clients[j].risk > clients[j + 1].risk) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Clients (Ascending Risk):");
        for (Client c : clients) {
            System.out.println(c.name + " -> " + c.risk);
        }
    }
}
