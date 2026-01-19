-- Rune AI 应用框架 - 数据库DDL脚本
-- 数据库: rune
-- 创建时间: 2024-01

-- ==================== 系统管理模块 ====================

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '手机号',
    nickname VARCHAR(50) COMMENT '昵称',
    avatar VARCHAR(500) COMMENT '头像URL',
    status TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    remark VARCHAR(500) COMMENT '备注',
    create_by BIGINT COMMENT '创建人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by BIGINT COMMENT '更新人ID',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_username (username),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '用户表';

-- 工作空间表
CREATE TABLE IF NOT EXISTS sys_workspace (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(100) NOT NULL COMMENT '工作空间名称',
    code VARCHAR(50) NOT NULL UNIQUE COMMENT '工作空间编码',
    description VARCHAR(500) COMMENT '描述',
    status TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    create_by BIGINT COMMENT '创建人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_code (code),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '工作空间表';

-- 工作空间成员表
CREATE TABLE IF NOT EXISTS sys_workspace_member (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    workspace_id BIGINT NOT NULL COMMENT '工作空间ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role VARCHAR(20) NOT NULL DEFAULT 'USER' COMMENT '角色: ADMIN-管理员 USER-普通成员',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_workspace_user (workspace_id, user_id),
    INDEX idx_workspace_id (workspace_id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '工作空间成员表';

-- ==================== AI核心模块 ====================

-- 模型配置表
CREATE TABLE IF NOT EXISTS ai_model (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(100) NOT NULL COMMENT '模型名称',
    provider VARCHAR(50) NOT NULL COMMENT '提供商: openai/azure/other',
    model_type VARCHAR(20) NOT NULL COMMENT '类型: LLM-大语言模型 EMBEDDING-向量模型 RERANK-重排序模型',
    model_id VARCHAR(100) NOT NULL COMMENT '模型ID',
    api_key VARCHAR(500) NOT NULL COMMENT 'API Key',
    base_url VARCHAR(500) COMMENT 'API Base URL',
    extra_params JSON COMMENT '额外参数',
    status TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    is_default TINYINT DEFAULT 0 COMMENT '是否默认: 1-是 0-否',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_model_type (model_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '模型配置表';

-- 应用表
CREATE TABLE IF NOT EXISTS ai_app (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    workspace_id BIGINT NOT NULL COMMENT '工作空间ID',
    name VARCHAR(100) NOT NULL COMMENT '应用名称',
    description VARCHAR(500) COMMENT '描述',
    app_type VARCHAR(20) NOT NULL DEFAULT 'SIMPLE' COMMENT '类型: SIMPLE-简单应用 KNOWLEDGE-知识库应用',
    prompt_template TEXT COMMENT '提示词模板',
    model_id BIGINT COMMENT '模型ID',
    model_params JSON COMMENT '模型参数',
    status TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    create_by BIGINT COMMENT '创建人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_workspace_id (workspace_id),
    INDEX idx_app_type (app_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '应用表';

-- 应用-知识库关联表
CREATE TABLE IF NOT EXISTS ai_app_knowledge (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    app_id BIGINT NOT NULL COMMENT '应用ID',
    knowledge_id BIGINT NOT NULL COMMENT '知识库ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_app_knowledge (app_id, knowledge_id),
    INDEX idx_app_id (app_id),
    INDEX idx_knowledge_id (knowledge_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '应用知识库关联表';

-- 知识库表
CREATE TABLE IF NOT EXISTS ai_knowledge (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    workspace_id BIGINT NOT NULL COMMENT '工作空间ID',
    name VARCHAR(100) NOT NULL COMMENT '知识库名称',
    description VARCHAR(500) COMMENT '描述',
    embedding_model_id BIGINT COMMENT '向量模型ID',
    chunk_size INT DEFAULT 500 COMMENT '分段大小',
    chunk_overlap INT DEFAULT 50 COMMENT '分段重叠',
    status TINYINT DEFAULT 0 COMMENT '状态: 0-待处理 1-处理中 2-就绪',
    document_count INT DEFAULT 0 COMMENT '文档数量',
    create_by BIGINT COMMENT '创建人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_workspace_id (workspace_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '知识库表';

-- 文档表
CREATE TABLE IF NOT EXISTS ai_knowledge_document (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    knowledge_id BIGINT NOT NULL COMMENT '知识库ID',
    name VARCHAR(200) NOT NULL COMMENT '文档名称',
    file_path VARCHAR(500) COMMENT '文件路径',
    file_type VARCHAR(20) COMMENT '文件类型',
    file_size BIGINT COMMENT '文件大小',
    status TINYINT DEFAULT 0 COMMENT '状态: 0-待处理 1-处理中 2-完成 3-失败',
    chunk_count INT DEFAULT 0 COMMENT '分段数',
    vector_ids TEXT COMMENT '向量ID列表',
    error_msg VARCHAR(500) COMMENT '错误信息',
    create_by BIGINT COMMENT '创建人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_knowledge_id (knowledge_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '知识库文档表';

-- 文档分段表
CREATE TABLE IF NOT EXISTS ai_knowledge_chunk (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    document_id BIGINT NOT NULL COMMENT '文档ID',
    knowledge_id BIGINT NOT NULL COMMENT '知识库ID',
    content TEXT NOT NULL COMMENT '分段内容',
    token_count INT DEFAULT 0 COMMENT 'Token数',
    vector_id VARCHAR(100) COMMENT '向量ID',
    metadata JSON COMMENT '元数据',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_document_id (document_id),
    INDEX idx_knowledge_id (knowledge_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '文档分段表';

-- 提示词模板表
CREATE TABLE IF NOT EXISTS ai_prompt_template (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    workspace_id BIGINT NOT NULL COMMENT '工作空间ID',
    name VARCHAR(100) NOT NULL COMMENT '模板名称',
    category VARCHAR(50) COMMENT '分类',
    content TEXT NOT NULL COMMENT '模板内容',
    variables JSON COMMENT '变量定义: [{"name": "var1", "label": "变量1", "type": "text"}]',
    description VARCHAR(500) COMMENT '描述',
    create_by BIGINT COMMENT '创建人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_workspace_id (workspace_id),
    INDEX idx_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '提示词模板表';

-- 对话表
CREATE TABLE IF NOT EXISTS ai_conversation (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    workspace_id BIGINT NOT NULL COMMENT '工作空间ID',
    app_id BIGINT COMMENT '应用ID',
    title VARCHAR(200) COMMENT '对话标题',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标识: 0-未删除 1-已删除',
    INDEX idx_workspace_id (workspace_id),
    INDEX idx_app_id (app_id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '对话表';

-- 消息表
CREATE TABLE IF NOT EXISTS ai_message (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    conversation_id BIGINT NOT NULL COMMENT '对话ID',
    role VARCHAR(20) NOT NULL COMMENT '角色: USER-用户 ASSISTANT-助手',
    content TEXT NOT NULL COMMENT '消息内容',
    tokens INT DEFAULT 0 COMMENT 'Token数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_conversation_id (conversation_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '消息表';

-- ==================== 嵌入式模块 ====================

-- 嵌入式应用表
CREATE TABLE IF NOT EXISTS embed_app (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(100) NOT NULL COMMENT '应用名称',
    description VARCHAR(500) COMMENT '描述',
    embed_type VARCHAR(20) NOT NULL DEFAULT 'ASSISTANT' COMMENT '嵌入类型: ASSISTANT-小助手 PAGE-页面嵌入',
    app_id BIGINT COMMENT '关联的AI应用ID',
    workspace_id BIGINT COMMENT '关联的工作空间ID',
    config JSON COMMENT '配置: {"allowedDomains": ["domain1"], "showHeader": true, "theme": "light"}',
    status TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    INDEX idx_embed_type (embed_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '嵌入式应用表';

-- ==================== 统计模块（可选）====================

-- Token使用记录表
CREATE TABLE IF NOT EXISTS ai_token_log (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    workspace_id BIGINT COMMENT '工作空间ID',
    app_id BIGINT COMMENT '应用ID',
    conversation_id BIGINT COMMENT '对话ID',
    model_id BIGINT COMMENT '模型ID',
    prompt_tokens INT DEFAULT 0 COMMENT '提示词Token',
    completion_tokens INT DEFAULT 0 COMMENT '回答Token',
    total_tokens INT DEFAULT 0 COMMENT '总Token',
    cost DECIMAL(10, 4) COMMENT '费用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_workspace_id (workspace_id),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT 'Token使用记录表';

-- 用户Token配额表
CREATE TABLE IF NOT EXISTS ai_user_quota (
    user_id BIGINT PRIMARY KEY COMMENT '用户ID',
    monthly_quota BIGINT DEFAULT 100000 COMMENT '月度配额',
    used_quota BIGINT DEFAULT 0 COMMENT '已使用',
    reset_date DATE COMMENT '重置日期',
    update_time DATETIME COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT '用户Token配额表';

-- ==================== 初始化数据 ====================

-- 初始化超级管理员用户 (用户名: admin, 密码: admin123)
INSERT INTO sys_user (id, username, password, email, nickname, status, create_by)
VALUES (1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'admin@rune.com', '超级管理员', 1, 1)
ON DUPLICATE KEY UPDATE nickname = '超级管理员';

-- 初始化默认工作空间
INSERT INTO sys_workspace (id, name, code, description, create_by)
VALUES (1, '默认工作空间', 'default', '系统默认工作空间', 1)
ON DUPLICATE KEY UPDATE name = '默认工作空间';

-- 将管理员加入默认工作空间
INSERT INTO sys_workspace_member (workspace_id, user_id, role)
VALUES (1, 1, 'ADMIN')
ON DUPLICATE KEY UPDATE role = 'ADMIN';

