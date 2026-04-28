import java.util.ArrayList;
import java.util.List;

public class ArrayListSample{
    public static void main(String[] args) {
        List<String> places = new ArrayList<>();

        //要素の追加
        places.add("アイスランド");
        places.add("スペイン");
        places.add("ナポリ");
        places.add("リスボン");
        places.add("ヨセミテ国立公園");

        //要素の取得
        String firstItem = places.get(0);
        System.out.println("1番目の要素（置換前）：" + firstItem);

        //要素の変更
        places.set(0, "スウェーデン");
        System.out.println("1番目の要素（置換後）："+places.get(0));

        //要素の削除
        System.out.println("2番目の要素（削除前）："+places.get(1));
        places.remove(1);
        System.out.println("2番目の要素（削除後）："+places.get(1));

        //拡張forループによる取得
        System.out.println("拡張forループによる取得：");
        for (String place : places){
            System.out.println(place);
        }

        var a = new int[5];
        System.out.println("forEachとラムダ式による取得：");
        places.forEach((place) -> System.out.println(place));
        places.forEach((place) -> {
            a[0]++;
            System.out.println(place);
            System.out.println(a[0]);
        });

        int size = places.size();
        System.out.println("リストのサイズ（クリア前）：" + size);
        places.clear();
        System.out.println("リストのサイズ（クリア後）：" + places.size());
        

        //ミニ課題
        System.out.println();
        System.out.println();

        places.add("ロシア");
        places.add("カナダ");
        places.add("フランス");
        places.add("中国");
        places.add("韓国");
        places.remove(0);
        places.set(0,"台湾");

        places.forEach((world) -> System.out.println(world));
    }
}