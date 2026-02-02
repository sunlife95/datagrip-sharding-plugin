package com.example.datagripsharding;

import com.intellij.database.psi.DbPsiUtil;
import com.intellij.psi.PsiElement;
import com.intellij.psi.sql.SqlFile;
import com.intellij.psi.sql.SqlSelectStatement;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Simple SQL parser for sharding plugin
 * This is a basic implementation - in production you'd want to use proper PSI traversal
 */
public class SqlParser {
    
    /**
     * Extract table name from simple SELECT statements
     */
    public static String extractTableName(String sql) {
        // Basic regex for table extraction (simplified)
        Pattern pattern = Pattern.compile("FROM\\s+([\\w\\.]+)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(sql);
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        return null;
    }
    
    /**
     * Check if SQL contains sharding conditions
     */
    public static boolean hasShardingCondition(String sql, String shardingColumn) {
        return sql.toLowerCase().contains(shardingColumn.toLowerCase());
    }
}