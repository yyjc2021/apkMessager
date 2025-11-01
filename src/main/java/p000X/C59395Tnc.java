package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tnc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59395Tnc implements InterfaceC89484Fk {
    public static final /* synthetic */ C59395Tnc A00 = new C59395Tnc();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        TS2 ts2 = (TS2) c49z.A02(TS2.class);
        C47881Mpq c47881Mpq = new C47881Mpq();
        c47881Mpq.A00 = ts2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c47881Mpq;
    }
}
