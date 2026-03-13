<template>
  <div class="app-container">
    <!-- 欢迎语 -->
    <el-row :gutter="20">
      <el-col :span="24">
        <div class="welcome-card">
          <h1>欢迎使用鹤星知识资产管理系统</h1>
          <p>本系统旨在为企业提供统一的知识资产存储、分类、检索和共享平台，解决文档分散、查找困难、权限混乱等问题。</p>
        </div>
      </el-col>
    </el-row>

    <!-- 数据统计卡片 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon">📄</div>
          <div class="stat-content">
            <div class="stat-value">128</div>
            <div class="stat-label">文档总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon">📁</div>
          <div class="stat-content">
            <div class="stat-value">15</div>
            <div class="stat-label">分类数量</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon">👥</div>
          <div class="stat-content">
            <div class="stat-value">32</div>
            <div class="stat-label">注册用户</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-icon">⬇️</div>
          <div class="stat-content">
            <div class="stat-value">1,024</div>
            <div class="stat-label">总下载次数</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 功能模块介绍 -->
    <el-row :gutter="20" style="margin-top: 30px;">
      <el-col :span="24">
        <h2>系统主要功能</h2>
      </el-col>
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover">
          <h3>📂 多级分类树</h3>
          <p>支持无限级分类，灵活配置知识资产目录，方便按层级浏览和管理文档。</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover">
          <h3>🔍 多维检索</h3>
          <p>支持按关键词、分类、标签、上传时间等多种条件组合查询，快速定位目标文档。</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover">
          <h3>📎 文件预览与下载</h3>
          <p>在线预览常见格式文件（PDF、图片等），并提供安全下载权限控制。</p>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover">
          <h3>🔐 权限管理</h3>
          <p>基于角色的访问控制，管理员可配置不同用户对分类和文档的访问权限。</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover">
          <h3>⭐ 收藏与评论</h3>
          <p>用户可收藏常用文档，并对文档进行评论和评分，促进知识交流。</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="feature-card" shadow="hover">
          <h3>📊 数据统计看板</h3>
          <p>直观展示系统资源情况，包括文档数量、分类统计、热门下载等。</p>
        </el-card>
      </el-col>
    </el-row>

    <!-- 最近上传 -->
    <el-row :gutter="20" style="margin-top: 30px;">
      <el-col :span="24">
        <h2>最近上传</h2>
        <el-table :data="recentDocs" style="width: 100%">
          <el-table-column prop="name" label="文档名称" width="200"></el-table-column>
          <el-table-column prop="category" label="所属分类" width="120"></el-table-column>
          <el-table-column prop="uploader" label="上传人" width="120"></el-table-column>
          <el-table-column prop="uploadTime" label="上传时间" width="180"></el-table-column>
          <el-table-column label="操作">
            <template>
              <el-button type="text">预览</el-button>
              <el-button type="text">下载</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: "Dashboard",
  data() {
    return {
      recentDocs: [
        { name: "产品A结构图.pdf", category: "机械图纸", uploader: "张三", uploadTime: "2026-03-13 10:30" },
        { name: "加工工艺卡.docx", category: "工艺文件", uploader: "李四", uploadTime: "2026-03-12 15:20" },
        { name: "电气原理图.dwg", category: "电气图纸", uploader: "王五", uploadTime: "2026-03-11 09:15" },
        { name: "质量检验标准.pdf", category: "质量标准", uploader: "赵六", uploadTime: "2026-03-10 14:00" }
      ]
    };
  }
};
</script>

<style scoped>
.welcome-card {
  background-color: #f0f9ff;
  border-radius: 8px;
  padding: 20px;
  text-align: center;
}
.welcome-card h1 {
  margin-top: 0;
  color: #2c3e50;
}
.welcome-card p {
  color: #5a6a7e;
  font-size: 16px;
}
.stat-card {
  display: flex;
  align-items: center;
  padding: 10px;
}
.stat-icon {
  font-size: 40px;
  margin-right: 15px;
}
.stat-content {
  flex: 1;
}
.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #409EFF;
}
.stat-label {
  font-size: 14px;
  color: #909399;
}
.feature-card {
  height: 180px;
}
.feature-card h3 {
  margin-top: 0;
  color: #2c3e50;
}
.feature-card p {
  color: #5a6a7e;
  font-size: 14px;
}
</style>