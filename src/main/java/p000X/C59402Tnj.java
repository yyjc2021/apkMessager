package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tnj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59402Tnj implements InterfaceC89484Fk {
    public static final /* synthetic */ C59402Tnj A00 = new C59402Tnj();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        C4LU c4luA04 = c49z.A04(Sfs.class);
        Sft sft = new Sft();
        sft.A01 = AbstractC205089oA.class;
        sft.A00 = c4luA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sft;
    }
}
