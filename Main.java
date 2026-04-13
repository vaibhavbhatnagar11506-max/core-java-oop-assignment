public class Main {
    public static void main(String[] args) {
        int[] studentMarks = {85, 90, 78, 92, 88};
        Student s1 = new Student(101, "John Doe", studentMarks);
        
        System.out.println("--- Student Details ---");
        s1.displayDetails();
        s1.formatName();
        s1.displayMarks();

        System.out.println("\n--- Employee Details ---");
        Employee e1 = new Employee(501, "Alice", 50000);
        Employee e2 = new Employee(502, "Bob", 55000);
        e1.displayEmployee();
        e2.displayEmployee();

        System.out.println("\n--- Product Encapsulation ---");
        Product p = new Product();
        p.setProductId(1001);
        p.setProductName("Java Guide");
        p.setPrice(450.0);
        System.out.println("Product: " + p.getProductName() + " | Price: " + p.getPrice());

        System.out.println("\n--- Method Overloading (Billing) ---");
        ProductBilling bill = new ProductBilling();
        System.out.println("Bill for 1 item: " + bill.calculateBill(100.0));
        System.out.println("Bill for 3 items: " + bill.calculateBill(100.0, 200.0, 150.0));

        System.out.println("\n--- Inheritance (College Student) ---");
        CollegeStudent cs = new CollegeStudent(201, "Jane Smith", studentMarks, "City University");
        cs.displayCollegeDetails();
    }
}