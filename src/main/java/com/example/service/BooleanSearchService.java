package com.example.service;

import java.util.List;
import java.util.Map;

public interface BooleanSearchService {

	 public List<Map<String, Object>> search(String query, String tableName) throws Exception ;
	 
	//MultipleTables
	public Map<String, List<Map<String, Object>>> searchMultipleTables(String query, String tablesCSV);
	 
	 public Map<String, List<Map<String, Object>>> searchAllTables(String query);
}
