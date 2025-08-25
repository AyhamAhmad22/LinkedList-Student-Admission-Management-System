package proj1;

public class MajorDLL {
    Mnode first, last;
    int count = 0;

    MajorDLL() {

    }

    public Mnode getFirst() {
        if (first == null) {
            return null;
        }
        return first;
    }

    public Object getLast() {
        if (last == null) {
            return null;
        }
        return last.getData();
    }

    public void addFirst(Major major) {
        Mnode newnode = new Mnode(major);
        if (count == 0) {
            first = last = newnode;
            first.setNext(first);
            first.setPrev(first);
        } else {
            newnode.setNext(first);
            newnode.setPrev(last);
            first.setPrev(newnode);
            last.setNext(newnode);
            first = newnode;
        }
        count++;
    }

    public void addLast(Major major) {
        Mnode newnode = new Mnode(major);
        if (count == 0) {
            first = last = newnode;
            first.setNext(first);
            first.setPrev(first);
        } else {
            newnode.setNext(first);
            newnode.setPrev(last);
            last.setNext(newnode);
            first.setPrev(newnode);
            last = newnode;
        }
        count++;
    }

    public void addsort(Major m) {
        Mnode newnode = new Mnode(m);
        Mnode curr = first;

        if (first == null) {
            addFirst(m);
            return;
        } else if (first.getNext() == first) {
            if (first.getData().getMajorName().compareToIgnoreCase(m.getMajorName()) > 0) {
                addFirst(m);
            } else {
                addLast(m);
            }
            return;
        }


        if (first.getData().getMajorName().compareToIgnoreCase(m.getMajorName()) > 0) {
            addFirst(m);
            return;
        }
        while (true) {
            if (curr.getData().getMajorName().compareToIgnoreCase(m.getMajorName()) >= 0) {
                newnode.setNext(curr);
                newnode.setPrev(curr.getPrev());
                curr.getPrev().setNext(newnode);
                curr.setPrev(newnode);
                count++;
                return;
            }

            curr = curr.getNext();


            if (curr == first) {
                addLast(m);
                return;
            }
        }
    }



    public boolean removeFirst() {
        if (count == 0) {
            return false;

        } else if (count == 1) {
            first = last = null;

        } else {
            Mnode temp = first;
            first = first.getNext();
            first.setPrev(last);
            last.setNext(first);
            temp.setNext(null);

        }
        count--;
        return true;
    }

    public boolean removeLast() {
        if (count == 0) {
            return false;
        } else if (count == 1) {
            return removeFirst();
        } else {
            Mnode temp = last;
            last = last.getPrev();
            last.setNext(first);
            temp.setNext(null);
            first.setPrev(last);
            count--;
            return true;
        }
    }

    public boolean remove(String major) {
        if (first == null) {
            return false;
        }


        if (first.getData().getMajorName().equalsIgnoreCase(major)) {
            return removeFirst();
        }


        if (last.getData().getMajorName().equalsIgnoreCase(major)) {
            return removeLast();
        }

        Mnode ptr = first.getNext();
        Mnode previous = first;


        while (ptr.getPrev() != last) {
            if (ptr.getData().getMajorName().equalsIgnoreCase(major)) {

                previous.setNext(ptr.getNext());

                if (ptr.getNext() != null) {
                    ptr.getNext().setPrev(previous);
                } else {
                    last = previous;
                }

                count--;
                return true;
            }
            previous = ptr;
            ptr = ptr.getNext();
        }

        return false;
    }

    public Major Search(String m) {
        if (first == null) {
           return  null;

        }
        Mnode curr = first;
        do {
            if (m.equalsIgnoreCase(curr.getData().getMajorName())) {
                return curr.getData();
            }
            curr = curr.getNext();
        } while (curr != first);
        return null;
    }

}



