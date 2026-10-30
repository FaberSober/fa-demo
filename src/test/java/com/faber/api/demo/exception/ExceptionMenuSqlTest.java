package com.faber.api.demo.exception;

import com.faber.api.base.admin.biz.SystemUpdateLogBiz;
import com.faber.api.base.admin.vo.dto.FaSqlHeader;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionMenuSqlTest {

    @Test
    void parsesBothDialectHeadersWithTheRealUpgradeParser() throws Exception {
        var resolver = new PathMatchingResourcePatternResolver();
        for (String dialect : new String[]{"mysql", "postgre"}) {
            var resources = resolver.getResources("classpath*:sql/fa-demo/" + dialect + "/1.0.24*.sql");
            assertEquals(1, resources.length, "版本号不能重复");
            FaSqlHeader header = ReflectionTestUtils.invokeMethod(new SystemUpdateLogBiz(), "getSqlFileHeader", resources[0]);
            assertNotNull(header);
            assertEquals(1_000_024L, header.getVer());
            assertEquals("增加异常页面展示菜单", header.getInfo());
            assertTrue(header.getSql().contains("20019400, 20010000, '异常页面'"));
            assertTrue(header.getSql().contains("'/admin/demo/biz/exception'"));
            assertTrue(header.getSql().contains("WHERE NOT EXISTS"));
        }
    }
}
