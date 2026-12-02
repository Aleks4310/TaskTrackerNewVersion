public class Task {
    private int id;
    private String name;
    private String desc;
    private Status status;
    public Task(String name,String desc){
        status = Status.NEW;
        this.name = name;
        this.desc = desc;

    }

    public Task(int id, String name, String desc, Status status) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.status = status;

    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc){
        this.desc = desc;
    }

    public Status getStatus() {
        return status;
    }
    public void setId(int id){
        this.id = id;
    }

    public void setStatus(Status status){
        this.status = status;
    }

    @Override
    public String toString(){
        return "Task(id=" + id + ", name=" + name + ", desc=" + desc + ", status=" + status + ")";
    }
}
