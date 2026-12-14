-- ------------------------- info -------------------------
-- @@ver: 1_000_026
-- @@info: 移除 PDF 预览、Tailwind CSS 、日期选择和 Redis 缓存示例菜单
-- ------------------------- info -------------------------

UPDATE base_rbac_menu
SET deleted = TRUE
WHERE (id = 20012000 AND link_url = '/admin/demo/biz/pdfView')
   OR (id = 20014000 AND link_url = '/admin/demo/biz/tailwindcss')
   OR (id = 20015000 AND link_url = '/admin/demo/biz/datepicker')
   OR (id = 20030200 AND link_url = '/admin/demo/advance/redis');
