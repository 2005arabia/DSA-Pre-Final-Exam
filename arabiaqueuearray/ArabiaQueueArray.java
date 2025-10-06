/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arabiaqueuearray;

/**
 *
 * @author User
 */
public class ArabiaQueueArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        QueueArray studentQueue = new QueueArray(5);

        Student s1 = new Student(101, "Christian", "BSIT");
        Student s2 = new Student(102, "Vilmar Bayot", "BSIT");
        Student s3 = new Student(103, "Charles Pangag", "BSIT");

      
        studentQueue.enqueue(s1);
        studentQueue.enqueue(s2);
        studentQueue.enqueue(s3);
        studentQueue.display();
        studentQueue.dequeue();
        studentQueue.display();
    }
}



    
    

