package dhruv;

class Accounts {
    private int id;
    private int num;
    private String name;
    private double balance;

    public Accounts(int id, int num, String name, double balance) {
        this.id = id;
        this.num = num;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String toString() {
        return "Accounts[id=" + id + ", num=" + num + ", name=" + name + ", balance=" + balance + "]";
    }
}

public class Accounts {
    public static void main(String[] args) {
        Accounts W = new Accounts(1, 70, "SRK", 99009);
        Accounts X = new Accounts(26, 78, "SELMON", 99909);
        Accounts Y = new Accounts(54, 83, "AKKI", 67709);
        Accounts Z = new Accounts(70, 90, "KAREENA", 59009);

        Accounts[] arr = {W, X, Y, Z};
        Accounts max = arr[0];

        for (Accounts acc : arr) {
            if (acc.getBalance() > max.getBalance()) {
                max = acc;
            }
        }
        System.out.println("User with Maximum balance: " + max.getName());
    }
}
