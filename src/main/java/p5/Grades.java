package p5;

import java.util.HashMap;

public class Grades {

	public static double FindMaxGPA(HashMap<String, Double> grades) {

		double maxGPA = Double.MIN_VALUE;

		for (double gpa : grades.values()) {
			if (gpa > maxGPA) {
				maxGPA = gpa;
			}
		}

		return maxGPA;
	}
	
	public static void PrintMaxGPA_Students(HashMap<String,Double> grades) {
		double maxGPA = FindMaxGPA(grades);
		for (String name : grades.keySet()) {
			if(grades.get(name) == maxGPA) {
				System.out.println("Highest GPA(s): "+name);
			}
		}
	}

	public static double FindAvgGPA(HashMap<String, Double> grades) {
		double avgGPA = 0.0;

		for (double gpa : grades.values()) {
			avgGPA += gpa;
		}
		avgGPA = avgGPA / grades.size();

		return avgGPA;
	}
	
	public static int FindLess_Than_Avg(HashMap<String, Double> grades) {
		int res = 0;
		double avg = FindAvgGPA(grades);
		for (double gpa : grades.values()) {
			if(gpa < avg) {
				res++;
			}
		}
		return res;
	}

	public static void main(String[] args) {
		HashMap<String, Double> grades = new HashMap<String, Double>();

		grades.put("Nijat Mammadov", 2.3);
		grades.put("Azim Kazimov", 2.1);
		grades.put("Sultan Aliyev", 4.0);
		grades.put("Kamran Gulizade", 3.2);
		grades.put("Michael Jackson", 1.8);
		grades.put("Nijat Mammadli", 4.0);
		
		PrintMaxGPA_Students(grades);
		System.out.println("Average GPA: "+FindAvgGPA(grades)+"\n");
		System.out.println("Number of Students who have less than Average: "+FindLess_Than_Avg(grades)+"\n");
		

	}

}
