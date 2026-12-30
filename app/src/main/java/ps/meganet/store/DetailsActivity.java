package ps.meganet.store;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;

public class DetailsActivity extends StoreActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        screen(R.layout.details,"تفاصيل المنتج");
        model.find(getIntent().getLongExtra(ID,-1)).observe(this,p->{
            if(p==null){finish();return;}
            findViewById(R.id.content).setVisibility(View.VISIBLE);
            text(R.id.title,p.name);
            text(R.id.price,p.price());
            text(R.id.type,Product.TYPES[p.category]);
            text(R.id.info,p.description);
            ((ImageView)findViewById(R.id.photo)).setImageResource(Product.ICONS[p.category]);
            findViewById(R.id.edit).setOnClickListener(v->open(EditActivity.class,p.id));
            findViewById(R.id.remove).setOnClickListener(v->confirmDelete(p));
            findViewById(R.id.share).setOnClickListener(v->{
                Intent share=new Intent(Intent.ACTION_SEND).setType("text/plain")
                    .putExtra(Intent.EXTRA_TEXT,"مرحبًا، أرغب بطلب "+p.name+" بسعر "+p.price()+" من MEGA NET. هل المنتج متوفر؟");
                startActivity(Intent.createChooser(share,"مشاركة الطلب عبر"));
            });
        });
    }
}
