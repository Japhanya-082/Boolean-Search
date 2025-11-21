package com.example.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.parser.Node;

@Repository
public class BooleanSearchRepository {

    private final JdbcTemplate jdbcTemplate;

    public BooleanSearchRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    /**
     * Resolve table with correct schema
     * Example:
     *   vendor_info        → public.vendor_info
     *   manual_invoices    → invoice.manual_invoices
     */
    private String resolveSchemaTable(String table) {
    	String sql = """
    			SELECT table_schema || '.' || table_name
    			FROM information_schema.tables
    			WHERE table_name=?
    			""";
    	List<String> result = jdbcTemplate.queryForList(sql, String.class , table);
    	
    	if(result.isEmpty()) {
    		throw new IllegalArgumentException("table is not found in any schema:" + table);
    	}
    	return result.get(0);
    }
    
    /**
     // Search inside one table
     */
    public List<Map<String, Object>> filterRows(String table, Node expression) {

    	String schemaTable = resolveSchemaTable(table);
        // Step 1: fetch all rows
        List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT * FROM " + schemaTable);

        List<Map<String, Object>> result = new ArrayList<>();

        // Step 2: Evaluate using nested loops
        for (Map<String, Object> row : rows) {
            if (evaluateRow(row, expression)) {
                result.add(row);
            }
        }
        return result;
    }

    /**
     * Reuses your existing AST boolean evaluation logic
     */
    private boolean evaluateRow(Map<String, Object> row, Node node) {
        return node.evaluate(field -> {

            for (String key : row.keySet()) {

                Object value = row.get(key);

                if (value != null &&
                        value.toString().toLowerCase().contains(field.toLowerCase())) {
                    return true;
                }
            }
            return false;
        });
    }
    
    /**
     * get all tables automatically
      */    
    
    public List<String> getAllTables(){
    	String sql = """
    	        SELECT table_name 
    	        FROM information_schema.tables
    	        WHERE table_schema NOT IN ('pg_catalog', 'information_schema')
    	    """;
           return jdbcTemplate.queryForList(sql , String.class);
    }
}












