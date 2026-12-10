/*
Today's challenge: Student Result Management

Your task: Build a small Java program that manages student records and calculates their results.
Requirements
1. Create a Student class.
2. Store:
   - Student ID
   - Student name
   - Marks in 3 subjects
3. Create methods:
   - calculateTotal()
   - calculatePercentage()
   - displayResult()
4. Store multiple students using an ArrayList.
5. Display all students with their percentages.
6. Identify the student with the highest percentage.
Conditions
- Use constructors.
- Use encapsulation (private variables).
- Use appropriate methods.
- Don't write everything inside main().
- Handle invalid marks (less than 0 or greater than 100).
*/

class Student{
    int id;
    String name;
    int marks1;
    int marks2;
    int marks3;

    Student(int id, String name, int marks1, int marks2, int marks3){
      this.id = id;
      this.name = name;
      this.marks1 = marks1;
      this.marks2 = marks2;
      this.marks3 = marks3;
   }

   public int calculateTotal(){
      return marks1+marks2+marks3;
   }

   public int calculatePercentage(){
      return (calculateTotal()/3);
   }

   public void displayResuld(){
      System.out.println("Student ID: "+this.id);
      System.out.println("Student Name: "+this.name);
      System.out.println("Total Marks: "+calculateTotal());
      System.out.println("Percentage: "+calculatePercentage());
   }
   
}