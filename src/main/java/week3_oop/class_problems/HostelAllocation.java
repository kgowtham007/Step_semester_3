package week3_oop.class_problems;

class HostelRoom {
    String roomNo;
    int beds;
    int occupied;

    HostelRoom(String roomNo, int beds, int occupied) {
        this.roomNo = roomNo;
        this.beds = beds;
        this.occupied = occupied;
    }

    void allot(String name) {
        if (occupied < beds) {
            occupied++;
            System.out.println(name + " allotted to room " + roomNo);
        }
    }

    // Justification: Passing array passes references to objects; original objects mutate directly.
    static HostelRoom findAvailableRoom(HostelRoom[] rooms) {
        for (HostelRoom r : rooms) {
            if (r.occupied < r.beds) return r;
        }
        return null;
    }

    static void safeAllot(HostelRoom[] rooms, String studentName) {
        HostelRoom freeRoom = findAvailableRoom(rooms);
        if (freeRoom != null) {
            freeRoom.allot(studentName);
        } else {
            System.out.println("No rooms available for " + studentName);
        }
    }
}

public class HostelAllocation {
    public static void main(String[] args) {
        HostelRoom[] set1 = { new HostelRoom("C-214", 3, 2), new HostelRoom("C-507", 2, 2) };
        HostelRoom.safeAllot(set1, "Divya");

        HostelRoom[] set2 = { new HostelRoom("C-214", 3, 3), new HostelRoom("C-507", 2, 2) };
        HostelRoom.safeAllot(set2, "Divya");
    }
}