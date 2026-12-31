package ps.meganet.store;

import android.content.Intent;
import android.os.Looper;
import android.widget.EditText;
import java.util.function.BooleanSupplier;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;
import static org.robolectric.Shadows.shadowOf;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 30)
public class StoreLaunchTest {
    private void awaitUi(BooleanSupplier condition) throws Exception {
        for (int i = 0; i < 200 && !condition.getAsBoolean(); i++) {
            Thread.sleep(25);
            shadowOf(Looper.getMainLooper()).idle();
        }
        assertTrue("Timed out waiting for Room and LiveData", condition.getAsBoolean());
    }

    @Test public void launchAndNavigateOnAndroid11() throws Exception {
        try (var main = Robolectric.buildActivity(MainActivity.class).setup()) {
            MainActivity activity = main.get();
            assertSame(activity.getApplication(), activity.model.getApplication());
            RecyclerView list = activity.findViewById(R.id.list);
            awaitUi(() -> list.getAdapter().getItemCount() == 6);
            activity.findViewById(R.id.toggle).performClick();
            assertTrue(list.getLayoutManager() instanceof GridLayoutManager);
            Intent selected = new Intent(activity, DetailsActivity.class)
                    .putExtra(StoreActivity.ID, list.getAdapter().getItemId(0));
            try (var details = Robolectric.buildActivity(DetailsActivity.class, selected).setup();
                 var edit = Robolectric.buildActivity(EditActivity.class).setup()) {
                assertSame(activity.getApplication(), details.get().model.getApplication());
                assertSame(activity.getApplication(), edit.get().model.getApplication());
                awaitUi(() -> details.get().findViewById(R.id.content).isShown());
                EditActivity form = edit.get();
                form.text(R.id.name, "Sample Router");
                form.text(R.id.amount, "125.50");
                form.text(R.id.description, "Android 11 test");
                form.findViewById(R.id.save).performClick();
                awaitUi(() -> form.isFinishing() && list.getAdapter().getItemCount() == 7);
                EditText search = activity.findViewById(R.id.search);
                search.setText("Sample Router");
                assertEquals(1, list.getAdapter().getItemCount());
                assertEquals(12550L, activity.model.products.getValue().get(0).cents);
            }
        }
    }
}
