package com.example.datagripsharding.ui;

import com.example.datagripsharding.model.ShardingRule;
import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.options.ConfigurationException;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.List;

/**
 * 分表配置界面
 */
public class ShardingConfigPanel implements Configurable {
    private JPanel mainPanel;
    private JTextField tableNameField;
    private JComboBox<String> strategyComboBox;
    private JTextField shardCountField;
    private JTextField prefixField;
    
    @Nls(capitalization = Nls.Capitalization.Title)
    @Override
    public String getDisplayName() {
        return "分表配置";
    }

    @Nullable
    @Override
    public JComponent createComponent() {
        strategyComboBox.addItem("按ID范围");
        strategyComboBox.addItem("按时间");
        strategyComboBox.addItem("按哈希");
        return mainPanel;
    }

    @Override
    public boolean isModified() {
        // 检查配置是否已修改
        return false;
    }

    @Override
    public void apply() throws ConfigurationException {
        // 保存配置
    }

    @Override
    public void reset() {
        // 重置配置
    }
}