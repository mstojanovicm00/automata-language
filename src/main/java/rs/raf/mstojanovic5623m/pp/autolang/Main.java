package rs.raf.mstojanovic5623m.pp.autolang;

public class Main {
    public static void main(String[] args) {
        Runner runner = new Runner() {};
        runner.execute("test.autolang");
        System.out.println(runner.evaluate("a"));
    }
}
