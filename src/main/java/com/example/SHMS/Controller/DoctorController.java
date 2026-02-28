package com.example.SHMS.Controller;

import com.example.SHMS.DTO.Department;
import com.example.SHMS.DTO.Doctor;
import com.example.SHMS.DTO.DoctorDTO;
import com.example.SHMS.Repository.DoctorRepository;
import com.example.SHMS.Repository.InterfaceRepository;
import com.example.SHMS.Service.DoctorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private InterfaceRepository deptRepo;
    
    @Autowired
    private DoctorService doctorService;
    
	private Department Department;

    // Redirect from "/doctors" to list
    @GetMapping("")
    public String redirectToDoctorList() {
        return "redirect:/doctors/list";
    }

    // Show doctor form
    @GetMapping("/add")
    public ModelAndView showDoctorForm() {
        ModelAndView mv = new ModelAndView();
        mv.addObject("doctorDTO", new DoctorDTO());
        mv.addObject("departments", deptRepo.findAll());
        mv.setViewName("doctor-form");
        return mv;
    }


    // Save doctor
    @PostMapping("/save")
    public String saveDoctor(@ModelAttribute DoctorDTO dto) {
        Doctor doctor = new Doctor();
        doctor.setName(dto.getName());
        doctor.setSpecialization(dto.getSpecialization());

        Department dept =deptRepo.findById((long) dto.getDepartmentId())

                .orElseThrow(() -> new RuntimeException("Invalid department ID"));
        doctor.setDepartment(dept);
        
        if(dto.getId() != null) {
        	doctorService.updateDoctor(dto.getId(), doctor);
        }else {
        	 doctorRepo.save(doctor);
        }

        return "redirect:/doctors/list";
    }
 
    // List all doctors
    @GetMapping("/list")
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorRepo.findAll());
        return "doctor-list";
    }
    
    
    // view patient details
    @GetMapping("/view/{id}")
    public ModelAndView viewDoctor(@PathVariable Long id) {
    	Doctor doctor = doctorService.getDoctorById(id);
    	
    	ModelAndView mv = new ModelAndView();
    	mv.addObject("doctor", doctor);
    	mv.setViewName("doctorView");
    	return mv; 
    }
    
    
    
    
    // edit doctor details
    @GetMapping("/edit/{id}")
    public ModelAndView editDoctor(@PathVariable Long id) {
    	Doctor doctor = doctorService.getDoctorById(id);
    	
    	// converting doctor entity to doctorDTO because for the doctor-form line:13
    	DoctorDTO dto = new DoctorDTO();
    	dto.setId(doctor.getId());
    	dto.setName(doctor.getName());
    	dto.setSpecialization(doctor.getSpecialization());
    	dto.setDepartmentId(doctor.getDepartment().getId());
    	
    	ModelAndView mv = new ModelAndView();
    	mv.addObject("doctorDTO", dto);
    	mv.addObject("departments", deptRepo.findAll());
    	mv.setViewName("doctor-form");
    	return mv;
    	 
    }
    
    
    // delete doctor
    @GetMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        Doctor doctor = doctorRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctorRepo.delete(doctor);  // Automatically deletes appointments
        return "redirect:/doctors/list";
    }


    // Below for Doctor Dashboard //
    
    // load this page 
    
    @GetMapping("/doctor/login")
    public String showDoctorLogin() {
        return "doctorLogin"; 
    }
    
    
    // Authentication of password
    
    @PostMapping("/doctor/login") 
    public String handleLogin(@RequestParam String username, @RequestParam String password, Model model) {
        if (username.equals("admin@gmail.com") && password.equals("admin123")) {
            return "/dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "doctorLogin";
        }
        
    }
    
    
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        // Add model attributes as needed
        return "dashboard"; // refers to dashboard.html in templates folder
    }
}
















	
//	  @Autowired
//	    private DoctorRepository doctorRepo;
//
//	    @Autowired
//	    private InterfaceRepository deptRepo;
//
//	    // 1) Show form to add doctor
//	    @RequestMapping("/addDoctor")
//	    public ModelAndView showDoctorForm() {
//	        ModelAndView mv = new ModelAndView();
//	        mv.addObject("doctorDTO", new DoctorDTO());
//	        mv.addObject("departments", deptRepo.findAll());
//	        mv.setViewName("doctor-form");
//	        return mv;
//	    }
//
//	    // 2) Save doctor
//	    @RequestMapping("/saveDoctor")
//	    public ModelAndView saveDoctor(@ModelAttribute DoctorDTO dto) {
//	        Doctor doctor = new Doctor();
//	        doctor.setName(dto.getName());
//	        doctor.setSpecialization(dto.getSpecialization());
//
//	        Department dept = deptRepo.findById(dto.getDepartmentId())
//	                .orElseThrow(() -> new RuntimeException("Invalid department ID"));
//	        doctor.setDepartment(dept);
//
//	        doctorRepo.save(doctor);
//
//	        ModelAndView mv = new ModelAndView();
//	        mv.addObject("successMsg", "Doctor added successfully!");
//	        mv.setViewName("success");
//	        return mv;
//	    }
//
//	    // 3) List all doctors
//	    @RequestMapping("/viewDoctors")
//	    public ModelAndView listDoctors() {
//	        List<Doctor> doctors = (List<Doctor>) doctorRepo.findAll();
//	        ModelAndView mv = new ModelAndView();
//	        mv.addObject("doctorList", doctors);
//	        mv.setViewName("doctor-list");
//	        return mv;
//	
//	    }
//	
//}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//    @Autowired
//    private DoctorRepository doctorRepo;
//
//    @Autowired
//    private InterfaceRepository deptRepo;
//
//	private Department Department;
//
//    // Redirect from "/doctors" to list
//    @GetMapping("")
//    public String redirectToDoctorList() {
//        return "redirect:/doctors/list";
//    }
//
//    // Show doctor form
//    @GetMapping("/add")
//    public String showForm(Model model) {
//        model.addAttribute("doctorDTO", new DoctorDTO());
//        model.addAttribute("departments", deptRepo.findAll());
//        return "doctor-form";
//    }
//
//    // Save doctor
//    @PostMapping("/save")
//    public String saveDoctor(@ModelAttribute DoctorDTO dto) {
//        Doctor doctor = new Doctor();
//        doctor.setName(dto.getName());
//        doctor.setSpecialization(dto.getSpecialization());
//
//        Department dept =deptRepo.findById((long) dto.getDepartmentId().intValue())
//
//                .orElseThrow(() -> new RuntimeException("Invalid department ID"));
//        doctor.setDepartment(dept);
//
//        doctorRepo.save(doctor);
//        return "redirect:/doctors/list";
//    }
// 
//    // List all doctors
//    @GetMapping("/list")
//    public String listDoctors(Model model) {
//        model.addAttribute("doctors", doctorRepo.findAll());
//        return "doctor-list";
// }
//    }

