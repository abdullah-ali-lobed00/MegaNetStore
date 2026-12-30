package ps.meganet.store;

import androidx.room.*;
import java.util.Locale;

@Entity(tableName="products")
public class Product {
    @PrimaryKey(autoGenerate=true) public long id;
    public String name, description;
    public int category;
    public long cents;

    public Product(String name, String description, int category, long cents) {
        this.name=name;
        this.description=description;
        this.category=category;
        this.cents=cents;
    }

    static final String[] TYPES={"راوتر","سويتش","ربط لاسلكي","نقطة وصول"};
    static final int[] ICONS={R.drawable.router,R.drawable.hub,R.drawable.dish,R.drawable.mesh};

    String price() {
        return String.format(Locale.US,"%d.%02d ₪",cents/100,cents%100);
    }
}
