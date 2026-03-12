import java.util.*;

/*=============================================================================
 TOPIC 1: LINKED LIST  - Registration Management
 Logic: Manual Node-based Singly Linked List (Creation, Insertion, Traversal)
 Application: Stores student details including Name, ID (2520030054), and Email.
=============================================================================*/
class Student {
    String name, roll, email, event;
    Student(String name, String roll, String email, String event) {
        this.name = name; this.roll = roll; this.email = email; this.event = event;
    }
}

class Node {
    Student data;
    Node next;
    Node(Student data) { this.data = data; this.next = null; }
}

class RegistrationList {
    Node head;
    int count = 0;

    void add(Student s) {
        Node newNode = new Node(s);
        if (head == null) head = newNode;
        else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
        count++;
    }

    void display() {
        if (head == null) {
            System.out.println("\n[!] No registrations found in the database.");
            return;
        }
        System.out.println("\n--- ALL REGISTERED STUDENTS ---");
        Node temp = head;
        while (temp != null) {
            System.out.println("ID: " + temp.data.roll + " | Name: " + temp.data.name + 
                               " | Email: " + temp.data.email + " | Event: " + temp.data.event);
            temp = temp.next;
        }
    }
}

/*=============================================================================
 TOPIC 2: STACK  - Feedback System
 Logic: Array-based Stack (LIFO - Last In First Out)
 Application: Stores feedback history; includes Push and View operations.
=============================================================================*/
class FeedbackStack {
    String[] stack = new String[10];
    int top = -1;

    void push(String fb) {
        if (top >= 9) System.out.println("[!] Feedback storage full.");
        else stack[++top] = fb;
    }

    void view() {
        if (top == -1) {
            System.out.println("[!] No feedback history found.");
            return;
        }
        System.out.println("\n--- FEEDBACK HISTORY (Latest First) ---");
        for (int i = top; i >= 0; i--) System.out.println("- " + stack[i]);
    }
}

/*=============================================================================
 TOPIC 3: CIRCULAR QUEUE - Live Announcements
 Logic: Circular Queue with Front and Rear pointers.
 Application: Displays real-time alerts for "AI Seminar" and "Symphony Night".
=============================================================================*/
class AnnouncementQueue {
    String[] queue = new String[5];
    int front = 0, rear = 0, size = 0;

    void enqueue(String msg) {
        if (size == 5) { front = (front + 1) % 5; size--; }
        queue[rear] = msg;
        rear = (rear + 1) % 5;
        size++;
    }

    void show() {
        System.out.println("\n--- LIVE ANNOUNCEMENTS ---");
        int temp = front;
        for (int i = 0; i < size; i++) {
            System.out.println(">> " + queue[temp]);
            temp = (temp + 1) % 5;
        }
    }
}

/*=============================================================================
 TOPIC 4: SORTING & SEARCHING  - Core Algorithms
 Logic: Merge Sort (Advanced Sorting) and Binary Search.
=============================================================================*/
class Event {
    int id; String name, cat, date, time, guest; int fee;
    Event(int id, String name, String cat, String date, String time, String guest, int fee) {
        this.id = id; this.name = name; this.cat = cat;
        this.date = date; this.time = time; this.guest = guest; this.fee = fee;
    }
}

public class UniversityEventHub {
    static Scanner sc = new Scanner(System.in);
    static List<Event> events = new ArrayList<>();
    static RegistrationList regList = new RegistrationList();
    static FeedbackStack fbStack = new FeedbackStack();
    static AnnouncementQueue notices = new AnnouncementQueue();

