package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.7b5 */
/* loaded from: classes4.dex */
public final class C158027b5 {
    public static final C5D0 A00(Drawable drawable, String str, int i, int i2) {
        C5D0 c5d0 = new C5D0();
        c5d0.A02 = drawable;
        c5d0.A00 = i;
        c5d0.A01 = i2;
        c5d0.A04 = false;
        c5d0.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5d0;
    }

    public static final C5D0 A01(Drawable drawable, String str, int i, int i2) {
        C5D0 c5d0 = new C5D0();
        c5d0.A02 = drawable;
        c5d0.A00 = i;
        c5d0.A01 = i2;
        c5d0.A04 = true;
        c5d0.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5d0;
    }

    public final C5D0 A02(Context context, String str, int i, int i2) {
        Drawable drawable = context.getDrawable(i);
        C24750yX.A0F(drawable);
        return A01(drawable, str, i2, i);
    }
}
