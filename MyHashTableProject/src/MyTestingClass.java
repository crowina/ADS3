
public class MyTestingClass {
    private int id;
    private String name;
    
    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash = id * 31;
        

        if (name != null) {
            int nameHash = 0;
            for (int i = 0; i < name.length(); i++) {
                nameHash = nameHash * 37 + name.charAt(i);
            }
            hash += nameHash;
        }
        
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        MyTestingClass other = (MyTestingClass) obj;

        if (id != other.id) return false;

        if (name == null) {
            return other.name == null;
        }
        return name.equals(other.name);
    }
    
    @Override
    public String toString() {
        return "MyTestingClass{id=" + id + ", name='" + name + "'}";
    }

    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
}
