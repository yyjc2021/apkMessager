package p000X;

/* renamed from: X.Jjb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41559Jjb {
    public static final C273418w A01 = AbstractC93734aB.A0X();
    public static final C273418w A02 = C273518x.A00(115177);
    public static final C273418w A00 = C273318u.A00(65997);

    public static final void A00(EnumC40073Izn enumC40073Izn, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(A01), C18M.A00(2259));
        Long lA0g = AbstractC18180ln.A0g(((C36881iW) C273418w.A0D(A00)).A09(C36881iW.A02()));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC40073Izn, "event");
            c62112rgA0A.A7f("client_upsell_session_id", "");
            c62112rgA0A.A0E("is_carrier_id_overridden");
            c62112rgA0A.A6X("carrier_id", lA0g);
            c62112rgA0A.A7f("extra", str2);
            c62112rgA0A.A7f("feature_key", str);
            c62112rgA0A.Beo();
        }
    }
}
