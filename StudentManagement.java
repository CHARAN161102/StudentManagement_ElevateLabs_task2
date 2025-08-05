import java.util.*;

class Student{
    private int id;
    private String name;
    private int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getMarks() {
        return marks;
    }
    public String toString(){
        return id + " " + name + " " + marks;
    }
}

public class StudentManagement {
    public static void main(String[] args){
        Scanner s1 = new Scanner(System.in);
        Scanner s2 = new Scanner(System.in);
        List<Student> c = new ArrayList<Student>();
        int ch;
        do{
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete");
            System.out.println("5. Update");
            System.out.print("Enter your choice: ");
            ch = s1.nextInt();

            switch(ch){
                case 1:
                    System.out.print("Enter ID: ");
                    int id = s1.nextInt();
                    System.out.print("Enter Name: ");
                    String name = s2.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = s1.nextInt();
                    c.add(new Student(id, name, marks));
                    break;
                case 2:
                    Iterator<Student> i = c.iterator();
                    while(i.hasNext()){
                        Student s = i.next();
                        System.out.println(s);
                    }
                    break;
                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = s1.nextInt();
                    boolean found = false;
                    i = c.iterator();
                    while(i.hasNext()){
                        Student s = i.next();
                        if(s.getId() == searchId){
                            System.out.println(s);
                            found = true;
                            break;
                        }
                    }
                    if(!found) {
                        System.out.println("Student not found.");
                    }
                    break;
                case 4:
                    found = false;
                    System.out.print("Enter ID to delete: ");
                    int deleteId = s1.nextInt();
                    i = c.iterator();
                    while(i.hasNext()) {
                        Student s = i.next();
                        if (s.getId() == deleteId) {
                            i.remove();
                            found = true;
                        }
                    }
                    if(!found) {
                        System.out.println("Student not found.");
                    } else {
                        System.out.println("Student deleted successfully.");
                    }
                    break;

                case 5:
                    found = false;
                    System.out.print("Enter ID to update: ");
                    int updateId = s1.nextInt();
                    i = c.iterator();
                    while(i.hasNext()) {
                        Student s = i.next();
                        if (s.getId() == updateId) {
                            System.out.print("Enter new Name: ");
                            String newName = s2.nextLine();
                            System.out.print("Enter new Marks: ");
                            int newMarks = s1.nextInt();
                            c.remove(s);
                            c.add(new Student(updateId, newName, newMarks));
                            found = true;
                            break;
                        }
                    }
                    if(!found) {
                        System.out.println("Student not found.");
                    } else {
                        System.out.println("Student updated successfully.");
                    }
                    break;

            }
        }while (ch != 0);
    }
}
