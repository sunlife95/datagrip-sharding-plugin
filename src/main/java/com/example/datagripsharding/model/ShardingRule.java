package com.example.datagripsharding.model;

import java.util.List;

/**
 * 分表规则配置模型
 */
public class ShardingRule {
    private String tableName;           // 原始表名
    private String shardPattern;        // 分表模式，如 "user_{0000-9999}" 或 "order_2023{01-12}"
    private String shardingColumn;      // 分片列名
    private ShardingStrategy strategy;  // 分片策略
    
    public enum ShardingStrategy {
        RANGE,          // 范围分片
        HASH,           // 哈希分片  
        TIME,           // 时间分片
        CUSTOM          // 自定义分片
    }
    
    // Getters and Setters
    public String getTableName() { return tableName; }
    public void setTableName(String tableName) { this.tableName = tableName; }
    
    public String getShardPattern() { return shardPattern; }
    public void setShardPattern(String shardPattern) { this.shardPattern = shardPattern; }
    
    public String getShardingColumn() { return shardingColumn; }
    public void setShardingColumn(String shardingColumn) { this.shardingColumn = shardingColumn; }
    
    public ShardingStrategy getStrategy() { return strategy; }
    public void setStrategy(ShardingStrategy strategy) { this.strategy = strategy; }
}