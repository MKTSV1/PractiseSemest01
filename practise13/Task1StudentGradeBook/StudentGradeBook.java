package semestr1.practise13.Task1StudentGradeBook;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class StudentGradeBook {
    private String studentName;
    private HashMap<String,Integer> grades = new HashMap<>();
    public boolean setGrade(String subject,int score){
        if (subject != null && !subject.isBlank() && 0 <= score && score <= 100){
            grades.put(subject,score);
            return true;
        }
        return false;
    }
    public StudentGradeBook(String studentName){
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getGrade(String subject){
        return grades.getOrDefault(subject,0);
    }
   public double getAverageGrade(){
        if (grades.isEmpty()){
            return 0.0;
        }
        double sum = 0.0;
        for (int score : grades.values()){
            sum += score;
        }
    return sum / grades.size();
    }
    public String getBestSubject(){
        if (grades.isEmpty()) {
            return "Немає";
        }
        double maxValue = -1;
        String maxSubject = "";
        for (Map.Entry<String,Integer> entry : grades.entrySet()){
            if (maxValue < entry.getValue()){
                maxValue = entry.getValue();
                maxSubject = entry.getKey();
            }
        }
        return  maxSubject;
    }
    public int removeFailingSubjects(int minPassScore) {
        int removedCount = 0;
        Iterator<Map.Entry<String,Integer>> it = grades.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() < minPassScore) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }
    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
    public HashMap<String, Integer> getGrades() {
        return grades;
    }
}
