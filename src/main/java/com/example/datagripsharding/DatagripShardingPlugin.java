package com.example.datagripsharding;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.ServiceManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.startup.StartupActivity;
import org.jetbrains.annotations.NotNull;

public class DatagripShardingPlugin implements StartupActivity {
    @Override
    public void runActivity(@NotNull Project project) {
        // 插件启动时初始化
        ShardingConfigService configService = ServiceManager.getService(project, ShardingConfigService.class);
        ShardingExecutorService executorService = ServiceManager.getService(project, ShardingExecutorService.class);
        
        // 注册 SQL 执行拦截器
        executorService.registerShardingInterceptor();
    }
}