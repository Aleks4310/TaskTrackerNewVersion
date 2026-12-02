import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManager {
    private int id = 0;
    private Map<Integer, Task> tasks = new HashMap<>();
    private Map<Integer, Epic> epics = new HashMap<>();
    private Map<Integer, Subtask> subtasks = new HashMap<>();

    public int addNewTask(Task task){
        id++;
        task.setId(id);
        tasks.put(id, task);
        return id;
    }

    public int addNewEpic(Epic epic){
        id++;
        epic.setId(id);
        epics.put(id, epic);
        return id;
    }

    public int addNewSubtask(Subtask subtask) {
        Epic epic = epics.get(subtask.getEpicId());
        if (epic == null){
            throw new IllegalArgumentException("Нет связанного эпика");
        } else {
            id++;
            subtask.setId(id);
            subtasks.put(id, subtask);
            epic.addSubtaskId(id);
            return id;
        }

    }

    public ArrayList<Task> getTasksList(){
        return new ArrayList<>(tasks.values());
    }

    public ArrayList<Epic> getEpicsList(){
        return new ArrayList<>(epics.values());
    }

    public ArrayList<Subtask> getSubtasksList(){
        return new ArrayList<> (subtasks.values());
    }

    public void deleteAllTasks(){
        tasks.clear();
    }

    public void deleteAllEpics(){
        epics.clear();
        subtasks.clear();
    }

    public void deleteAllSubtasks(){
        subtasks.clear();
        for (Epic epic : epics.values()) {
            epic.clearSubtasksId();
            epic.setStatus(Status.NEW);
        }
    }

    public Task getTaskById(int id){
        return tasks.get(id);
    }

    public Epic getEpicById(int id){
        return epics.get(id);
    }

    public Subtask getSubtaskById(int id){
        return subtasks.get(id);
    }

    public void removeTaskById(int id){
        tasks.remove(id);
    }

    public void removeEpicById(int id){
        Epic epic =epics.remove(id);
        if (epic != null) {
            for (int subtasksId : epic.getSubtasksId()){
                subtasks.remove(subtasksId);
            }
        }
    }

    public void removeSubtaskById(int id){
        Subtask subtask = subtasks.remove(id);
        if (subtask != null){
            Epic epic = epics.get(subtask.getEpicId());
            if (epic != null) {
                epic.removeSubtaskId(id);
            }
        }
    }

    public List<Subtask> getEpicSubtasks(int epicId) {
        List<Subtask> result = new ArrayList<>();
        Epic epic = epics.get(epicId);

        if (epic != null) {
            for (int subtaskId : epic.getSubtasksId()) {
                result.add(subtasks.get(subtaskId));
            }
        }
        return result;
    }

    public void updateTask(Task task) {
        if (task != null && tasks.containsKey(task.getId())) {
            tasks.put(task.getId(), task);
        }
    }

    public void updateEpic(Epic epic) {
        Epic savedEpic = epics.get(epic.getId());
        if (savedEpic != null) {
            savedEpic.setName(epic.getName());
            savedEpic.setDesc(epic.getDesc());
        }
    }

    public void updateSubtask(Subtask subtask) {
        if (subtask == null) {
            return;
        }
        int id = subtask.getId();
        int epicId = subtask.getEpicId();

        Subtask savedSubtask = subtasks.get(id);
        if (savedSubtask != null && savedSubtask.getEpicId() == epicId) {
            subtasks.put(id, subtask);
            Epic epic = epics.get(epicId);
            if (epic != null) {
                updateEpicStatus(epic);
            }
        }
    }

    private void updateEpicStatus(Epic epic) {
        List<Integer> subtaskIds = epic.getSubtasksId();
        if (subtaskIds.isEmpty()) {
            epic.setStatus(Status.NEW);
            return;
        }
        int newCount = 0;
        int doneCount = 0;
        for (int subtaskId : subtaskIds) {
            Subtask subtask = subtasks.get(subtaskId);
            if (subtask.getStatus() == Status.NEW) {
                newCount++;
            } else if (subtask.getStatus() == Status.DONE) {
                doneCount++;
            }
        }
        if (newCount == subtaskIds.size()) {
            epic.setStatus(Status.NEW);
        } else if (doneCount == subtaskIds.size()) {
            epic.setStatus(Status.DONE);
        } else {
            epic.setStatus(Status.IN_PROGRESS);
        }

    }



}
