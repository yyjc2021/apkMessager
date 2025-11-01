package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tnf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59398Tnf implements InterfaceC89484Fk {
    public static final /* synthetic */ C59398Tnf A00 = new C59398Tnf();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        C4LU c4luA04 = c49z.A04(PMS.class);
        C57111See c57111See = new C57111See();
        c57111See.A00 = c4luA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57111See;
    }
}
