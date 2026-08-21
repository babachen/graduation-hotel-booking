package com.example.demo.controller;
import com.example.common.Result;
import org.springframework.web.bind.annotation.*;
import java.util.*;
/** Showcase API excerpt for 酒店预订与客房管理系统. */
@RestController
@RequestMapping("/api/demo")
public class DemoController {
  @GetMapping("/items")
  public Result<?> items(@RequestParam(defaultValue="1") int page){
    return Result.success(Map.of("page", page, "items", List.of(Map.of("id",1,"title","sample"))));
  }
}
