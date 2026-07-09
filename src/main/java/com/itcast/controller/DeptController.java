package com.itcast.controller;

import com.itcast.pojo.Dept;
import com.itcast.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.itcast.pojo.Result;

import java.util.List;

/**
 * 部门功能的控制器层
 * @RequestMapping注解可以加在类上和方法上
 *   如果加在类上是可选的，但是方法上是必选的
 *   一个完整的请求路径= 类上 + 方法上
 */
@RestController
// 类上的路径作为请求总路径来对待
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    /**
     * 查询所有部门列表
     * @return
     */
    //表示当前方法仅能够被get方法请求到并处理
    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping
    public Result list(){
        System.out.println("查询所有部门列表");
        //调用DeptService方法
        List<Dept> deptList = deptService.findAll();
        //将插叙回来的部门数据返回给前端
        return Result.success(deptList);
    }

    /**
     *根据部门ID删除部门信息 - 方式一：通过HttpServletRequest获取请求参数
     * @return
     */
    /*@DeleteMapping("/depts")
    public Result delete(HttpServletRequest request){
        String idStr =request.getParameter("id");
        int id = Integer.parseInt(idStr);
        System.out.println("根据ID删除部门" + id);
        return Result.success();
    }
    /**
     *根据部门ID删除部门信息 - 方式二：通过@RequestParam获取请求参数
     * 注意事项：一旦声明@RequestParam注解，该参数在请求时必须传递否则会报错
     * @return
     */
    //@DeleteMapping("/depts")
    //public Result delete(@RequestParam(value = "id",required = false) Integer deptId){
    //  System.out.println("根据ID删除部门" + deptId);
        //return Result.success();
    //}
    /**
     *
     *根据部门ID删除部门信息 - 方式三：省略@RequestParam注解
     * @return
     */
    @DeleteMapping
    public Result delete(Integer id){
        System.out.println("根据ID删除部门" + id);
        deptService.deleteDeptById(id);
        return Result.success();
    }

    /**
     * 新增部门
     * @RequestBody注解：JSON数据转换为对象来进行后端处理
     * @param dept
     * @return
     */
    @PostMapping
    public Result saveDept(@RequestBody Dept dept){
        System.out.println("新增部门：" + dept);
        deptService.saveDept(dept);
        return Result.success();
    }

    /**
     * 根据部门ID查询部门
     * @PathVariable注解表示参数为路径传参
     */
    @GetMapping("/{id}")
    public Result getDeptInfo(@PathVariable Integer id){
        System.out.println("根据部门ID查询部门： " + id);
        //  返回值为根据部门ID查询出部门详情信息
        Dept dept = deptService.getDeptById(id);
        return Result.success(dept);
    }

    /**
     * 更新部门
     * @param dept
     * @return
     */
    @PutMapping
    public Result updateDept(@RequestBody Dept dept){
        System.out.println("修改部门：" + dept);
        deptService.updateDept(dept);
        return Result.success();
    }
}
