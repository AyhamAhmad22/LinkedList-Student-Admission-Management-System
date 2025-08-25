package proj1;
public class Mnode {
    private Major data;
    private Mnode next;
    private Mnode prev;

    public Mnode(Major data) {
        this.data = data;
    }


    public Major getData() {
        return data;
    }


    public void setData(Major data) {
        this.data = data;
    }


    public Mnode getNext() {
        return next;
    }

    public void setNext(Mnode next) {
        this.next = next;
    }


    public Mnode getPrev() {
        return prev;
    }

    public void setPrev(Mnode prev) {
        this.prev = prev;
    }
}


