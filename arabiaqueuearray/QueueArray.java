/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arabiaqueuearray;

/**
 *
 * @author User
 */
public class QueueArray {
  

    private Student[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public QueueArray(int capacity) {
        this.capacity = capacity;
        queue = new Student[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enqueue(Student student) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot add " + student);
            return;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = student;
        size++;
        System.out.println("Enqueued: " + student);
    }

    public Student dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Nothing to dequeue.");
            return null;
        }
        Student removed = queue[front];
        front = (front + 1) % capacity;
        size--;
        System.out.println("Dequeued: " + removed);
        return removed;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Current Queue:");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.println(queue[index]);
        }
    }
}


