package proj1;

public class StudentSLL {
    Snode first, last;
    int count = 0;

    public StudentSLL() {}

    public Snode getFirst() {
        if (first == null) {
            return null;
        }
        return first;
    }

    public Student getLast() {
        if (last == null) {
            return null;

        }
        return last.getData();
    }

    public void addFirst(Student student) {
        Snode newNode = new Snode(student);

        if (first == null) {
            first = last = newNode;
            newNode.setNext(first);
        } else {
            newNode.setNext(first);
            last.setNext(newNode);
            first = newNode;
        }
        count++;
    }

    public void addLast(Student student) {
        Snode newNode = new Snode(student);

        if (last == null) {
            first = last = newNode;
            newNode.setNext(first);
        } else {
            last.setNext(newNode);
            newNode.setNext(first);
            last = newNode;
        }
        count++;
    }

    public void addSort(Student student) {
        Snode newNode = new Snode(student);


        if (Search(student.getStudentID()) != null) {
            System.out.println("Student with ID " + student.getStudentID() + " already exists. Insertion skipped.");
            return;
        }

        if (first == null || newNode.getData().getAdmissionMark() > first.getData().getAdmissionMark()) {
            addFirst(student);
            return;
        }

        Snode curr = first;
        Snode prev = null;


        while (curr != last && newNode.getData().getAdmissionMark() <= curr.getData().getAdmissionMark()) {
            prev = curr;
            curr = curr.getNext();
        }

        if (newNode.getData().getAdmissionMark() <= last.getData().getAdmissionMark()) {
            addLast(student);
            return;
        }


        newNode.setNext(curr);
        prev.setNext(newNode);
        count++;
    }

    public boolean removeFirst() {
        if (first == null) return false;

        if (first == last) {
            first = last = null;
        } else {
            first = first.getNext();
            last.setNext(first);
        }
        count--;
        return true;
    }

    public boolean removeLast() {
        if (last == null) return false;

        if (first == last) {
            return removeFirst();
        } else {
            Snode curr = first;
            while (curr.getNext() != last) {
                curr = curr.getNext();
            }
            curr.setNext(first);
            last = curr;
        }
        count--;
        return true;
    }

    public boolean remove(String studentId) {
        if (first == null) return false;

        if (first.getData().getStudentID().equalsIgnoreCase(studentId)) {
            return removeFirst();
        }

        Snode prev = first;
        Snode curr = first.getNext();

        while (curr != first) {
            if (curr.getData().getStudentID().equalsIgnoreCase(studentId)) {
                prev.setNext(curr.getNext());
                if (curr == last) {
                    last = prev;
                }
                count--;
                return true;
            }
            prev = curr;
            curr = curr.getNext();
        }
        return false;
    }
    public Snode Search(String studentId) {
        if (first == null) return null;

        Snode curr = first;
        for (int i = 0; i < this.count; i++) {
            if (curr.getData().getStudentID().trim().equalsIgnoreCase(studentId.trim())) {
                return curr;
            }
            curr = curr.getNext();
        }

        return null;
    }

    public void printList() {
        if (first == null) {

            return;
        }

        Snode curr = first;
        while (curr != last) {
            System.out.println(curr.getData().getStudentName() + " - Admission Mark: " + curr.getData().getAdmissionMark());
            curr = curr.getNext();
        }

        System.out.println(last.getData().getStudentName() + " - Admission Mark: " + last.getData().getAdmissionMark());
    }
}
