package p000X;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;

/* renamed from: X.609, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class AnonymousClass609 {
    public static final ThreadLocal A00 = new ThreadLocal();

    public static void A00(Paint paint, Integer num) {
        PorterDuff.Mode modeA00;
        PorterDuffXfermode porterDuffXfermode = null;
        porterDuffXfermode = null;
        if (Build.VERSION.SDK_INT >= 29) {
            C60A.A00(paint, num != null ? S0T.A00(num) : null);
            return;
        }
        if (num != null && (modeA00 = S2G.A00(num)) != null) {
            porterDuffXfermode = new PorterDuffXfermode(modeA00);
        }
        paint.setXfermode(porterDuffXfermode);
    }
}
