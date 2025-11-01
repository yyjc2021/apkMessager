package p000X;

/* renamed from: X.4Ui */
/* loaded from: classes3.dex */
public final class C4Ui {
    public static final void A00(C4SL c4sl, String str, String str2, String str3, String str4) {
        Long lA0g;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1084));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("ad_id", Long.valueOf((str3 == null || (lA0g = AbstractC18180ln.A0g(str3)) == null) ? 0L : lA0g.longValue()));
            Long lA0g2 = AbstractC18180ln.A0g(str);
            c62112rgA0A.A6X("page_id", Long.valueOf(lA0g2 != null ? lA0g2.longValue() : 0L));
            AbstractC76803hP.A0S(c4sl, c62112rgA0A, str2);
            c62112rgA0A.A7f(ECE.A00(418), str4);
            c62112rgA0A.Beo();
        }
    }
}
