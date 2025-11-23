package com.example.DemoSpringDimaProject.service;

import com.example.DemoSpringDimaProject.model.UserModel;
import com.example.DemoSpringDimaProject.repository.TestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestService {

    @Autowired
    private TestRepository testRepository;

    public String userSave(String name, int age) {
        testRepository.save(
                new UserModel(name, age)
        );
        return "success";
    }

    public String buildStringWithName(String name) {
        return "Hello, " + name + " - 777";
    }

    public String getNames() {
        String names = "";

        List<UserModel> all = testRepository.findAll();

        for (UserModel userModel : all) {
            names += userModel.getName() + ",\n";
        }
        return names;
    }

    public String getNameById(Long id) {
        return testRepository.findById(id).get().getName();
    }

}
