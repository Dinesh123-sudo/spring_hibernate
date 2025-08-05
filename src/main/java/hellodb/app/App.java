package hellodb.app;

import hellodb.dao.Studentdao;
import hellodb.model.Student;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		Studentdao studentdao=new Studentdao();
		
		Student student=new Student(1,"ram","gsd");
		studentdao.saveStudent(student);
		
		System.out.print(student.getId());
	}

}
