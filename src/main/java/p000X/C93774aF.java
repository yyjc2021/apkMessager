package p000X;

import android.app.Activity;
import android.view.Window;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4aF */
/* loaded from: classes4.dex */
public final class C93774aF {
    public static void A00(Activity activity, Window window, int i, int i2) {
        boolean z = !C0BV.A01(i);
        boolean z2 = !C0BV.A01(i2);
        int i3 = z ? 8448 : 256;
        if (z2) {
            i3 |= 16;
        }
        AbstractC43371vR.A00(window, i3);
        C43411vV.A02(window, i);
        AbstractC43401vU.A00(activity, window, i2);
    }

    @NeverInline
    public static void A01(Window window, int i, int i2) {
        boolean z = !C0BV.A01(i);
        boolean z2 = !C0BV.A01(i2);
        int i3 = z ? 8448 : 256;
        if (z2) {
            i3 |= 16;
        }
        C24750yX.A0G(window, 0);
        AbstractC43371vR.A00(window, i3);
        C43411vV.A02(window, i);
        AbstractC43401vU.A03(window, i2);
    }

    @NeverInline
    public void A02(Window window, MigColorScheme migColorScheme) {
        A01(window, migColorScheme.BHB(), migColorScheme.BHB());
    }
}
