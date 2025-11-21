package com.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.serviceImpl.BooleanSearchServiceImpl;

@RestController
@RequestMapping("/api/boolean")
public class BooleanSearchController {

    @Autowired
    private BooleanSearchServiceImpl serviceImpl;

    @GetMapping("/single/search")
    public List<Map<String,Object>> search(@RequestParam String query,
                                                                                @RequestParam String table) throws Exception {
        return serviceImpl.search(query, table);
    }
    
    @GetMapping("/search")
    public ResponseEntity<?> searchMultipleTables(@RequestParam String query,
    		                                                                                   @RequestParam String tables) throws Exception{
    	return  ResponseEntity.ok(serviceImpl.searchMultipleTables(query, tables));
    }
    
    @GetMapping("/searchAll")
    public ResponseEntity<?> searchAll(@RequestParam String query) throws Exception{
    	return ResponseEntity.ok(serviceImpl.searchAllTables(query));
    }
}











