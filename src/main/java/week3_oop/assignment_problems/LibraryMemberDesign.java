package week3_oop.assigment_problems;

class FixedLibraryMember {
    String name;
    String memberId;
    int booksIssued;
    static String libraryName = "Central Library";
    static int memberCount = 0;

    FixedLibraryMember(String name, int booksIssued) {
        memberCount++;
        this.name = name;
        this.booksIssued = booksIssued;
        this.memberId = "LM-" + (1000 + memberCount);
    }

    void printMemberCard() {
        System.out.println(name + " " + memberId);
    }

    static void printTotalMembers() {
        System.out.println("Total members: " + memberCount);
    }
}

public class LibraryMemberDesign {
    public static void main(String[] args) {
        FixedLibraryMember m1 = new FixedLibraryMember("Aditi", 2);
        FixedLibraryMember m2 = new FixedLibraryMember("Rohan", 1);

        m1.printMemberCard();
        m2.printMemberCard();
        FixedLibraryMember.printTotalMembers();
    }
}