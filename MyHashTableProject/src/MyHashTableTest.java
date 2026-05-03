import java.util.Random;

public class MyHashTableTest {
    
    public static void main(String[] args) {
        System.out.println(" Assignment 3 ");
        System.out.println(" Akhmetali MCS - 2501");

        testHashTable(11, 10000);

        testHashTable(100, 10000);

        testBasicOperations();
    }

    private static void testHashTable(int M, int numElements) {
        System.out.println("Test with M=" + M + " buckets and " + numElements + " elements");

        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>(M);

        Random random = new Random(42);

        String[] firstNames = {
            "Alibek", "Aigerim", "Dias", "Daniyar", "Yerlan", "Zhanna",
            "Ilyas", "Kamila", "Marat", "Nurlan", "Samat", "Togzhan",
            "Arman", "Asel", "Baurzhan", "Gulmira", "Kanat", "Saltanat"
        };
        
        String[] studentNames = {
            "Adil", "Aida", "Bakyt", "Dariya", "Erbol", "Farida",
            "Galym", "Indira", "Kuanysh", "Laura", "Madina", "Nursultan",
            "Raushan", "Serik", "Talgat", "Ulzhan", "Yerkin", "Zarina"
        };
        
        System.out.println("Adding " + numElements + " random elements...\n");
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < numElements; i++) {
            int id = random.nextInt(100000);
            String name = firstNames[random.nextInt(firstNames.length)];
            MyTestingClass key = new MyTestingClass(id, name);

            String studentName = studentNames[random.nextInt(studentNames.length)];
            int age = 18 + random.nextInt(7);
            double gpa = 2.0 + random.nextDouble() * 2.0;
            Student value = new Student(studentName, age, gpa);

            table.put(key, value);
        }
        
        long endTime = System.currentTimeMillis();
        
        System.out.println("✓ Insertion completed in " + (endTime - startTime) + " ms");
        System.out.println("✓ Final size: " + table.size() + " elements\n");

        table.printBucketSizes();

        analyzeDistribution(table, M);
        
        System.out.println("\n");
    }

    private static void analyzeDistribution(MyHashTable<MyTestingClass, Student> table, int M) {
        System.out.println("=== Distribution Quality Analysis ===");
        
        double expectedPerBucket = (double) table.size() / M;
        System.out.printf("Expected elements per bucket: %.2f\n", expectedPerBucket);
        
        System.out.println("\nUniform distribution indicators:");
        System.out.println("✓ All buckets should have approximately " + (int)expectedPerBucket + " elements");
        System.out.println("✓ No bucket should be significantly empty or overloaded");
        System.out.println("✓ Load factor should be reasonable (< 5.0 for good performance)");
        
        double loadFactor = (double) table.size() / M;
        System.out.printf("\nActual load factor: %.2f ", loadFactor);
        
        if (loadFactor < 1.0) {
            System.out.println("(Excellent - very sparse)");
        } else if (loadFactor < 3.0) {
            System.out.println("(Good - well distributed)");
        } else if (loadFactor < 5.0) {
            System.out.println("(Acceptable - moderate collisions)");
        } else {
            System.out.println("(High - many collisions, consider larger M)");
        }
        
        System.out.println("\nHashCode method effectiveness:");
        System.out.println("Our custom hashCode() uses:");
        System.out.println("  • Prime multiplier 31 for id field");
        System.out.println("  • Polynomial rolling hash with prime 37 for name");
        System.out.println("  • Formula: hash = (id * 31) + nameHash");
        System.out.println("This ensures good distribution across buckets!");
    }

    private static void testBasicOperations() {
        System.out.println("Testing Basic Operations");
        
        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>();

        System.out.println("1. Testing PUT operation:");
        MyTestingClass key1 = new MyTestingClass(1001, "Alibek");
        Student student1 = new Student("Nurlan", 20, 3.5);
        table.put(key1, student1);
        System.out.println("   Put: " + key1 + " -> " + student1);
        
        MyTestingClass key2 = new MyTestingClass(1002, "Aigerim");
        Student student2 = new Student("Aida", 21, 3.8);
        table.put(key2, student2);
        System.out.println("   Put: " + key2 + " -> " + student2);
        System.out.println("   Size: " + table.size() + "\n");

        System.out.println("2. Testing GET operation:");
        Student retrieved = table.get(key1);
        System.out.println("   Get key1: " + retrieved);
        System.out.println("   Match: " + retrieved.equals(student1) + "\n");

        System.out.println("3. Testing CONTAINS operation:");
        boolean contains = table.contains(student1);
        System.out.println("   Contains student1: " + contains);
        
        Student notInTable = new Student("Unknown", 99, 0.0);
        contains = table.contains(notInTable);
        System.out.println("   Contains unknown student: " + contains + "\n");
        
      System.out.println("4. Testing GETKEY operation:");
        MyTestingClass foundKey = table.getKey(student2);
        System.out.println("   GetKey for student2: " + foundKey);
        System.out.println("   Match: " + foundKey.equals(key2) + "\n");

        System.out.println("5. Testing UPDATE (PUT with existing key):");
        Student updatedStudent = new Student("Nurlan", 21, 3.9);
        table.put(key1, updatedStudent);
        System.out.println("   Updated key1 with: " + updatedStudent);
        System.out.println("   Size (should not change): " + table.size());
        Student check = table.get(key1);
        System.out.println("   Retrieved: " + check);
        System.out.println("   Updated successfully: " + check.equals(updatedStudent) + "\n");

        System.out.println("6. Testing REMOVE operation:");
        System.out.println("   Size before remove: " + table.size());
        Student removed = table.remove(key1);
        System.out.println("   Removed: " + removed);
        System.out.println("   Size after remove: " + table.size());
        System.out.println("   Get removed key: " + table.get(key1) + " (should be null)\n");

        System.out.println("All operations completed successfully!");
    }
}
