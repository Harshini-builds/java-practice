package collections;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;
public class TaskManager {

	Scanner scan=new Scanner(System.in);
	PriorityQueue<Task> pq=new PriorityQueue<>(  Comparator.comparingInt(Task::getPriority));

	public String addTask() {
		System.out.println("Enter task id");
		int taskid=scan.nextInt();
		scan.nextLine();
		System.out.println("Enter the task name ");
		String taskname=scan.nextLine();

		System.out.println("Enter the priority from 1 ");
		int priority=scan.nextInt();
		Iterator<Task> i=pq.iterator();
		while(i.hasNext()) {
			 Task existingTask = i.next();

			if(i.next().getTaskid()==taskid|| i.next().getPriority()==priority) {
				return "Task with this id or priority already exists";
			}
		}	
		pq.add(new Task(taskid,taskname,priority));
		return  "Task Added Successfully";
	}
	public void doNextTask() {
		if(!(pq.isEmpty())) {
			pq.poll();
		}
		else {
			System.out.println("No data added yet");
		}
	}
	public void viewAllPendingTaks() {
		Iterator<Task> i=pq.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}
	public static void main(String[] args) {
		TaskManager t=new TaskManager();
		System.out.println("----------------------------------------------------------------------");
		System.out.println("Task Manager");
		System.out.println("----------------------------------------------------------------------");

		while(true) {
			System.out.println("1.Add Task\n2.Do Next Task\n3.View All Pending Tasks\n4.Exit");
			System.out.println("Enter your choice ");
			int choice=t.scan.nextInt();
			switch(choice) {
			case 1:
				System.out.println(t.addTask());
				break;
			case 2:
				t.doNextTask();
				break;
			case 3:
				t.viewAllPendingTaks();
				break;
			case 4:
				System.exit(0);
				break;
			default:
				System.out.println("You entered wrong choice check and e-enter ");
			}

		}
	}
}
