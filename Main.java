
import java.util.ArrayList;
import java.util.Scanner;

class Member {
    int id;
    String name;

    Member(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class BookIssue {
    int memberId;
    String bookName;
    int issueDay;
    int dueDay;

    BookIssue(int memberId, String bookName,
              int issueDay, int dueDay) {
        this.memberId = memberId;
        this.bookName = bookName;
        this.issueDay = issueDay;
        this.dueDay = dueDay;
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Member> members = new ArrayList<>();
    static ArrayList<BookIssue> issues = new ArrayList<>();

    static int nextMemberId = 101;

    static void addMember() {
        System.out.print("Enter member name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        members.add(new Member(nextMemberId, name));

        System.out.println(
            "Member registered! ID: " + nextMemberId
        );

        nextMemberId++;
    }

    static void issueBook() {
        System.out.print("Enter member ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Member member = null;

        for (Member m : members) {
            if (m.id == id) {
                member = m;
                break;
            }
        }

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        System.out.print("Enter book name: ");
        String book = sc.nextLine().trim();

        if (book.isEmpty()) {
            System.out.println("Book name cannot be empty!");
            return;
        }

        System.out.print("Enter issue day number: ");
        int issueDay = Integer.parseInt(sc.nextLine());

        if (issueDay < 1) {
            System.out.println("Invalid issue day!");
            return;
        }

        int dueDay = issueDay + 14;

        issues.add(
            new BookIssue(id, book, issueDay, dueDay)
        );

        System.out.println("Book issued successfully!");
        System.out.println("Due day: " + dueDay);
    }

    static void returnBook() {
        System.out.print("Enter member ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter book name: ");
        String book = sc.nextLine();

        BookIssue found = null;

        for (BookIssue issue : issues) {
            if (issue.memberId == id &&
                issue.bookName.equalsIgnoreCase(book)) {
                found = issue;
                break;
            }
        }

        if (found == null) {
            System.out.println("Issued book not found!");
            return;
        }

        System.out.print("Enter return day number: ");
        int returnDay = Integer.parseInt(sc.nextLine());

        if (returnDay < found.issueDay) {
            System.out.println("Invalid return day!");
            return;
        }

        int lateDays = Math.max(0, returnDay - found.dueDay);
        int fine = lateDays * 5;

        System.out.println("\n===== RETURN RECEIPT =====");
        System.out.println("Book: " + found.bookName);
        System.out.println("Late Days: " + lateDays);
        System.out.println("Fine: Rs. " + fine);

        issues.remove(found);
    }

    static void viewMembers() {
        System.out.println("\n===== MEMBERS =====");

        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (Member m : members) {
            System.out.println(
                "ID: " + m.id + " | Name: " + m.name
            );
        }
    }

    static void viewIssuedBooks() {
        System.out.println("\n===== ISSUED BOOKS =====");

        if (issues.isEmpty()) {
            System.out.println("No books currently issued.");
            return;
        }

        for (BookIssue issue : issues) {
            System.out.println(
                "Member ID: " + issue.memberId +
                " | Book: " + issue.bookName +
                " | Due Day: " + issue.dueDay
            );
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Register Member");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Members");
            System.out.println("5. View Issued Books");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addMember();
                        break;

                    case 2:
                        issueBook();
                        break;

                    case 3:
                        returnBook();
                        break;

                    case 4:
                        viewMembers();
                        break;

                    case 5:
                        viewIssuedBooks();
                        break;

                    case 6:
                        System.out.println("Exiting system...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numbers!");
            }
        }
    }
}
