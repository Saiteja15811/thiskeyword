class Student{
    String sname;
    int sid;
    void attendance(String sname,int sid){
        this.sid = sid;
       // this.sname = sname;
    }
    void show(){
        System.out.println(sname);
        System.out.println(sid);
    }
}
public class thiskeyword {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.sname ="sai";
        obj.sid=1;
        obj.show();
        obj.attendance("SAI",3);
        obj.show();
    }
}
