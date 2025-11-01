package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Hv */
/* loaded from: classes2.dex */
public final class C69873Hv {
    public Context A00;
    public InterfaceC76673fl A01;
    public HOL A02;

    public static final C69873Hv A00(C45U c45u) {
        C69873Hv c69873Hv = new C69873Hv();
        Context context = (Context) AbstractC272018e.A06(66026);
        c69873Hv.A00 = context;
        c69873Hv.A02 = (HOL) C28231Dh.A01(context, 16843);
        c69873Hv.A01 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c69873Hv;
    }
}
