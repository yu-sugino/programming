import java.util.HashMap;
import java.util.Map;

public class HashMapSample {
    public static void main(String[] args) {
        Map<String, String> members = new HashMap<>();

        //HashMapにキーと値を追加
        members.put("GK","前川");
        members.put("DF","菅原");
        members.put("MF", "守田");
        members.put("FW", "上田");

        //要素の取得
        String fw = members.get("FW");
        System.out.println("FWは："+fw);
        System.out.println(members.get("FW"));

        //要素の変更
        members.put("FW", "細谷");
        System.out.println("1番目の要素（置換後）："+members.get("FW"));

        //要素の排除
        System.out.println("GKの要素（削除前）："+members.get("GK"));
        members.remove("GK");
        System.out.println("GKの要素（削除後）："+members.get("GK"));

        //拡張forループによる取得：entrySet
        for (Map.Entry<String, String> entry : members.entrySet()){
            System.out.println("entrySetキー："+entry.getKey() + ", 値：" + entry.getValue());
        }

        //拡張forループによる取得：keySet
        for(String key : members.keySet()){
            System.out.println("keySet キー："+ key + ", 値："+ members.get(key));
        }

        //拡張forループによる取得：values
        for(String value : members.values()){
            System.out.println("values 値："+ value);
        }

        //サイズの取得
        int size = members.size();
        System.out.println("Mapのサイズ（クリア前）："+size);
        members.clear();
        System.out.println("Mapのサイズ（クリア後）："+ members.size());


        //ミニ課題
        System.out.println();
        System.out.println();

        Map<Integer, String> maplist = new HashMap<>();
        
        maplist.put(1, "0090090月");
        maplist.put(2, "90909090月");
        
        for(Map.Entry<Integer, String> relist : maplist.entrySet()){
            System.out.println("番号："+relist.getKey() + ", 月："+relist.getValue());
        }

        for (int i = 0; i < 12; i++) {
            maplist.put(i+1, i+1+"月");
        }

        for(Map.Entry<Integer, String> relist : maplist.entrySet()){
            System.out.println("番号："+relist.getKey() + ", 月："+relist.getValue());
        }

        

    }
}