    // Advanced Sorting: Merge Sort Implementation (O(N log N))
    static void mergeSort(List<Event> list, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(list, l, m);
            mergeSort(list, m + 1, r);
            merge(list, l, m, r);
        }
    }

    static void merge(List<Event> list, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        Event L[] = new Event[n1], R[] = new Event[n2];
        for (int i = 0; i < n1; ++i) L[i] = list.get(l + i);
        for (int j = 0; j < n2; ++j) R[j] = list.get(m + 1 + j);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].fee <= R[j].fee) list.set(k++, L[i++]);
            else list.set(k++, R[j++]);
        }
        while (i < n1) list.set(k++, L[i++]);
        while (j < n2) list.set(k++, R[j++]);
    }

    static void setupData() {
        // Academic Events
        events.add(new Event(101, "AI Frontiers Seminar", "Academic", "2026-04-10", "10:00 AM", "Dr. Satya Nadella", 500));
        events.add(new Event(102, "Cyber Security Workshop", "Academic", "2026-04-12", "11:30 AM", "Mr. Eugene Kaspersky", 300));
        events.add(new Event(103, "Space Tech Expo", "Academic", "2026-04-15", "09:00 AM", "Dr. S. Somanath", 200));

        // Cultural Events
        events.add(new Event(201, "Symphony Night", "Cultural", "2026-05-01", "06:00 PM", "A.R. Rahman", 1000));
        events.add(new Event(202, "Heritage Dance Fest", "Cultural", "2026-05-03", "05:00 PM", "Pt. Birju Maharaj Jr.", 400));
        events.add(new Event(203, "Canvas & Colors Art", "Cultural", "2026-05-05", "02:00 PM", "Ms. Anjolie Ela Menon", 150));

        Collections.sort(events, (a, b) -> a.id - b.id);

        notices.enqueue("LIVE: AI Frontiers Seminar registration is 90% full!");
        notices.enqueue("ALERT: Symphony Night venue moved to Main Auditorium.");
    }

    public static void main(String[] args) {
        setupData();
        int choice = 0;
        do {
            System.out.println("\n========== UNIVERSITY EVENT HUB ==========");
            System.out.println("1. Dashboard");
            System.out.println("2. Academic Events ");
            System.out.println("3. Cultural Events ");
            System.out.println("4. Register Event ");
            System.out.println("5. Show All Registrations (Linked List)");
            System.out.println("6. Live Announcements (Circular Queue)");
            System.out.println("7. Feedback System (Stack)");
            System.out.println("8. Sort Events by Fees (Merge Sort)");
            System.out.println("9. Leaderboard (Rank-Based Badges)");
            System.out.println("10. Exit");
            System.out.print(" Enter Choice: ");
            try {
                choice = sc.nextInt(); sc.nextLine();
                switch(choice) {
                    case 1:
                        System.out.println("\n--- SYSTEM DASHBOARD ---");
                        System.out.println("Events Total   : " + events.size());
                        System.out.println("Registrations  : " + regList.count);
                        System.out.println("Portal Status  : ONLINE");
                        break;
                    case 2:
                    case 3:
                        String target = (choice == 2) ? "Academic" : "Cultural";
                        System.out.println("\n--- " + target.toUpperCase() + " EVENTS ---");
                        for (Event e : events) {
                            if (e.cat.equals(target)) {
                                System.out.println("ID: " + e.id + " | Title: " + e.name);
                                System.out.println("Guest: " + e.guest + " | Date: " + e.date);
                                System.out.println("Fee: ₹" + e.fee + "\n--------------------");
                            }
                        }
                        break;
                    case 4:
                        System.out.print("Enter 10-Digit ID: ");
                        String id = sc.nextLine();
                        if (id.length() == 10 && id.equals("2520030054")) {
                            System.out.print("Name: "); String n = sc.nextLine();
                            System.out.print("Email: "); String em = sc.nextLine();
                            System.out.print("Event ID: "); int eid = sc.nextInt();
                            regList.add(new Student(n, id, em, "Event " + eid));
                            System.out.println("[SUCCESS] Registration Verified.");
                        } else {
                            System.out.println("[ERROR] ID must be exactly 2520030054.");
                        }
                        break;
                    case 5: regList.display(); break;
                    case 6: notices.show(); break;
                    case 7:
                        System.out.print("Enter Feedback: "); fbStack.push(sc.nextLine());
                        fbStack.view();
                        break;
                    case 8: // Listed by Fees
                        mergeSort(events, 0, events.size() - 1);
                        System.out.println("\n--- EVENTS LISTED BY FEE (LOW TO HIGH) ---");
                        for(Event e : events) {
                            System.out.println("₹" + e.fee + " - " + e.name + " (" + e.cat + ")");
                        }
                        break;
                    case 9: // Badges with Rank
                        System.out.println("\n--- TOP 5 LEADERBOARD ---");
                        String[] winners = {"Rahul", "Anjali", "Kiran", "Manisha", "Arjun"};
                        String[] badges = {"🏆 Platinum Elite", "🥇 Gold Medalist", "🥈 Silver Knight", "🥉 Bronze Warrior", "🎖 Honorable Mention"};
                        for(int i=0; i<5; i++) {
                            System.out.println("Rank #" + (i+1) + " : " + winners[i] + " [" + badges[i] + "]");
                        }
                        break;
                }
            } catch (Exception e) { System.out.println("Input Error."); sc.nextLine(); }
        } while (choice != 10);
    }
}