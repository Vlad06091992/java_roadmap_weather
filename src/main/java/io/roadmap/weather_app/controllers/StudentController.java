package io.roadmap.weather_app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Arrays;
import java.util.List;

@Controller
public class StudentController {

    @GetMapping("/students")
    public String getStudents(Model model) {
        // Создаем список студентов
        List<String> students = Arrays.asList("Иван Иванов", "Мария Петрова", "Алексей Сидоров");

        // Добавляем список в модель
        model.addAttribute("students", students);

        // Возвращаем имя шаблона (students.html)
        return "students";
    }
}