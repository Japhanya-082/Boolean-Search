package com.example.serviceImpl;


import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.BooleanSearchApplication;
import com.example.parser.BooleanQueryParser;
import com.example.parser.Node;
import com.example.repository.BooleanSearchRepository;
import com.example.service.BooleanSearchService;

@Service
public class BooleanSearchServiceImpl implements BooleanSearchService {

    private final BooleanSearchApplication booleanSearchApplication;

    @Autowired
    private BooleanSearchRepository repo;


    BooleanSearchServiceImpl(BooleanSearchApplication booleanSearchApplication) {
        this.booleanSearchApplication = booleanSearchApplication;
    }
    

    @Override
    public List<Map<String, Object>> search(String query, String tableName) throws Exception {

        // Parse boolean expression (AND/OR/NOT)
        Node root = BooleanQueryParser.parse(query);

        // Run nested-loop filtering
        return repo.filterRows(tableName, root);
    }

	@Override
	public Map<String, List<Map<String, Object>>> searchMultipleTables(String query, String tablesCSV) {
		Node expression = BooleanQueryParser.parse(query);
		
		String[] tables = tablesCSV.split(",");
		Map<String, List<Map<String, Object>>>  response = new LinkedHashMap();
		
		for(String table : tables) {
			table = table.trim();
			response.put(table, repo.filterRows(table, expression));
		}
		return response;
	}
    
    public Map<String, List<Map<String, Object>>> searchAllTables(String query){
    	Node expression = BooleanQueryParser.parse(query);
    	
    	List<String> tables = repo.getAllTables();
    	Map<String, List<Map<String, Object>>> response = new LinkedHashMap<>();
    	
    	for(String table : tables) {
    		try {
    			List<Map<String, Object>> result= repo.filterRows(table, expression);
    			if(!result.isEmpty()) {
    				response.put(table, result);
    			}
    		}catch(Exception e) {
    			
    		}
    	}
    	return response;
    }
}









