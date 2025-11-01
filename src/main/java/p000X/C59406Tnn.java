package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tnn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59406Tnn implements InterfaceC89484Fk {
    public static final /* synthetic */ C59406Tnn A00 = new C59406Tnn();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        MEG meg = (MEG) c49z.A02(MEG.class);
        C57111See c57111See = (C57111See) c49z.A02(C57111See.class);
        Sfu sfu = new Sfu();
        sfu.A01 = meg;
        sfu.A00 = c57111See;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sfu;
    }
}
