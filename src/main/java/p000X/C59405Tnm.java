package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tnm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59405Tnm implements InterfaceC89484Fk {
    public static final /* synthetic */ C59405Tnm A00 = new C59405Tnm();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        TS2 ts2 = (TS2) c49z.A02(TS2.class);
        MEG meg = new MEG();
        meg.A00 = ts2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return meg;
    }
}
