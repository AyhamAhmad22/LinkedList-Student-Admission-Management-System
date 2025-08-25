package proj1;
public class Snode {
    private Student data;
    private Snode next;

    Snode(Student data){
        this.data=data;
    }

    public Student getData() {
        return data;
    }

    public void setData(Student data) {
        this.data = data;
    }

    public Snode getNext() {
        return next;
    }

    public void setNext(Snode next) {
        this.next = next;
    }
}

