package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.NCk */
/* loaded from: classes9.dex */
public final class C48616NCk {
    public final OVZ A00;
    public static final C48616NCk A01 = new C48616NCk(new O5N());
    public static final C48616NCk A05 = new C48616NCk(new O5R());
    public static final C48616NCk A07 = new C48616NCk(new O5T());
    public static final C48616NCk A06 = new C48616NCk(new O5S());
    public static final C48616NCk A02 = new C48616NCk(new O5O());
    public static final C48616NCk A04 = new C48616NCk(new O5Q());
    public static final C48616NCk A03 = new C48616NCk(new O5P());

    /* JADX WARN: Multi-variable type inference failed */
    public C48616NCk(InterfaceC50488OVa interfaceC50488OVa) {
        O5L o5l;
        if (C48596NBm.A00.get()) {
            O5M o5m = new O5M();
            o5m.A00 = interfaceC50488OVa;
            o5l = o5m;
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            O5K o5k = new O5K();
            o5k.A00 = interfaceC50488OVa;
            o5l = o5k;
        } else {
            O5L o5l2 = new O5L();
            o5l2.A00 = interfaceC50488OVa;
            o5l = o5l2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = o5l;
    }
}
