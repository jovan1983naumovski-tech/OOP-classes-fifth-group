package person;
public class Student extends Person{

    int idNumber;

    public Student(int age, String name,String surname,String gender,int idNumber ) {
        super(age, name, surname, gender);
        this.idNumber = idNumber;
    }
    public Student() {

    }

    public void setIdNumber(int idNumber){
        this.idNumber = idNumber;

    }

    public int getIdNumber(){
       return idNumber;

    }
}

