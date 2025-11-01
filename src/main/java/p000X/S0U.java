package p000X;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;

/* loaded from: classes11.dex */
public abstract class S0U {
    public static ColorFilter A00(Object obj, int i) {
        return new BlendModeColorFilter(i, (BlendMode) obj);
    }
}
