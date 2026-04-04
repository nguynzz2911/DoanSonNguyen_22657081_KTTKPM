public class File implements FileSystemComponent{
    private String name;
    private Long size;

    public File(String name, Long size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "- File " + name + " (" + size + " KB)");
    }
}
