package ps.meganet.store;

import android.os.Bundle;
import android.widget.*;
import java.math.BigDecimal;

public class EditActivity extends StoreActivity {
    private EditText name,amount,description;
    private Spinner category;
    private boolean loaded;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        long id=getIntent().getLongExtra(ID,0);
        screen(R.layout.edit,id==0?"إضافة منتج":"تعديل المنتج");
        name=findViewById(R.id.name);
        amount=findViewById(R.id.amount);
        description=findViewById(R.id.description);
        category=findViewById(R.id.category);
        category.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,Product.TYPES));
        Button save=findViewById(R.id.save);
        loaded=id==0 || (state!=null && state.getBoolean("loaded"));
        save.setEnabled(loaded && !model.busy);
        if(!loaded) model.find(id).observe(this,p->{
            if(p==null){finish();return;}
            if(loaded) return;
            name.setText(p.name);
            amount.setText(BigDecimal.valueOf(p.cents,2).toPlainString());
            description.setText(p.description);
            category.setSelection(p.category);
            loaded=true;
            save.setEnabled(true);
        });
        model.saved.observe(this,ok->{ if(ok) finish(); else save.setEnabled(true); });
        save.setOnClickListener(v->{
            String title=name.getText().toString().trim();
            String info=description.getText().toString().trim();
            if(title.isEmpty()){name.setError("أدخل اسم المنتج");return;}
            long cents;
            try {
                String value=amount.getText().toString().trim().replace('٫','.').replace(',','.');
                cents=new BigDecimal(value).movePointRight(2).longValueExact();
                if(cents<=0 || cents>9999999999L) throw new ArithmeticException();
            } catch(ArithmeticException | NumberFormatException e) {
                amount.setError("أدخل سعرًا موجبًا حتى منزلتين عشريتين");return;
            }
            if(info.isEmpty()){description.setError("أدخل وصفًا");return;}
            Product p=new Product(title,info,category.getSelectedItemPosition(),cents);
            p.id=id;
            save.setEnabled(false);
            model.write(p,false);
        });
    }
    @Override protected void onSaveInstanceState(Bundle state) {
        state.putBoolean("loaded",loaded);
        super.onSaveInstanceState(state);
    }
}
