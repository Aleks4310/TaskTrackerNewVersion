import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Epic extends Task {
    private List<Integer> subtasksId = new ArrayList<>();
    Epic(String name, String desc){
        super(name, desc);
    }

    public void addSubtaskId(int id){
        subtasksId.add(id);
    }

    public void clearSubtasksId(){
        subtasksId.clear();
    }
    public void removeSubtaskId(Integer id){
        subtasksId.remove(id);
    }

    public List<Integer> getSubtasksId() {
        return subtasksId;
    }

    @Override
    public String toString(){
        return "Epic(id=" + getId() + ", name='" + getName() + "', desc='" + getDesc() + ", status=" + getStatus() + ", subtasksId=" + subtasksId + ")";
    }
}
