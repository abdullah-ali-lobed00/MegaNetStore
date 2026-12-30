package ps.meganet.store;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.*;

class ProductRepository {
    private static final ExecutorService writes=Executors.newSingleThreadExecutor();
    private final ProductDao dao;

    ProductRepository(Application app){ dao=StoreDatabase.open(app).products(); }
    LiveData<List<Product>> all(){ return dao.all(); }
    LiveData<Product> find(long id){ return dao.find(id); }

    void write(Product p,boolean delete,java.util.function.Consumer<Boolean> done) {
        writes.execute(()->{
            boolean success;
            try {
                if(delete) success=dao.delete(p)==1;
                else if(p.id==0) success=dao.insert(p)>0;
                else success=dao.update(p)==1;
            } catch(RuntimeException e) {
                android.util.Log.e("Store","Write failed",e);
                success=false;
            }
            done.accept(success);
        });
    }
}
