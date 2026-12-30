package ps.meganet.store;

import android.content.Context;
import androidx.room.*;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities={Product.class},version=1,exportSchema=false)
public abstract class StoreDatabase extends RoomDatabase {
    abstract ProductDao products();
    private static StoreDatabase instance;

    static synchronized StoreDatabase open(Context context) {
        if(instance==null) {
            instance=Room.databaseBuilder(context.getApplicationContext(),StoreDatabase.class,"mega.db")
                .addCallback(new Callback() {
                    @Override public void onCreate(SupportSQLiteDatabase db) {
                        // Seed only on initial creation. An empty inventory is a valid user choice.
                        sample(db,"D-Link DIR-825","راوتر منزلي لتوزيع الإنترنت على أجهزة العائلة.",0,165);
                        sample(db,"MikroTik RB4011","راوتر لإدارة اشتراكات الشبكة وتوزيع الاتصال بين المشتركين.",0,950);
                        sample(db,"TP-Link Deco M5","وحدة لتوسيع تغطية الواي فاي بين غرف المنزل.",3,220);
                        sample(db,"Linksys SD216","سويتش لتوصيل أجهزة المكتب عبر كابلات الشبكة.",1,115);
                        sample(db,"Ubiquiti LiteBeam AC","وحدة خارجية للربط اللاسلكي بين نقطتين.",2,350);
                        sample(db,"TP-Link WDR4300","راوتر لاسلكي مزدوج النطاق للاستخدام المنزلي.",0,180);
                    }
                }).build();
        }
        return instance;
    }
    private static void sample(SupportSQLiteDatabase db,String name,String info,int type,int price) {
        db.execSQL("INSERT INTO products(name,description,category,cents) VALUES(?,?,?,?)",
            new Object[]{name,info,type,price*100});
    }
}
