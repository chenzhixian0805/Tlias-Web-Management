package com.itcast.aspect;
import com.alibaba.fastjson.JSON;
import com.itcast.mapper.OperateLogMapper;
import com.itcast.pojo.OperateLog;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
@Aspect
@Component
@Slf4j
public class LogAspect {
    @Autowired
    private OperateLogMapper operateLogMapper;
    // 自定义安全存储长度，根据你的数据库字段调整，TEXT建议≤60000，MEDIUMTEXT可适当放大大大
    private static final int MAX_SAVE_LENGTH = 60000;
    // 切点：拦截 com.itcast.controller 下所有接口方法
    @Pointcut("execution(* com.itcast.controller.*.*(..))")
    public void logPointCut(){}
    @Around("logPointCut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        // 测试打印，判断切面是否生效
        System.out.println("【AOP 切面已拦截接口】");
        long start = System.currentTimeMillis();
        // 执行目标接口
        Object result = joinPoint.proceed();
        // 封装日志数据
        OperateLog operateLog = new OperateLog();
        // ========= 临时写死ID测试（优先保证入库）=========
        Integer empId = 1;
        operateLog.setOperateEmpId(empId);
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(joinPoint.getTarget().getClass().getName());
        operateLog.setMethodName(joinPoint.getSignature().getName());
        // 处理请求参数，截断超长内容
        String paramsStr = Arrays.toString(joinPoint.getArgs());
        if(paramsStr.length() > MAX_SAVE_LENGTH){
            paramsStr = paramsStr.substring(0, MAX_SAVE_LENGTH) + "...[参数内容过长已截断]";
        }
        operateLog.setMethodParams(paramsStr);
        // 处理返回值，截断超长内容
        String returnStr = JSON.toJSONString(result);
        if(returnStr.length() > MAX_SAVE_LENGTH){
            returnStr = returnStr.substring(0, MAX_SAVE_LENGTH) + "...[返回内容过长已截断]";
        }
        operateLog.setReturnValue(returnStr);
        operateLog.setCostTime((int)(System.currentTimeMillis() - start));
        // 插入数据库，增加try-catch避免日志异常影响主业务
        try {
            operateLogMapper.insert(operateLog);
            System.out.println("【日志成功写入数据库】");
        } catch (Exception e) {
            log.error("操作日志入库失败", e);
        }
        return result;
    }
}