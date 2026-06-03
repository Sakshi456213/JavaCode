package module1;

public class AssignmentNo27
{
	int instanceVar = 10;       // global
    static int staticVar = 20;  // static

    void show() {
        int localVar = 5;       // local

        System.out.println("Local: " + localVar);
        System.out.println("Instance: " + instanceVar);
        System.out.println("Static: " + staticVar);
    }

    public static void main(String[] args) {
        AssignmentNo27 obj = new AssignmentNo27();
        obj.show();
    }
}


