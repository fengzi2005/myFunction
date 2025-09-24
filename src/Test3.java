import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Test3 {
    public static void main(String[] args) {
        //综合练习一
        //将集合中字符串数据转化为Student类对象并存在数组中
        System.out.println("======综合练习一======");
        //创建集合并添加元素
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "杨永信,26", "李云逊,21", "江华,27", "徐玲,25");
        //获取stream流并处理数据
        Student[] array1 = list1.stream()
                .map(Student::new)
                .toArray(Student[]::new);
        System.out.println(Arrays.toString(array1));


        //综合练习二
        System.out.println("======综合练习二======");
        //获取集合中的学生对象的姓名并储存在数组中
        //创建集合并添加对象
        ArrayList<Student> list2 = new ArrayList<>();
        Collections.addAll(list2,array1);
        //获取stream流并处理数据
        /*String[] array2 = list2.stream()
                .map(new Test3()::strOperate1)
                .toArray(String[]::new);*/
        String[] array2 = list2.stream()
                .map(Student::getName)//此处也可以采用 类名调用成员方法的形式调用无参的getName（）方法
                .toArray(String[]::new);
        //打印结果
        System.out.println(Arrays.toString(array2));


        //综合练习三
        System.out.println("======综合练习三======");
        //将集合中的Student对象转化为姓名-年龄形式的字符串并储存在数组中
        //创建集合并添加元素
        ArrayList<Student> list3 = new ArrayList<>();
        Collections.addAll(list3,array1);
        //获取stream流并处理数据
        String[] array3 = list3.stream()
                .map(new Test3()::strOperate2)
                .toArray(String[]::new);
        //打印结果
        System.out.println(Arrays.toString(array3));
    }
    public String strOperate1(Student student) {
        return student.getName();
    }

    public String strOperate2 (Student student) {
        return student.getName() + "-" + student.getAge();
    }

}
