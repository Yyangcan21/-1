<template>
  <div class="project-container app-container">
    <el-card shadow="always">
      <!-- 搜索区域 -->
      <el-form :model="queryParams" ref="queryFormRef" :inline="true" label-width="80px">
        <el-form-item label="项目名称" prop="prjName">
          <el-input
            v-model="queryParams.prjName"
            placeholder="请输入项目名称"
            clearable
            size="small"
            style="width: 200px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="项目编号" prop="prjCode">
          <el-input
            v-model="queryParams.prjCode"
            placeholder="请输入项目编号"
            clearable
            size="small"
            style="width: 200px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="项目经理" prop="manager">
          <el-input
            v-model="queryParams.manager"
            placeholder="请输入项目经理"
            clearable
            size="small"
            style="width: 160px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="项目状态" prop="prjStatus">
          <el-select v-model="queryParams.prjStatus" placeholder="全部" clearable size="small" style="width: 120px">
            <el-option label="正常" value="正常" />
            <el-option label="进行中" value="进行中" />
            <el-option label="已完成" value="已完成" />
            <el-option label="已暂停" value="已暂停" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 操作按钮 -->
      <el-row :gutter="10" style="margin-bottom: 12px">
        <el-col :span="1.5">
          <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAdd">新增</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="danger"
            icon="el-icon-delete"
            size="mini"
            :disabled="selectedIds.length === 0"
            @click="handleBatchDelete"
          >批量删除</el-button>
        </el-col>
      </el-row>

      <!-- 数据表格 -->
      <el-table
        v-loading="loading"
        :data="tableData"
        @selection-change="handleSelectionChange"
        stripe
        border
        style="width: 100%"
      >
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column label="ID" prop="id" width="70" align="center" />
        <el-table-column label="项目名称" prop="prjName" min-width="150" show-overflow-tooltip />
        <el-table-column label="项目编号" prop="prjCode" width="120" show-overflow-tooltip />
        <el-table-column label="项目经理" prop="manager" width="100" align="center" />
        <el-table-column label="项目状态" prop="prjStatus" width="100" align="center">
          <template #default="{ row }">
            <el-tag :type="statusTagType(row.prjStatus)" size="small">
              {{ row.prjStatus || '未设置' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="项目描述" prop="prjDesc" min-width="160" show-overflow-tooltip />
        <el-table-column label="金额(元)" prop="money" width="120" align="right">
          <template #default="{ row }">
            {{ row.money != null ? row.money.toLocaleString() : '-' }}
          </template>
        </el-table-column>
        <el-table-column label="开始日期" prop="startDate" width="110" align="center">
          <template #default="{ row }">
            {{ formatDate(row.startDate) }}
          </template>
        </el-table-column>
        <el-table-column label="结束日期" prop="endDate" width="110" align="center">
          <template #default="{ row }">
            {{ formatDate(row.endDate) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="160" align="center" fixed="right">
          <template #default="{ row }">
            <el-button type="text" icon="el-icon-edit" size="mini" @click="handleEdit(row)">编辑</el-button>
            <el-button type="text" icon="el-icon-delete" size="mini" style="color:#f56c6c" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        v-if="total > 0"
        style="margin-top: 16px; text-align: right"
        :current-page="queryParams.pageNum"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="queryParams.pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </el-card>

    <!-- 新增/编辑 Dialog -->
    <el-dialog
      :title="dialogTitle"
      v-model="dialogVisible"
      width="600px"
      append-to-body
      @closed="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="90px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="项目名称" prop="prjName">
              <el-input v-model="form.prjName" placeholder="请输入项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="prjCode">
              <el-input v-model="form.prjCode" placeholder="请输入项目编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目经理" prop="manager">
              <el-input v-model="form.manager" placeholder="请输入项目经理" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目状态" prop="prjStatus">
              <el-select v-model="form.prjStatus" placeholder="请选择状态" style="width:100%">
                <el-option label="正常" value="正常" />
                <el-option label="进行中" value="进行中" />
                <el-option label="已完成" value="已完成" />
                <el-option label="已暂停" value="已暂停" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开始日期">
              <el-date-picker v-model="form.startDate" type="date" placeholder="选择日期" style="width:100%" value-format="YYYY-MM-DD" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束日期">
              <el-date-picker v-model="form.endDate" type="date" placeholder="选择日期" style="width:100%" value-format="YYYY-MM-DD" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="金额(元)" prop="money">
              <el-input-number v-model="form.money" :min="0" :precision="0" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="项目描述">
              <el-input v-model="form.prjDesc" type="textarea" :rows="3" placeholder="请输入项目描述" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注">
              <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="备注信息" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { listProject, addProject, updateProject, deleteProject } from '/@/api/project/index';

// ========== 查询参数 ==========
const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  prjName: '',
  prjCode: '',
  manager: '',
  prjStatus: '',
});

// ========== 表格数据 ==========
const loading = ref(false);
const tableData = ref<any[]>([]);
const total = ref(0);
const selectedIds = ref<number[]>([]);

// ========== 弹窗 ==========
const dialogVisible = ref(false);
const dialogTitle = ref('新增项目');
const submitLoading = ref(false);
const formRef = ref<any>(null);

const form = reactive({
  id: null as number | null,
  prjName: '',
  prjCode: '',
  manager: '',
  prjStatus: '',
  prjDesc: '',
  startDate: null as string | null,
  endDate: null as string | null,
  money: null as number | null,
  remark: '',
});

const rules = {
  prjName: [{ required: true, message: '项目名称不能为空', trigger: 'blur' }],
};

// ========== 方法 ==========
const getList = async () => {
  loading.value = true;
  try {
    const res: any = await listProject(queryParams);
    if (res.code === 200) {
      tableData.value = res.data?.data || [];
      total.value = res.data?.total || 0;
    } else {
      ElMessage.error(res.msg || '查询失败');
    }
  } catch (e) {
    ElMessage.error('请求失败，请检查后端是否已启动');
  } finally {
    loading.value = false;
  }
};

const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryParams.prjName = '';
  queryParams.prjCode = '';
  queryParams.manager = '';
  queryParams.prjStatus = '';
  queryParams.pageNum = 1;
  getList();
};

const handleSizeChange = (val: number) => {
  queryParams.pageSize = val;
  getList();
};

const handleCurrentChange = (val: number) => {
  queryParams.pageNum = val;
  getList();
};

const handleSelectionChange = (rows: any[]) => {
  selectedIds.value = rows.map((r) => r.id);
};

const handleAdd = () => {
  dialogTitle.value = '新增项目';
  dialogVisible.value = true;
};

const handleEdit = (row: any) => {
  dialogTitle.value = '编辑项目';
  Object.assign(form, {
    id: row.id,
    prjName: row.prjName || '',
    prjCode: row.prjCode || '',
    manager: row.manager || '',
    prjStatus: row.prjStatus || '',
    prjDesc: row.prjDesc || '',
    startDate: row.startDate ? row.startDate.substring(0, 10) : null,
    endDate: row.endDate ? row.endDate.substring(0, 10) : null,
    money: row.money,
    remark: row.remark || '',
  });
  dialogVisible.value = true;
};

const handleDelete = async (row: any) => {
  try {
    await ElMessageBox.confirm(`确认删除项目【${row.prjName}】？`, '提示', {
      type: 'warning',
    });
    const res: any = await deleteProject([row.id]);
    if (res.code === 200) {
      ElMessage.success('删除成功');
      getList();
    } else {
      ElMessage.error(res.msg || '删除失败');
    }
  } catch {}
};

const handleBatchDelete = async () => {
  if (selectedIds.value.length === 0) return;
  try {
    await ElMessageBox.confirm(`确认删除选中的 ${selectedIds.value.length} 条记录？`, '提示', {
      type: 'warning',
    });
    const res: any = await deleteProject(selectedIds.value);
    if (res.code === 200) {
      ElMessage.success(`成功删除 ${res.data} 条记录`);
      getList();
    } else {
      ElMessage.error(res.msg || '删除失败');
    }
  } catch {}
};

const submitForm = async () => {
  if (!formRef.value) return;
  await formRef.value.validate(async (valid: boolean) => {
    if (!valid) return;
    submitLoading.value = true;
    try {
      let res: any;
      if (form.id) {
        res = await updateProject(form);
      } else {
        res = await addProject(form);
      }
      if (res.code === 200) {
        ElMessage.success(form.id ? '修改成功' : '新增成功');
        dialogVisible.value = false;
        getList();
      } else {
        ElMessage.error(res.msg || '操作失败');
      }
    } finally {
      submitLoading.value = false;
    }
  });
};

const resetForm = () => {
  Object.assign(form, {
    id: null,
    prjName: '',
    prjCode: '',
    manager: '',
    prjStatus: '',
    prjDesc: '',
    startDate: null,
    endDate: null,
    money: null,
    remark: '',
  });
  formRef.value?.resetFields();
};

// ========== 工具函数 ==========
const statusTagType = (status: string) => {
  const map: Record<string, string> = {
    正常: 'success',
    进行中: 'primary',
    已完成: 'info',
    已暂停: 'warning',
  };
  return map[status] || '';
};

const formatDate = (val: string | null) => {
  if (!val) return '-';
  return val.substring(0, 10);
};

// ========== 初始化 ==========
onMounted(() => {
  getList();
});
</script>

<style scoped lang="scss">
.project-container {
  padding: 10px;
}
</style>
