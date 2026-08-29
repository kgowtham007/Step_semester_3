package week3_oop.assigment_problems;

class BookIssue {
    String title;
    String borrowerName;
    int daysOverdue;

    BookIssue(String title, String borrowerName, int daysOverdue) {
        this.title = title;
        this.borrowerName = borrowerName;
        this.daysOverdue = daysOverdue;
    }

    double fineAmount() {
        return daysOverdue > 0 ? daysOverdue * 5.0 : 0.0;
    }

    boolean isSeverelyOverdue() {
        return daysOverdue > 14;
    }

    // Justification: Utility aggregation over entire list, belongs to class level.
    static double totalFineCollected(BookIssue[] issues) {
        double total = 0;
        for (BookIssue b : issues) total += b.fineAmount();
        return total;
    }
}

public class LibraryFineSystem {
    public static void main(String[] args) {
        BookIssue[] issues = {
            new BookIssue("Clean Code", "A", 18),
            new BookIssue("Effective Java", "B", 5),
            new BookIssue("Refactoring", "C", 0),
            new BookIssue("DSA Handbook", "D", 21),
            new BookIssue("Design Patterns", "E", 9)
        };

        for (BookIssue b : issues) {
            String status = b.isSeverelyOverdue() ? "Severely overdue" : "OK";
            System.out.println(b.title + " " + b.daysOverdue + " days - " + status);
        }
        System.out.println("Total fine collected: Rs " + BookIssue.totalFineCollected(issues));
    }
}