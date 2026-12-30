package ps.meganet.store;

import androidx.room.*;
import androidx.lifecycle.LiveData;
import java.util.List;

@Dao
public interface ProductDao {
    @Query("SELECT * FROM products ORDER BY id DESC")
    LiveData<List<Product>> all();
    @Query("SELECT * FROM products WHERE id=:id")
    LiveData<Product> find(long id);
    @Insert long insert(Product product);
    @Update int update(Product product);
    @Delete int delete(Product product);
}
