/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arabiaqueuearray;

/**
 *
 * @author User
 */
public class Student {
   private int id;
   private String name;
   private String program;
   
   public Student(int id, String name, String program){
       this.id = id;
       this.name = name;
       this.program = program;
   }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    @Override
    public String toString() {
        return "\nStudent{" + "\nid=" + id + ",\n name=" + name + ",\n program=" + program + '}';
    }
    
}
