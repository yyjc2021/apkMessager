package p000X;

/* renamed from: X.1Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30471Nz {
    public final C273418w A00 = C273518x.A00(65663);
    public final C28051Cd A01;

    public C30471Nz(String str) {
        C28051Cd c28051Cd = (C28051Cd) C28991He.A16.getValue();
        if (str != null) {
            C4JC c4jcA06 = c28051Cd.A06(str);
            C24750yX.A0C(c4jcA06);
            c28051Cd = (C28051Cd) c4jcA06;
        }
        this.A01 = c28051Cd;
    }

    public String A00(String str) {
        String strBGH = C273418w.A0B(this.A00).BGH(C18O.A0K(this.A01, str));
        if (strBGH == null) {
            return null;
        }
        return strBGH;
    }

    public void A01(String str, String str2) {
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.CkF(C18O.A0K(this.A01, str), str2);
        c48cA0A.commit();
    }
}
