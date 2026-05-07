public class Main {
    public static void main(String[] args) {
        Student[] arr = new Student[3];

        arr[0] = new Student("Ashraful", 1, 3.85);
        arr[1] = new Student("Rezoan", 2, 3.90);
        arr[2] = new Student("Prattay", 3, 3.70);

        System.out.println("Student List:");

        for (Student s : arr) {
            s.showData();
        }
    }
}