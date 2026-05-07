class Student {
    private String name;
    private int id;

    public Student() {
        this("Unknown", 0);
    }
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

