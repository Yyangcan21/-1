-- ========================================================
-- 补充 SQL：为 admin 角色（role_id=1）添加所有菜单权限
-- 在 ry_20240629.sql 执行完毕后，再执行此文件
-- ========================================================

USE vueworkdb_teach;

-- 删除已有的 admin 权限（避免重复）
DELETE FROM sys_role_menu WHERE role_id = 1;

-- 为 role_id=1（超级管理员）分配所有菜单权限
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 2);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 3);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 4);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 100);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 101);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 102);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 103);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 104);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 105);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 106);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 107);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 108);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 109);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 110);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 111);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 112);
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 113);

-- 按钮级权限（对应菜单下的增删改查按钮）
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1000); -- 用户查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1001); -- 用户新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1002); -- 用户修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1003); -- 用户删除
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1004); -- 用户导出
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1005); -- 用户导入
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1006); -- 重置密码
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1007); -- 角色查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1008); -- 角色新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1009); -- 角色修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1010); -- 角色删除
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1011); -- 角色导出
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1012); -- 菜单查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1013); -- 菜单新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1014); -- 菜单修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1015); -- 菜单删除
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1016); -- 部门查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1017); -- 部门新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1018); -- 部门修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1019); -- 部门删除
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1020); -- 岗位查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1021); -- 岗位新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1022); -- 岗位修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1023); -- 岗位删除
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1024); -- 岗位导出
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1025); -- 字典查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1026); -- 字典新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1027); -- 字典修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1028); -- 字典删除
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1029); -- 字典导出
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1030); -- 参数查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1031); -- 参数新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1032); -- 参数修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1033); -- 参数删除
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1034); -- 参数导出
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1035); -- 通知查询
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1036); -- 通知新增
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1037); -- 通知修改
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 1038); -- 通知删除

