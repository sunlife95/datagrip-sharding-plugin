package com.example.datagripsharding;

import com.intellij.openapi.components.ServiceManager;
import com.intellij.openapi.project.Project;
import com.intellij.util.xmlb.XmlSerializerUtil;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * 分表配置管理器
 */
public class ShardingConfigManager {
    private final Project project;
    private ShardingConfig config;

    public ShardingConfigManager(Project project) {
        this.project = project;
        this.config = loadConfig();
    }

    public static ShardingConfigManager getInstance(Project project) {
        return ServiceManager.getService(project, ShardingConfigManager.class);
    }

    private ShardingConfig loadConfig() {
        // 从项目配置文件加载分表配置
        // 这里可以实现从 .datagrip-sharding.json 文件加载
        ShardingConfig config = new ShardingConfig();
        config.setShardingRules(new ArrayList<>());
        return config;
    }

    public ShardingConfig getConfig() {
        return config;
    }

    public void saveConfig(ShardingConfig config) {
        this.config = config;
        // 保存配置到文件
    }

    public List<String> getShardedTableNames(String baseTableName) {
        List<String> result = new ArrayList<>();
        for (ShardingRule rule : config.getShardingRules()) {
            if (rule.getBaseTable().equals(baseTableName)) {
                // 根据规则生成分表名称
                for (int i = 0; i < rule.getShardCount(); i++) {
                    String shardName = rule.getNamingPattern()
                            .replace("{table}", baseTableName)
                            .replace("{index}", String.valueOf(i));
                    result.add(shardName);
                }
            }
        }
        return result;
    }
}