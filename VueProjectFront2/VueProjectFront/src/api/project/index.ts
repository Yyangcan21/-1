import request from '/@/utils/request';

// 查询项目列表（分页）
export function listProject(query: any) {
	return request({
		url: '/ProjectInfo/list',
		method: 'get',
		params: query,
	});
}

// 查询项目详情
export function getProject(id: number) {
	return request({
		url: '/ProjectInfo/getById',
		method: 'get',
		params: { id },
	});
}

// 新增项目
export function addProject(data: any) {
	return request({
		url: '/ProjectInfo/add',
		method: 'post',
		data,
	});
}

// 修改项目
export function updateProject(data: any) {
	return request({
		url: '/ProjectInfo/update',
		method: 'post',
		data,
	});
}

// 删除项目（传 id 数组）
export function deleteProject(ids: number[]) {
	return request({
		url: '/ProjectInfo/delete',
		method: 'post',
		data: ids,
	});
}
