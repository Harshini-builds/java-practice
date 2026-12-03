package collections;

public class Task {

	private int taskid;
	private String taskname;
	private int priority;
	public int getTaskid() {
		return taskid;
	}
	public void setTaskid(int taskid) {
		this.taskid = taskid;
	}
	public String getTaskname() {
		return taskname;
	}
	public void setTaskname(String taskname) {
		this.taskname = taskname;
	}
	public int getPriority() {
		return priority;
	}
	public void setPriority(int priority) {
		this.priority = priority;
	}
	public Task(int taskid, String taskname, int priority) {
		super();
		this.taskid = taskid;
		this.taskname = taskname;
		this.priority = priority;
	}
	public Task() {
		super();
	}
	@Override
	public String toString() {
		return "Task [taskid=" + taskid + ", taskname=" + taskname + ", priority=" + priority + "]";
	}
	
	
}
