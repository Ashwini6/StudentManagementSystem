package springmvc11.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import springmvc11.dao.StudentDao;
import springmvc11.dto.Student;

@Controller
public class MyController {
	
	private Object student;
	@RequestMapping("/i")
	@ResponseBody
	public void insert(@ModelAttribute Student student) {
		System.out.println(student);
		
		StudentDao studentDao= new StudentDao();
		studentDao.insert(student);
		}
	
	
	//localhost:8080/springmvc11/fid?id=1
	@RequestMapping("/fid")
	//@responseBody :- it does not send the obj to FE so we use ModelAndView class display the obj to FE
	public ModelAndView fetchById(@ModelAttribute Student std) {  //@RequestParam("id") long id) {

	StudentDao studentDao =new StudentDao();
	Student student = studentDao.fetchById(std.getId());
	
	ModelAndView  modelAndView = new ModelAndView("fetch.jsp");
	modelAndView.addObject("data", student);
	
	return modelAndView;
	
}
	
	//localhost:8080/springmvc11/Did/1
	
	@RequestMapping("/did")
	@ResponseBody
	public ModelAndView deleteById(@ModelAttribute Student std) {  //@PathVariable("id") long id) {
		
		StudentDao studentDao =new StudentDao();
		//return studentDao.deleteById(std.getId());
		studentDao.deleteById(std.getId());
		
		List<Student> list =  studentDao.fetchAll();	
		
		ModelAndView modelAndView = new ModelAndView("fetchall.jsp");
		modelAndView.addObject("data", list);
		return modelAndView;
		
		
	}


	@RequestMapping("/fall")
public ModelAndView fetchAll()
{
	StudentDao studentDao = new StudentDao();
	List<Student> list =  studentDao.fetchAll();	
	
	
	ModelAndView modelAndView = new ModelAndView("fetchall.jsp");
	modelAndView.addObject("data", list);
	return modelAndView;
}


	@RequestMapping("/dall")
	@ResponseBody
public String deleteall()	
{
	StudentDao studentDao = new StudentDao();
	return studentDao.deleteAll();
}
	@RequestMapping("/update")
	public ModelAndView edit(@ModelAttribute Student student) {
		StudentDao studentDao = new StudentDao();
		studentDao.edit(student);
		
		List<Student> list = studentDao.fetchAll();
		ModelAndView modelAndView = new ModelAndView("fetchall.jsp");
		modelAndView.addObject("data",list);
		return modelAndView;
		
		
	}
}



	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	









































