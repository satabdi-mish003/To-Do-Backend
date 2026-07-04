package com.example.ToDoApp.service;


import com.example.ToDoApp.repo.IToDoRepo;
import com.example.ToDoApp.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ToDoService {
    @Autowired
    IToDoRepo repo;
    public List<ToDo> getAllToDoItems() {
        ArrayList<ToDo> todoList = new ArrayList<>();
        repo.findAll().forEach(todo -> todoList.add(todo));

        return todoList;

    }
    public ToDo getToDoItemById(long id){
        return repo.findById(id).get();

    }
    public boolean updateStatus(Long id){
        ToDo toDo = getToDoItemById(id);
        toDo.setStatus("Completed");

        return saveOrUpdateToDoItems(toDo);

    }
    public boolean saveOrUpdateToDoItems(ToDo todo){

        ToDo updatedObj =repo.save(todo );
        if (updatedObj.getId() != null) {
            return true;
        }
        return false;

    }
    public void deleteToDoItem(Long id){
        repo.deleteById(id);

    }
}
