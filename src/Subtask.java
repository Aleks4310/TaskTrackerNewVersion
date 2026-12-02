public class Subtask extends Task{
    private int epicId;
    public Subtask(String name, String desc, int epicId){
        super(name, desc);
        this.epicId = epicId;
    }
    public Subtask(int id, String name, String desc, Status status, int epicId) {
        super(id, name, desc, status);
        this.epicId = epicId;
    }


    public int getEpicId() {
        return epicId;
    }

    @Override
    public String toString(){
        return "Subtask{id=" + getId() + ", name='" + getName() + "', desc='" + getDesc() + "', status=" + getStatus() + ", epicId=" + epicId + "}";
    }
}
