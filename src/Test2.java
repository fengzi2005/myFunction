import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Function;
import java.util.function.IntFunction;

public class Test2 {
    public static void main(String[] args) {
        //1.类名引用成员方法
        System.out.println("=======类名引用成员方法=======");
        //要求：函数式接口 方法已存在 方法满足需求 返回值保持一致
        // 特别的* ：方法参数要与调用者的第二个参数开始一样

        //将集合中字母转化为大写
        //创建集合并添加元素
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1,"a","b","c","d");
        //获取stream流并处理数据
        /*list1.stream()
                .map(new Function<String, String>() {
            @Override
            public String apply(String string) {
                return string.toUpperCase();
            }
        }).forEach(s -> System.out.print(s + " "));*/

        //apply方法的第一个参数是String类型 表示以下只能用String类来引用它的成员方法
        list1.stream()
                .map(String :: toUpperCase)//此处方法是无参的
                .forEach(s -> System.out.print(s + " "));


        //2.引用数组的构造方法
        System.out.println();
        System.out.println("=========引用数组的构造方法=======");
        //将集合中的元素储存到数组中
        //创建集合并添加元素
        ArrayList<Integer> list2 = new ArrayList<>();
        Collections.addAll(list2,2,3,4,5);
        //获取stream流 并处理数据
        /*Integer[] array1 = list2.stream().toArray(new IntFunction<Integer[]>() {
            @Override
            public Integer[] apply(int value) {
                return new Integer[value];
            }
        });匿名内部类中数组数据类型是泛型 所以必须用引用数据类型*/
        Integer[] array1 = list2.stream().toArray(Integer[]::new);//所以此处要用Integer[]
        System.out.println(Arrays.toString(array1));
    }
}
