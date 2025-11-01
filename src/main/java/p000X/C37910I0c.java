package p000X;

import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0c, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37910I0c extends J0H {
    public C40604JKv A00;

    public static C37910I0c A00(Drawable drawable) {
        C40604JKv c40604JKv = new C40604JKv();
        c40604JKv.A00 = drawable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C37910I0c c37910I0c = new C37910I0c();
        c37910I0c.A00 = c40604JKv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37910I0c;
    }
}
