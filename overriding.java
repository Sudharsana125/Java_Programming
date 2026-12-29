
class King {
    void property() {
        System.out.println("King has a palace");
    }
}

class Prince extends King {
    void sword() {
        System.out.println("Prince has a sword");
    }
}

class Princess extends King {
    void crown() {
        System.out.println("Princess has a crown");
    }
}

public class overriding {
    public static void main(String[] args) {

        Prince p = new Prince();
        p.property();
        p.sword();

        Princess ps = new Princess();
        ps.property();
        ps.crown();
    }
}