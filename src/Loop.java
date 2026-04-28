public class Loop {
    public static void main(String[] args) {
        //for文
        //繰り返し処理 for(初期化; 条件; 更新処理)
        for (int i = 0; i <= 10; i++){
            System.out.println(i);
        }

        //for-each文(拡張for文) for (型 変数 : 配列・リスト)
        //配列やコレクションなどの要素を順番に取り出して処理
        int[] numbers = {2, 4, 6, 8, 10};
        for (int num : numbers){
            System.out.println(num);
        }

        //while文
        //条件がtrueの間繰り返す
        int i = 0;
        while(i<10){
            i++;
            System.out.println(i);
        }

        System.out.println("処理を終了します");

        //do-while文
        //最低一回は必ず処理が実行
        i = 0;
        do{
            System.out.println("iの値は:" + i);
            i++;
        }while (i<3);

        //break: ループを途中で終了
    //continue: 処理をスキップして次のループに進む
    int j = 0;
    while (j<10){
        j++;
        if ((j % 2) == 0){
            continue;
        }
        System.out.println(j);
        }
        System.out.println("処理を終了します");
        
        
        
    }

    
    

}
