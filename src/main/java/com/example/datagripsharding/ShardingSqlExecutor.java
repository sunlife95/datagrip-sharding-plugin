package com.example.datagripsharding;

import com.intellij.database.execution.DatabaseStatementExecution;
import com.intellij.database.model.DasTable;
import com.intellij.openapi.project.Project;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * 分表SQL执行器
 * 负责拦截原始SQL，根据分表配置生成多表查询并执行
 */
public class ShardingSqlExecutor {
    
    private final Project project;
    private final ShardingConfig config;
    
    public ShardingSqlExecutor(Project project) {
        this.project = project;
        this.config = ShardingConfig.getInstance(project);
    }
    
    /**
     * 处理原始SQL并执行分表查询
     */
    public void executeShardedSql(@NotNull String originalSql, @NotNull PsiFile file) {
        // 1. 解析原始SQL
        SqlStatement parsedSql = SqlParser.parse(originalSql);
        
        // 2. 检查是否需要分表处理
        if (!shouldApplySharding(parsedSql)) {
            // 直接执行原SQL
            DatabaseStatementExecution.execute(project, file, originalSql);
            return;
        }
        
        // 3. 获取分表信息
        List<String> shardedTables = getShardedTableNames(parsedSql);
        
        // 4. 生成分表SQL列表
        List<String> shardedSqls = generateShardedSqls(parsedSql, shardedTables);
        
        // 5. 执行所有分表SQL并合并结果
        executeAndMergeResults(shardedSqls, file);
    }
    
    private boolean shouldApplySharding(SqlStatement sql) {
        // 检查SQL中的表是否在分表配置中
        return config.hasShardingRuleForTables(sql.getReferencedTables());
    }
    
    private List<String> getShardedTableNames(SqlStatement sql) {
        // 根据分表规则和查询条件确定需要查询的分表
        return config.resolveShardedTables(sql);
    }
    
    private List<String> generateShardedSqls(SqlStatement originalSql, List<String> tableNames) {
        // 为每个分表生成对应的SQL
        return tableNames.stream()
                .map(tableName -> originalSql.replaceTableName(tableName))
                .collect(Collectors.toList());
    }
    
    private void executeAndMergeResults(List<String> sqls, PsiFile file) {
        // 执行所有SQL并合并结果
        // 这里需要处理结果集的合并逻辑
    }
}