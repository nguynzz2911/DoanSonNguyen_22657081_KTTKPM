public class Main {
    public static void main(String[] args) {
        File file1 = new File("file1.txt", 10L);
        File file2 = new File("file2.txt", 20L);
        File file3 = new File("file3.txt", 30L);

        Folder folder1 = new Folder("folder1");
        folder1.add(file1);
        folder1.add(file2);

        Folder root = new Folder("root");
        root.add(folder1);
        root.add(file3);

        root.showDetails(" ");
    }
}