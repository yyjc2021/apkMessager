package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TCA {
    public C0M4 A00;
    public InterfaceC76673fl A01;

    public static final TCA A00(C45U c45u) {
        TCA tca = new TCA();
        tca.A00 = new C271918d((InterfaceC76673fl) null, 16826);
        tca.A01 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tca;
    }
}
