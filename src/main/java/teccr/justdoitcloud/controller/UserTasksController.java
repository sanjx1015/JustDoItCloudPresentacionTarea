package teccr.justdoitcloud.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import teccr.justdoitcloud.data.Task;
import teccr.justdoitcloud.data.User;
import java.time.LocalDateTime;

@Slf4j
@Controller
@RequestMapping("/user/tasks")
@SessionAttributes("user")
public class UserTasksController {

    // new UserTaskController(); -> x0956
    // UserTaskController controller = new UserTaskController(); -> x0879
    // UserTaskController controller2 = controller;
    // controller = null;
    // Puedo limpiar x0879? No, por que controller2 sigue apuntando al mismo objeto en memoria.

    // La Clase del objeto en x0879 es UserTaskController
    // El Tipo de la variable controller es UserTaskController


    @ModelAttribute(name = "user")
    public User user() {
        User usr =  new User("christine", "Christine McVie", "christine@fm.com", User.Type.ADMIN);
        // Add a few sample tasks
        Task task = new Task("Comprar Leche", LocalDateTime.now(), null, Task.Status.DONE);
        usr.addTask(task);

        task = new Task("Reparacion de sistema de frenos del carro", LocalDateTime.now(),
                LocalDateTime.now().plusDays(3).toLocalDate(), Task.Status.INPROGRESS);
        usr.addTask(task);

        LocalDateTime limiteTarea = LocalDateTime.of(2026,10,20,18,00);

        task =  new Task("Regar las matas", limiteTarea, limiteTarea.toLocalDate(), Task.Status.INPROGRESS);
        usr.addTask(task);

        task = new Task("Recoger notas", LocalDateTime.now(), LocalDateTime.now().plusDays(5).toLocalDate(), Task.Status.PENDING);
        usr.addTask(task);
        

        return usr;
    }


    @GetMapping //sin argumento significa: /user/taks
    public String showUserTasks(Model model) {
        model.addAttribute("newTask", new Task("", LocalDateTime.now(), null, Task.Status.INPROGRESS));
        return "usertasks";
    }

    @GetMapping("/report") //este nuevo metodo solo debe mapear lo que le falta al anterior
    public String showUserTasksReport (){
        return "usertasksReport";
    }



    @PostMapping
    public String addTask(@Valid @ModelAttribute(name = "newTask") Task newTask,
                          Errors errors,
                          @ModelAttribute("user") User user) {
        log.info("Adding task: " + newTask);
        if (errors.hasErrors()) {
            return "usertasks";
        }

        user.addTask(newTask);
        return "redirect:/user/tasks";
    }
}
