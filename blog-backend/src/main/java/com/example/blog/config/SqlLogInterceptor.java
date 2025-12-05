package com.example.blog.config;

import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.plugin.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Properties;
import java.util.List;
import java.util.ArrayList;

@Intercepts({
    @Signature(type = StatementHandler.class, method = "prepare", args = {java.sql.Connection.class, Integer.class})
})
public class SqlLogInterceptor implements Interceptor {
    private static final Logger logger = LoggerFactory.getLogger(SqlLogInterceptor.class);

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        StatementHandler statementHandler = (StatementHandler) invocation.getTarget();
        BoundSql boundSql = statementHandler.getBoundSql();
        String sql = boundSql.getSql();
        List<Object> paramList = new ArrayList<>();
        if (boundSql.getParameterObject() != null) {
            if (boundSql.getParameterObject() instanceof java.util.Map) {
                paramList.addAll(((java.util.Map<?, ?>) boundSql.getParameterObject()).values());
            } else {
                paramList.add(boundSql.getParameterObject());
            }
        }
        String formattedSql = formatSql(sql, paramList);
        logger.info("[SQL完整语句] {}", formattedSql);
        return invocation.proceed();
    }

    private String formatSql(String sql, List<Object> params) {
        if (params == null || params.isEmpty()) return sql;
        for (Object param : params) {
            String value = param == null ? "null" : (param instanceof String ? "'" + param + "'" : param.toString());
            sql = sql.replaceFirst("\\?", value);
        }
        return sql;
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }

    @Override
    public void setProperties(Properties properties) {}
}
