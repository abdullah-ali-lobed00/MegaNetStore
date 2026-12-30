package ps.meganet.store;

import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import java.util.*;

class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.Holder> {
    private final java.util.function.Consumer<Product> onClick;
    final List<Product> items=new ArrayList<>();
    boolean grid;

    ProductAdapter(java.util.function.Consumer<Product> onClick) {
        this.onClick=onClick;
        setHasStableIds(true);
        setStateRestorationPolicy(StateRestorationPolicy.PREVENT_WHEN_EMPTY);
    }
    @Override public long getItemId(int pos){ return items.get(pos).id; }
    @Override public int getItemCount(){ return items.size(); }
    @Override public int getItemViewType(int pos){ return grid?R.layout.grid:R.layout.row; }
    @Override public Holder onCreateViewHolder(ViewGroup parent,int type) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(type,parent,false));
    }
    @Override public void onBindViewHolder(Holder h,int position) {
        Product p=items.get(position);
        h.title.setText(p.name);
        h.type.setText(Product.TYPES[p.category]);
        h.price.setText(p.price());
        h.photo.setImageResource(Product.ICONS[p.category]);
        h.itemView.setOnClickListener(v->onClick.accept(p));
    }
    static class Holder extends RecyclerView.ViewHolder {
        final TextView title,type,price;
        final ImageView photo;
        Holder(View v){
            super(v);
            title=v.findViewById(R.id.title);
            type=v.findViewById(R.id.type);
            price=v.findViewById(R.id.price);
            photo=v.findViewById(R.id.photo);
        }
    }
}
