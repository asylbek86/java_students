package com.ecolife.blog.controllers;


import com.ecolife.blog.models.Post;
import com.ecolife.blog.repo.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Optional;

@Controller
public class BlogController {


    @Autowired
    private PostRepository postRepository;


    @GetMapping("/blog")
    public String blogMain(Model model) {
        Iterable<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        return "blog-main";
    }

    @GetMapping("/blog/add")
    public String blogAdd(Model model) {
        return "blog-add";
    }

    @PostMapping("/blog/add")
    public String blogPostAdd(@RequestParam String name, @RequestParam String surname, @RequestParam String citizenship, @RequestParam String email, @RequestParam String passport, @RequestParam String fullText, @RequestParam String comment, @RequestParam String phone, Model model) {
        Post post = new Post(name, surname, citizenship, email, passport, fullText, comment, phone);
        postRepository.save(post);
        return "redirect:/blog";
    }


    @GetMapping("/blog/{id}")
    public String blogDetails(@PathVariable(value = "id") long id, Model model) {

        if(!postRepository.existsById(id)) {
            return "redirect:/blog";
        }


        Optional<Post> post = postRepository.findById(id);
        ArrayList<Post> res = new ArrayList<>();
        post.ifPresent(res::add);
        model.addAttribute("posts", res);
        return "blog-details";
    }


    @GetMapping("/blog/{id}/edit")
    public String blogEdit(@PathVariable(value = "id") long id, Model model) {

        if(!postRepository.existsById(id)) {
            return "redirect:/blog";
        }


        Optional<Post> post = postRepository.findById(id);
        ArrayList<Post> res = new ArrayList<>();
        post.ifPresent(res::add);
        model.addAttribute("posts", res);
        return "blog-edit";
    }


    @PostMapping("/blog/{id}/edit")
    public String blogPostUpdate(@PathVariable(value = "id") long id, @RequestParam String name, @RequestParam String surname, @RequestParam String citizenship, @RequestParam String email, @RequestParam String passport, @RequestParam String fullText, @RequestParam String comment, @RequestParam String phone, Model model) {
        Post post = postRepository.findById(id).orElseThrow();
        post.setName(name);
        post.setSurname(surname);
        post.setCitizenship(citizenship);
        post.setEmail(email);
        post.setPassport(passport);
        post.setFullText(fullText);
        post.setComment(comment);
        post.setPhone(phone);
        postRepository.save(post);

        return "redirect:/blog";
    }


    @PostMapping("/blog/{id}/remove")
    public String blogPostDelete(@PathVariable(value = "id") long id, Model model) {
        Post post = postRepository.findById(id).orElseThrow();
        postRepository.delete(post);

        return "redirect:/blog";
    }


}
