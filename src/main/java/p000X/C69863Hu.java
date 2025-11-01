package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Hu */
/* loaded from: classes2.dex */
public final class C69863Hu {
    public Context A00;
    public InterfaceC76673fl A01;
    public HOL A02;

    public static final C69863Hu A00(C45U c45u) {
        C69863Hu c69863Hu = new C69863Hu();
        Context context = (Context) AbstractC272018e.A06(66026);
        c69863Hu.A00 = context;
        c69863Hu.A02 = (HOL) C28231Dh.A01(context, 16843);
        c69863Hu.A01 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c69863Hu;
    }
}
