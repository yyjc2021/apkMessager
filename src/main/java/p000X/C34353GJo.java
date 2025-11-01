package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.GJo */
/* loaded from: classes7.dex */
public final class C34353GJo {
    public final C273418w A00 = C273318u.A00(99986);

    public static C32679FVv A00(Context context, C33930FyJ c33930FyJ, C32990Fgo c32990Fgo) {
        return ((C34353GJo) c33930FyJ.A00.A00.get()).A01(context, c32990Fgo);
    }

    private C32679FVv A01(Context context, C32990Fgo c32990Fgo) {
        C273418w.A0G(this.A00);
        C32679FVv c32679FVv = new C32679FVv();
        c32679FVv.A01 = c32990Fgo;
        C27791Ba.A00(context, 164047);
        c32679FVv.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32679FVv;
    }
}
