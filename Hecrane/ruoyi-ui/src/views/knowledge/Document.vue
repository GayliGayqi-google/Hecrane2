<template>
  <div class="app-container">
    <!-- 搜索+新增按钮 横向布局（解决顶部留白） -->
    <div class="search-bar" style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 10px;">
      <!-- 搜索表单 -->
      <el-form :inline="true" :model="queryParams" size="small">
        <el-form-item label="文档名称">
          <el-input v-model="queryParams.name" placeholder="请输入文档名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 新增按钮（移除错误的栅格，直接布局） -->
      <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAdd">新增</el-button>
    </div>

    <!-- 表格（优化列宽：移除固定width，改用min-width；fixed列适配） -->
    <el-table v-loading="loading" :data="documentList" border style="width: 100%;">
      <el-table-column label="文档名称" prop="name" min-width="180" show-overflow-tooltip />
      <el-table-column label="所属分类" prop="categoryName" min-width="100" />
      <el-table-column label="类型" prop="fileType" min-width="80" />
      <el-table-column label="大小" prop="fileSize" min-width="90" />
      <el-table-column label="上传人" prop="uploader" min-width="90" />
      <el-table-column label="上传时间" prop="uploadTime" min-width="140" />
      <el-table-column label="下载次数" prop="downloadCount" min-width="90" />
      <el-table-column label="操作" min-width="180" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" @click="handlePreview(scope.row)">预览</el-button>
          <el-button size="mini" type="text" @click="handleDownload(scope.row)">下载</el-button>
          <el-button size="mini" type="text" @click="handleEdit(scope.row)">修改</el-button>
          <el-button size="mini" type="text" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页（增加对齐样式，解决底部留白） -->
    <div class="pagination-container" style="margin-top: 10px; text-align: right;">
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </div>

    <!-- 新增/修改弹窗（无修改） -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="文档名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入文档名称" />
        </el-form-item>
        <el-form-item label="所属分类" prop="categoryName">
          <el-select v-model="form.categoryName" placeholder="请选择分类" clearable>
            <el-option label="机械图纸" value="机械图纸" />
            <el-option label="电气图纸" value="电气图纸" />
            <el-option label="工艺文件" value="工艺文件" />
            <el-option label="质量标准" value="质量标准" />
          </el-select>
        </el-form-item>
        <el-form-item label="文件">
          <el-upload
            class="upload-demo"
            action="#"
            :on-success="handleUploadSuccess"
            :before-upload="handleBeforeUpload"
            :show-file-list="false"
          >
            <el-button size="small" type="primary">点击上传</el-button>
            <div slot="tip" class="el-upload__tip">仅演示，不上传实际文件</div>
          </el-upload>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="cancel">取 消</el-button>
        <el-button type="primary" @click="submitForm">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Document',
  data() {
    return {
      // 表格数据
      documentList: [
        { id: 1, name: '产品A结构图.pdf', categoryName: '机械图纸', fileType: 'pdf', fileSize: '2.5 MB', uploader: '张三', uploadTime: '2026-03-13 10:30', downloadCount: 10, remark: '产品A的3D结构图' },
        { id: 2, name: '加工工艺卡.docx', categoryName: '工艺文件', fileType: 'docx', fileSize: '1.2 MB', uploader: '李四', uploadTime: '2026-03-12 15:20', downloadCount: 5, remark: 'SMT加工工艺' },
        { id: 3, name: '电气原理图.dwg', categoryName: '电气图纸', fileType: 'dwg', fileSize: '5.0 MB', uploader: '王五', uploadTime: '2026-03-11 09:15', downloadCount: 2, remark: '主板电气原理' }
      ],
      total: 3,
      loading: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: ''
      },
      // 弹窗标题
      title: '',
      // 是否显示弹窗
      open: false,
      // 表单数据
      form: {},
      // 表单校验规则
      rules: {
        name: [{ required: true, message: '文档名称不能为空', trigger: 'blur' }],
        categoryName: [{ required: true, message: '请选择分类', trigger: 'change' }]
      },
      // 备份原始数据（用于重置查询）
      originalList: []
    }
  },
  created() {
    // 备份原始数据
    this.originalList = [...this.documentList]
    this.getList()
  },
  methods: {
    // 获取列表（模拟分页和搜索）
    getList() {
      this.loading = true
      setTimeout(() => {
        let list = [...this.originalList]
        // 按名称过滤
        if (this.queryParams.name) {
          list = list.filter(item => item.name.includes(this.queryParams.name))
        }
        // 模拟分页（简单演示，取前10条）
        const start = (this.queryParams.pageNum - 1) * this.queryParams.pageSize
        const end = start + this.queryParams.pageSize
        this.documentList = list.slice(start, end)
        this.total = list.length
        this.loading = false
      }, 300)
    },
    // 搜索
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    // 重置
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        name: ''
      }
      this.getList()
    },
    // 新增
    handleAdd() {
      this.title = '新增文档'
      this.form = {}
      this.open = true
    },
    // 修改
    handleEdit(row) {
      this.title = '修改文档'
      this.form = { ...row }  // 浅拷贝，避免影响原数据
      this.open = true
    },
    // 提交表单
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.id) {
            // 修改：更新原始列表和当前列表
            const index = this.originalList.findIndex(item => item.id === this.form.id)
            if (index !== -1) {
              this.originalList.splice(index, 1, { ...this.form })
            }
          } else {
            // 新增：生成新ID
            const newId = this.originalList.length > 0 ? Math.max(...this.originalList.map(item => item.id)) + 1 : 1
            this.originalList.push({ ...this.form, id: newId, fileType: '未知', fileSize: '0 MB', uploader: '当前用户', uploadTime: new Date().toLocaleString(), downloadCount: 0 })
          }
          // 重新查询
          this.getList()
          this.$modal.msgSuccess('保存成功')
          this.open = false
        }
      })
    },
    // 取消
    cancel() {
      this.open = false
      this.$refs.form.resetFields()
    },
    // 删除
    handleDelete(row) {
      this.$confirm('是否确认删除文档？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 从原始列表中删除
        const index = this.originalList.findIndex(item => item.id === row.id)
        if (index !== -1) {
          this.originalList.splice(index, 1)
        }
        // 重新查询（刷新列表）
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    // 预览（待开发）
    handlePreview(row) {
      this.$modal.msgSuccess('预览功能开发中')
    },
    // 下载（待开发）
    handleDownload(row) {
      this.$modal.msgSuccess('下载功能开发中')
    },
    // 上传成功（演示）
    handleUploadSuccess(response, file, fileList) {
      this.$modal.msgSuccess('上传成功（演示模式）')
    },
    // 上传前（演示，阻止实际上传）
    handleBeforeUpload(file) {
      this.$modal.msgSuccess('上传成功（演示模式）')
      return false  // 返回 false 阻止上传
    }
  }
}
</script>

<style scoped>
/* 基础样式优化 */
.app-container {
  padding: 16px;
  box-sizing: border-box;
}
.el-table .cell {
  padding-left: 8px;
  padding-right: 8px;
}
.el-button--text {
  padding: 0 4px;
}
/* 分页容器样式（解决底部留白） */
.pagination-container {
  padding: 5px 0;
}
</style>