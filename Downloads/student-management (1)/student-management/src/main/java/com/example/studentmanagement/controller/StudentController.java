package com.example.studentmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.studentmanagement.entity.Admission;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.repository.AdmissionRepository;
import com.example.studentmanagement.repository.CourseRepository;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private AdmissionRepository admissionRepository;

    @Autowired
    private CourseRepository courseRepository;


    // 1. STUDENT & ADMISSION
       @GetMapping("/students/modules")
    public String showStudentFeatures(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "student-modules"; 
    }

    @GetMapping("/students/personal")
    public String showPersonalDetails(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "student-list"; 
    }

    @GetMapping("/students/add")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute Student student) {
        studentRepository.save(student);
        return "redirect:/?success";
    }

    @GetMapping("/admission/modules")
    public String showAdmissionModules() { 
        return "admission-modules"; 
    }

    @GetMapping("/admission/form")
    public String showAdmissionForm(Model model) {
        model.addAttribute("admission", new Admission());
        return "new-admission"; 
    }

    // 2. ADMISSION MANAGEMENT (Fixed Paths)
   
    @GetMapping("/admission/modules")
    public String showAdmissionModules() { 
        return "admission-modules"; 
    }

    // 1. Online Admission Form
    @GetMapping("/admission/form")
    public String showAdmissionForm(Model model) {
        model.addAttribute("admission", new Admission());
        return "new-admission"; 
    }

    // 2. Document Verification
    @GetMapping("/admission/documents")
    public String documentVerification() { 
        return "admission-documents"; 
    }

    // 3. Entrance Exam
    @GetMapping("/admission/entrance")
    public String entranceExam() { 
        return "admission-entrance"; 
    }

    // 4. Merit List
    @GetMapping("/admission/merit-list")
    public String meritList() { 
        return "admission-merit-list"; 
    }

    // 5. Status Tracking
    @GetMapping("/admission/status")
    public String admissionStatus() { 
        return "admission-status"; 
    }

   
    // 2. ACADEMIC MODULES

    @GetMapping("/academic/modules")
    public String academicMod() { 
        return "academic-modules"; 
    }

    @GetMapping("/academic/courses")
    public String showCourseManagement(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "academic-page";
    }

    @GetMapping("/academic/semester")
    public String semesterManagement() {
        return "academic-semester"; 
    }

    @GetMapping("/academic/syllabus")
    public String syllabusUpload() {
        return "academic-syllabus"; 
    }

    @GetMapping("/academic/timetable")
    public String showTimetable() { 
        return "timetable-generation"; 
    }

    @GetMapping("/academic/assignments")
    public String assignmentManagement() {
        return "academic-assignments"; 
    }

    
    // 3. EXAMINATION MODULES

    @GetMapping("/exam/modules")
    public String showExamModules() { 
        return "exam-modules"; 
    }

    @GetMapping("/exam/scheduling")
    public String examScheduling() { 
        return "exam-scheduling"; 
    }

    @GetMapping("/exam/management")
    public String examManagement() { 
        return "exam-management"; 
    }

    @GetMapping("/exam/marks-entry")
    public String marksEntry(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "marks-entry"; 
    }

    @GetMapping("/exam/result-gen")
    public String resultGeneration() { 
        return "result-generation"; 
    }

    @GetMapping("/exam/report-card")
    public String reportCard() { 
        return "report-card-download"; 
    }

    @GetMapping("/exam/gpa-calc")
    public String gpaCalculation() { 
        return "gpa-calculation"; 
    }

    
    // 4. LIBRARY MODULES
   
    @GetMapping("/library/modules")
    public String libraryMod() { 
        return "library-modules"; 
    }

    @GetMapping("/library/inventory")
    public String bookInventory() { 
        return "library-inventory"; 
    }

    @GetMapping("/library/issue-return")
    public String issueReturn() { 
        return "library-issue-return"; 
    }

    @GetMapping("/library/fine")
    public String fineCalculation() { 
        return "library-fine"; 
    }

    @GetMapping("/library/search")
    public String bookSearch() { 
        return "library-search"; 
    }


    // 5. PERFORMANCE & ANALYTICS
 
    @GetMapping("/analytics/modules")
    public String showAnalyticsModules() { 
        return "analytics-modules"; 
    }

    @GetMapping("/analytics/tracking")
    public String performanceTracking() { 
        return "performance-tracking"; 
    }

    @GetMapping("/analytics/reports")
    public String progressReports(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "progress-reports"; 
    }

    @GetMapping("/analytics/attendance")
    public String attendanceAnalysis() { 
        return "attendance-analysis"; 
    }

    @GetMapping("/analytics/subject")
    public String subjectPerformance() { 
        return "subject-performance"; 
    }

    @GetMapping("/analytics/dashboard")
    public String dataVisualization() { 
        return "data-visualization"; 
    }

   
    // 6. COMMUNICATION MODULES
   
    @GetMapping("/comm/modules")
    public String showCommModules() { 
        return "comm-modules"; 
    }

    @GetMapping("/comm/notifications")
    public String showNotifications() { 
        return "comm-notifications"; 
    }

    @GetMapping("/comm/announcements")
    public String showAnnouncements() { 
        return "comm-announcements"; 
    }

    @GetMapping("/comm/pt-portal")
    public String showPTPortal() { 
        return "comm-pt-portal"; 
    }

    @GetMapping("/comm/events")
    public String showEvents() { 
        return "comm-events"; 
    }

   
    // 7. FEE MANAGEMENT
  
    @GetMapping("/fee/modules")
    public String feeMod() { 
        return "fee-modules"; 
    }

    @GetMapping("/fee/structure")
    public String feeStructure() { 
        return "fee-structure"; 
    }

    @GetMapping("/fee/payment")
    public String feePayment() { 
        return "fee-payment"; 
    }

    @GetMapping("/fee/history")
    public String feeHistory() { 
        return "fee-history"; 
    }
}