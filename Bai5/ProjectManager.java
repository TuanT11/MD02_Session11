package Bai5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class ProjectManager{
    private ArrayList<Project> listP  = new ArrayList<>();
    public void addProject(Project p){
        this.listP.add(p);
    }
    public void displayListProject(){
        for(var x : listP){
            x.displayData();
        }
    }
    public void displayListProjectNoEmployee(){
        for(var x : listP){
            if(x.getList().isEmpty()){
                x.displayData();
            }
        }
    }
    public void changeProject(String Id, String projectName, String startDate,String endDate, String status){
        Project e = null;
        for (var x : listP){
            if(x.getProjectId().equals(Id)){
                e = x;
            }
        }
        for(int i = 0; i < Project.indexID; i++){
            if(e.getProjectId().equals(Project.listID[i])){
                Project.listID[i] = Id.isEmpty()?e.getProjectId():Id;
                break;
            }
        }

        for(int i = 0; i < Project.indexName; i++){
            if(e.getProjectName().equals(Project.listName[i])){
                Project.listName[i] = projectName.isEmpty()?e.getProjectName():projectName;
            }
        }
        e.setProjectId(Id.isEmpty() ? e.getProjectId() : Id);
        e.setProjectName(projectName.isEmpty()?e.getProjectName():projectName);
        e.setStartDate(startDate.isEmpty() ? e.getStartDate() : LocalDate.parse(startDate));
        e.setEndDate(endDate.isEmpty()?e.getEndDate(): LocalDate.parse(endDate));
        e.setStatus(status.isEmpty()?e.getStatus():Status.valueOf(status));
    }
    public void removeProject(String Id){
        for(int i = 0; i < Project.indexID; i++){
            if(Project.listID[i].equals(Id)){
                Project.listID[i] = "";
                break;
            }
        }
        for(int i = 0; i < Project.indexName; i++){
            if(Project.listName[i].equals(getNameById(Id))){
                Project.listName[i] = "";
                break;
            }
        }
        Iterator<Project> it = this.listP.iterator();
        while(it.hasNext()){
            Project p = it.next();
            if(p.getProjectId().equals(Id)){
                it.remove();
            }
        }
    }

    public void addEmployeeIntoProjectById(String Id, Employee e){
        for(var x : this.listP){
            if(x.getProjectId().equals(Id)){
                x.addEmployeeIntoProject(e);
            }
        }
    }

    public void searchProjectByName(String projectName){
        for(var x : this.listP){
            if(x.getProjectName().equals(projectName)){
                x.displayData();
            }
        }
    }

    public void listEmployeeFollowRole(){
        for(var x : this.listP){
            Map<Role, Integer> map = new HashMap<>();
            for(var y : x.getList()){
                if(!map.containsKey(y.getRole())){
                    map.put(y.getRole(), 1);
                }
                else{
                    map.put(y.getRole(), map.get(y.getRole()) + 1);
                }
            }
            List<Map.Entry<Role, Integer>> l = new ArrayList<>(map.entrySet());
            System.out.printf("Số lượng nhân viên theo vai trò của dự án %s\n", x.getProjectName());
            for(var z : l){
                System.out.printf("Vị trí %s có số lượng: %d\n", z.getKey(), z.getValue());

            }
        }
    }

    public void projectRunningAndAlmostExpire(){
        LocalDate current = LocalDate.now();
        long maxn = Long.MIN_VALUE;
        for(var x : this.listP){
            long s = ChronoUnit.DAYS.between(current, x.getEndDate());
            if(maxn <= s){
                maxn = s;
            }
        }
        for(var x : this.listP){
            long temp = ChronoUnit.DAYS.between(current, x.getEndDate());
            if(current.isBefore(x.getEndDate()) && x.getStatus().toString().equals("RUNNING") && temp == maxn){
                x.displayData();
            }
        }
    }

    public String getNameById(String id) {
        for (var x : this.listP) {
            if(x.getProjectId().equals(id)){
                return x.getProjectName();
            }
        }
        return "";
    }
}
