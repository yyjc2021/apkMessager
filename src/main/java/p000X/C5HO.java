package p000X;

/* renamed from: X.5HO, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5HO {
    public static C5HQ A00(U8X u8x, U8Y u8y, C30421Nt c30421Nt, InterfaceC60103U8d interfaceC60103U8d) {
        final C5HP c5hp = new C5HP(u8x, c30421Nt, interfaceC60103U8d);
        c5hp.CWH();
        C1070150w c1070150w = new C1070150w(u8y, c5hp);
        c30421Nt.A01.A00(c1070150w);
        C5HQ c5hq = new C5HQ(c1070150w, c30421Nt);
        u8y.Ct3(c30421Nt.A00, new Runnable() { // from class: X.5HR
            public static final String __redex_internal_original_name = "SelectorSubscriber$1";

            @Override // java.lang.Runnable
            public void run() {
                c5hp.CWH();
            }
        });
        return c5hq;
    }
}
