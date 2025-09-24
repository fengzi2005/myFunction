import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class Test1 {
    public static void main(String[] args) {
        //方法引用

        //要求：
        /* 1）引用处为函数式接口
           2）该方法已存在或自己编写
           3）该方法的参数类型和返回类型与调用处均相同
           4）该方法能够满足需求
         */

        //1.引用静态方法  类名：：方法
        System.out.println("======引用静态方法======");
        //将集合中字符串转化为整形
        //创建集合并添加元素
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1,"1","2","3","4");
        //获取stream流处理数据
        /*list1.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String string) {
                return Integer.parseInt(string);
            }
        }).forEach(s -> System.out.print(s + ""));*/
        list1.stream()
                .map(Integer::parseInt)
                .forEach(s -> System.out.print(s + " "));


        //2.引用成员方法
        //引用其他类方法： 其他类对象：：方法
        //引用本类方法：this :: 方法
        //引用父类方法 super :: 方法

        System.out.println();
        System.out.println("======引用成员方法");

        //筛选出名字是三个字的张同学
        //创建集合并添加元素
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2,"张少琳","杨维达","张宗旭","刘雨欣");
        //获取stream流 以处理数据
        /*list2.stream()
                .filter(s -> s.startsWith("张") && s.length() == 3)
                .forEach(s -> System.out.print(s + " "));*/
        //调用本类
        list2.stream()
                .filter(new Test1() :: strJudge) //此处不能用this 因为main是静态方法 没有this 不能静态调用非静态
                .forEach(s -> System.out.print(s + " "));
        //调用其他类
        System.out.println();
        list2.stream()
                .filter(new StringJudge() :: stringJud)
                .forEach(s -> System.out.print(s + " "));


        //3.引用构造方法
        System.out.println();
        System.out.println("======引用构造方法======");
        //创建集合并添加元素
        ArrayList<String> list3 = new ArrayList<>();
        Collections.addAll(list3,"张少琳,20","杨维达,22","张宗旭,25","刘雨欣,26");
        //获取stream流并处理数据
        /*list3.stream().map(new Function<String, Student>() {
            @Override
            public Student apply(String string) {
                String[] student = string.split(",");
                return new Student(student[0],Integer.parseInt(student[1]));
            }
        }).forEach(s -> System.out.print(s + " "));*/
        list3.stream()
                .map(Student :: new)
                .forEach(s -> System.out.print(s + " "));


    }
    public boolean strJudge (String s) {
        return s.startsWith("张") && s.length() == 3;
    }


}
