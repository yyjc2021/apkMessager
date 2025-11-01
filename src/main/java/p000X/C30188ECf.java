package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.ECf */
/* loaded from: classes7.dex */
public final class C30188ECf {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public final C50612Kw A00 = C50612Kw.A00(EnumC83273tb.A1u, EnumC83273tb.A1t, EnumC83273tb.A2p, EnumC83273tb.A2r, EnumC83273tb.A2o, EnumC83273tb.A1s, EnumC83273tb.A2q, EnumC83273tb.A2s);

    public static final void A00(CO7 co7, C30188ECf c30188ECf, String str, int i, int i2, int i3, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c30188ECf.A01), C18M.A00(1287));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("thread_id", Long.valueOf(j));
            C62112rg.A07(c62112rgA0A, "event", i);
            c62112rgA0A.A7f("notification_type", C24750yX.A04(str));
            AbstractC93734aB.A1L(c62112rgA0A, "");
            c62112rgA0A.A5q(co7, "surface");
            C62112rg.A07(c62112rgA0A, Property.SYMBOL_Z_ORDER_SOURCE, i3);
            C62112rg.A07(c62112rgA0A, "action", i2);
            c62112rgA0A.Beo();
        }
    }

    public static final boolean A01(C30188ECf c30188ECf, String str) {
        return c30188ECf.A00.contains(EnumC83273tb.A00(str != null ? AbstractC93754aD.A0t(str) : ""));
    }
}
