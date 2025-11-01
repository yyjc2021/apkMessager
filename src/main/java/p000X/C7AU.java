package p000X;

import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7AU, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7AU {
    @NeverInline
    public static ColorFilter A00(Integer num, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object objA00 = S0T.A00(num);
            if (objA00 != null) {
                return S0U.A00(objA00, i);
            }
            return null;
        }
        PorterDuff.Mode modeA00 = S2G.A00(num);
        if (modeA00 != null) {
            return new PorterDuffColorFilter(i, modeA00);
        }
        return null;
    }
}
