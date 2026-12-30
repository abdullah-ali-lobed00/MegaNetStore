package ps.meganet.store;

import android.app.Application;
import android.widget.Toast;
import androidx.lifecycle.*;
import java.util.List;

public class StoreViewModel extends AndroidViewModel {
    private final ProductRepository repository;
    final LiveData<List<Product>> products;
    final MutableLiveData<Boolean> saved=new MutableLiveData<>();
    boolean busy;

    public StoreViewModel(Application app) {
        super(app);
        repository=new ProductRepository(app);
        products=repository.all();
    }
    LiveData<Product> find(long id){ return repository.find(id); }

    void write(Product product,boolean delete) {
        if(busy) return;
        busy=true;
        repository.write(product,delete,ok->new android.os.Handler(android.os.Looper.getMainLooper()).post(()->{
            busy=false;
            String message=delete?"تم حذف المنتج":product.id==0?"تمت إضافة المنتج":"تم حفظ التعديلات";
            Toast.makeText(getApplication(),ok?message:"تعذّر تنفيذ العملية",Toast.LENGTH_SHORT).show();
            saved.setValue(ok);
        }));
    }
}
