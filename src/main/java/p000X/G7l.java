package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.core.view.inputmethod.EditorInfoCompat;

/* loaded from: classes7.dex */
public final class G7l {
    public final Context A00 = C18N.A0D();

    public final int A00() {
        DisplayMetrics displayMetricsA08 = C18O.A08(this.A00);
        int iMax = (int) Math.max(displayMetricsA08.heightPixels, displayMetricsA08.widthPixels);
        if (iMax >= 1536) {
            return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        if (iMax >= 872) {
            return 1024;
        }
        return iMax >= 600 ? 720 : 480;
    }
}
