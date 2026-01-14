public class Package<T> implements Identifiable {
    String id;
    T content;
    PackageType type;
    int priority;

    public Package(String id, T content, PackageType type, int priority) {
        this.id = id;
        this.content = content;
        this.type = type;
        this.priority = priority;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Package CL: " + id + " [" + type + "]";
    }

    public String getContent() {
        return content.toString();
    }

}