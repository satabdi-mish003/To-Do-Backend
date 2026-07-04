package com.example.ToDoApp.Controller;

import com.example.ToDoApp.ToDo;
import com.example.ToDoApp.service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ToDoController {
    @Autowired
    private ToDoService service;
    @GetMapping("/viewAllToDoItems")
    public List<ToDo> viewAllToDoItems() {
        return service.getAllToDoItems();
    }

    @PutMapping ("/updateToDoStatus/(id)")
    public boolean updateToDoStatus(@PathVariable Long id, @RequestBody ToDo toDo) {
        System.out.println("todo request" + toDo.getTitle());
       return service.updateStatus(id);
    }


    @PostMapping("/saveToDoItem")
    public boolean saveToDoItem(@RequestBody ToDo toDo ) {
        System.out.println("todo request " + toDo.getTitle() );
        return service.saveOrUpdateToDoItems(toDo);
    }



    @PostMapping("/editSaveToDoItem")
    public boolean editSaveToDoItem(@RequestBody ToDo toDo) {
        System.out.println("todo request " + toDo.getTitle() );
        return service.saveOrUpdateToDoItems(toDo);

    }

    @GetMapping("/deleteToDoItem/{id}")
    public void deleteToDoItem(@PathVariable Long id) {
        service.deleteToDoItem(id);
    }
}
