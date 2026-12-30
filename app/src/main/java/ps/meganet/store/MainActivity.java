package ps.meganet.store;

import android.os.Bundle;
import android.text.*;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.*;
import java.util.*;

public class MainActivity extends StoreActivity {
    private final ProductAdapter adapter=new ProductAdapter(p->open(DetailsActivity.class,p.id));
    private List<Product> source=Collections.emptyList();
    private RecyclerView list;
    private EditText search;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        screen(R.layout.main,null);
        list=findViewById(R.id.list);
        search=findViewById(R.id.search);
        list.setAdapter(adapter);
        switchLayout(getPreferences(MODE_PRIVATE).getBoolean("grid",false));
        findViewById(R.id.toggle).setOnClickListener(v->{
            switchLayout(!adapter.grid);
            getPreferences(MODE_PRIVATE).edit().putBoolean("grid",adapter.grid).apply();
        });
        findViewById(R.id.add).setOnClickListener(v->{
            search.setText("");
            open(EditActivity.class,0);
        });
        model.products.observe(this,rows->{ source=rows; filter(); });
        search.addTextChangedListener(new TextWatcher(){
            public void afterTextChanged(Editable s){ filter(); }
            public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            public void onTextChanged(CharSequence s,int start,int before,int count){}
        });
        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0,ItemTouchHelper.LEFT|ItemTouchHelper.RIGHT){
            public boolean onMove(RecyclerView rv,RecyclerView.ViewHolder a,RecyclerView.ViewHolder b){return false;}
            public void onSwiped(RecyclerView.ViewHolder h,int direction){
                int i=h.getBindingAdapterPosition();
                if(i==RecyclerView.NO_POSITION) return;
                // Restore the row first so cancellation leaves the list untouched.
                adapter.notifyItemChanged(i);
                confirmDelete(adapter.items.get(i));
            }
        }).attachToRecyclerView(list);
    }

    private void switchLayout(boolean grid) {
        adapter.grid=grid;
        list.setLayoutManager(grid?new GridLayoutManager(this,2):new LinearLayoutManager(this));
        adapter.notifyDataSetChanged();
        text(R.id.toggle,grid?"قائمة":"شبكة");
    }

    private void filter() {
        String q=search.getText().toString().trim().toLowerCase(Locale.ROOT);
        adapter.items.clear();
        for(Product p:source)
            if((p.name+" "+Product.TYPES[p.category]).toLowerCase(Locale.ROOT).contains(q))
                adapter.items.add(p);
        adapter.notifyDataSetChanged();
        text(R.id.count,"المنتجات  ·  "+adapter.getItemCount());
        findViewById(R.id.empty).setVisibility(adapter.items.isEmpty()?View.VISIBLE:View.GONE);
    }
}
