public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        int task1Id = manager.addNewTask(new Task("Задача 1", "Описание 1"));
        int task2Id = manager.addNewTask(new Task("Задача 2", "Описание 2"));

        int epic1Id = manager.addNewEpic(new Epic("Эпик 1", "С двумя подзадачами"));
        int sub1Id = manager.addNewSubtask(new Subtask("Подзадача 1.1", "Описание", epic1Id));
        int sub2Id = manager.addNewSubtask(new Subtask("Подзадача 1.2", "Описание", epic1Id));

        int epic2Id = manager.addNewEpic(new Epic("Эпик 2", "С одной подзадачей"));
        int sub3Id = manager.addNewSubtask(new Subtask("Подзадача 2.1", "Описание", epic2Id));

        System.out.println("Задачи: " + manager.getTasksList());
        System.out.println("Эпики: " + manager.getEpicsList());
        System.out.println("Подзадачи: " + manager.getSubtasksList());

        manager.updateTask(new Task(task1Id, "Задача 1", "Описание 1", Status.IN_PROGRESS));
        manager.updateSubtask(new Subtask(sub1Id, "Подзадача 1.1", "Описание", Status.DONE, epic1Id));
        manager.updateSubtask(new Subtask(sub3Id, "Подзадача 2.1", "Описание", Status.DONE, epic2Id));

        System.out.println("Эпик 1: " + manager.getEpicById(epic1Id));
        System.out.println("Эпик 2: " + manager.getEpicById(epic2Id));

        manager.removeTaskById(task2Id);
        manager.removeEpicById(epic1Id);

        System.out.println("Задачи: " + manager.getTasksList());
        System.out.println("Эпики: " + manager.getEpicsList());
        System.out.println("Подзадачи: " + manager.getSubtasksList());
    }
}
