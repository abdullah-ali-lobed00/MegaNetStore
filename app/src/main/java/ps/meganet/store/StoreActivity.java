package ps.meganet.store;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.*;
import androidx.lifecycle.ViewModelProvider;

abstract class StoreActivity extends AppCompatActivity {
    StoreViewModel model;
    static final String ID="product_id";

    void screen(int layout,String heading) {
        setContentView(layout);
        // StoreViewModel requires Application even on hosts that default to a no-arg factory.
        ViewModelProvider.Factory factory =
                new ViewModelProvider.AndroidViewModelFactory(getApplication());
        model = new ViewModelProvider(this, factory).get(StoreViewModel.class);
        View root=findViewById(android.R.id.content);
        if(android.os.Build.VERSION.SDK_INT>=35) {
            root.setOnApplyWindowInsetsListener((view,insets)->{
                android.graphics.Insets bars=insets.getInsets(android.view.WindowInsets.Type.systemBars()
                        |android.view.WindowInsets.Type.displayCutout()|android.view.WindowInsets.Type.ime());
                view.setPadding(bars.left,bars.top,bars.right,bars.bottom);
                return insets;
            });
            root.requestApplyInsets();
        }
        if(heading!=null) {
            text(R.id.heading,heading);
            findViewById(R.id.back).setOnClickListener(v->finish());
        }
    }

    void text(int id,String value){ ((TextView)findViewById(id)).setText(value); }
    void open(Class<?> activity,long id){ startActivity(new Intent(this,activity).putExtra(ID,id)); }

    void confirmDelete(Product p) {
        new AlertDialog.Builder(this).setTitle("حذف المنتج؟").setMessage(p.name)
            .setPositiveButton("حذف",(dialog,which)->model.write(p,true))
            .setNegativeButton("إلغاء",null).show();
    }
}
