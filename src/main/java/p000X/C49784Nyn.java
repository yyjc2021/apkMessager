package p000X;

import android.text.TextUtils;

/* renamed from: X.Nyn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49784Nyn implements OWw {
    public final /* synthetic */ NQ6 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public C49784Nyn(NQ6 nq6, String str, String str2) {
        this.A00 = nq6;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // p000X.OWw
    public void CXz(N2X n2x) {
        N36 n36;
        String str = n2x.A05;
        if (str == null || (n36 = n2x.A03) == null) {
            NQ6.A07(this.A00, this.A02, ECF.A1I("Failed to fetch context information"));
            return;
        }
        NQ6 nq6 = this.A00;
        NH0 nh0 = nq6.A0D;
        C48215Mw4 c48215Mw4 = nh0.A09;
        String str2 = c48215Mw4 == null ? null : c48215Mw4.A0f;
        if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
            NQ6.A07(nq6, this.A02, ECF.A1I("The provided context is not a valid context for the current game"));
            return;
        }
        nh0.A0B = n36;
        NH0.A01(nh0, n2x);
        ((C41911Jra) nq6.A06.get()).A03(nq6.A00);
        nh0.A08(this.A01);
        NQ6.A05(nq6, nq6.A0E(), this.A02);
    }

    @Override // p000X.OWw
    public void onFailure(Throwable th) {
        NQ6.A07(this.A00, this.A02, th);
    }
}
