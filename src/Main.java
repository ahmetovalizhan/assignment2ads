import java.util.*;

// simple account class
class BankAccount {
  String username;
  double balance;

  BankAccount(String u, double b) {
    username = u;
    balance = b;
  }

  public String toString() {
    return username + " - Balance: " + balance;
  }
}

public class Main {

  static Scanner sc = new Scanner(System.in);

  // lists
  static LinkedList<BankAccount> accounts = new LinkedList<>(); // accounts
  static Stack<String> history = new Stack<>(); // actions
  static Queue<String> bills = new LinkedList<>(); // bills
  static Queue<BankAccount> requests = new LinkedList<>(); // requests

  // find user
  static BankAccount find(String name) {
    for (BankAccount a : accounts) {
      if (a.username.equals(name)) return a;
    }
    return null;
  }

  public static void main(String[] args) {

    // array example
    BankAccount[] arr = {
            new BankAccount("Ali", 150000),
            new BankAccount("Sara", 220000),
            new BankAccount("John", 100000)
    };

    System.out.println("ARRAY:");
    for (BankAccount a : arr) {
      System.out.println(a);
    }

    // main menu (part 3)
    while (true) {

      System.out.println("\n1-Task1 2-Task2 3-Task3 4-Task4 5-Task5 0-Exit");
      int choice = sc.nextInt();

      // task 1 - accounts
      if (choice == 1) {
        System.out.println("1-add 2-show 3-search");
        int t = sc.nextInt();

        if (t == 1) {
          System.out.print("name: ");
          accounts.add(new BankAccount(sc.next(), 0));
        }

        if (t == 2) {
          for (BankAccount a : accounts)
            System.out.println(a);
        }

        if (t == 3) {
          System.out.print("name: ");
          BankAccount a = find(sc.next());
          if (a != null) System.out.println(a);
          else System.out.println("not found");
        }
      }

      // task 2 - deposit / withdraw
      if (choice == 2) {
        System.out.println("1-deposit 2-withdraw");
        int t = sc.nextInt();

        System.out.print("name: ");
        BankAccount a = find(sc.next());

        if (a == null) {
          System.out.println("no user");
          continue;
        }

        System.out.print("amount: ");
        double amt = sc.nextDouble();

        if (t == 1) {
          a.balance += amt;
          history.push("deposit " + amt);
        }

        if (t == 2) {
          if (a.balance >= amt) {
            a.balance -= amt;
            history.push("withdraw " + amt);
          } else {
            System.out.println("no money");
          }
        }
      }

      // task 3 - history
      if (choice == 3) {
        System.out.println("1-last 2-undo");

        if (history.isEmpty()) {
          System.out.println("empty");
          continue;
        }

        int t = sc.nextInt();

        if (t == 1) {
          System.out.println(history.peek());
        }

        if (t == 2) {
          System.out.println(history.pop());
        }
      }

      // task 4 - bills
      if (choice == 4) {
        System.out.println("1-add 2-process 3-show");
        int t = sc.nextInt();

        if (t == 1) {
          System.out.print("bill: ");
          bills.add(sc.next());
        }

        if (t == 2) {
          System.out.println(bills.poll());
        }

        if (t == 3) {
          System.out.println(bills);
        }
      }

      // task 5 - requests
      if (choice == 5) {
        System.out.println("1-request 2-process 3-show");
        int t = sc.nextInt();

        if (t == 1) {
          System.out.print("name: ");
          requests.add(new BankAccount(sc.next(), 0));
        }

        if (t == 2) {
          BankAccount r = requests.poll();
          if (r != null) {
            accounts.add(r);
            System.out.println("created: " + r.username);
          }
        }

        if (t == 3) {
          System.out.println("pending: " + requests.size());
        }
      }

      if (choice == 0) break;
    }
  }
}