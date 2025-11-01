package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G3B {
    public C186188pa A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public volatile boolean A03;

    public static final G3B A00(Object obj) {
        G3B g3b = new G3B();
        g3b.A00 = (C186188pa) AbstractC272018e.A05(141);
        g3b.A02 = new C28919Diu(obj, g3b, 1);
        g3b.A01 = new C28919Diu(obj, g3b, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g3b;
    }
}
