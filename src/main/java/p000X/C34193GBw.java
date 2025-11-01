package p000X;

/* renamed from: X.GBw */
/* loaded from: classes7.dex */
public final class C34193GBw {
    public final C273418w A00 = C18N.A0L();

    public final String A00() {
        String strBGH = C273418w.A0B(this.A00).BGH(GI1.A0L);
        return strBGH == null ? "ALLOW" : strBGH;
    }

    public final void A01(boolean z) {
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.CkF(GI1.A0L, 1 - (z ? C0RG.A01 : C0RG.A0C).intValue() != 0 ? "DENY" : "ALLOW");
        c48cA0A.commit();
    }
}
