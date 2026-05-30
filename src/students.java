public class students {
    int id;
    String name;
    int age;

    public students(int id,String name,int age){
        this.id=id;
        this.name=name;
        this.age=age;

    }
    public void display(){
        System.out.println("ID:"+ id);
        System.out.println("NAME:"+ name);
        System.out.println("AGE:"+ age);
    }

}
