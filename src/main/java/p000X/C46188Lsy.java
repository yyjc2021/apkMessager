package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSO;

/* renamed from: X.Lsy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46188Lsy extends AbstractC46195Lt5 {
    public static final String __redex_internal_original_name = "AccountLoginSSOFragment";
    public FbUserSession A00;
    public NOy A01;
    public boolean A02;
    public final C0M4 A05 = AbstractC44814L6t.A0K(this);
    public final C0M4 A03 = AbstractC44811L6q.A0G();
    public final C0M4 A06 = C271918d.A00(670);
    public final C0M4 A04 = new C27801Bb(this, 49309);
    public final C0M4 A07 = C271918d.A00(16396);
    public final MMk A0B = new C46211LtP(this, 11);
    public final OY4 A0A = new C49551NqS(this, 4);
    public final N1T A08 = new N1T(this);
    public final OZR A09 = new C49550NqR(this, 4);

    public static String A03(C46188Lsy c46188Lsy) {
        int size = ((AccountLoginSegueSSO) ((AbstractC44967LEr) c46188Lsy).A02).A06.size();
        return size > 1 ? "multi_" : size == 1 ? "single_" : "invalid_";
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        NPK npkA0J = AbstractC44810L6p.A0J(this.A03);
        String strA0k = AbstractC10760Rg.A0k(A03(this), "sso_", EnumC46611MHt.A3C.name);
        C62112rg c62112rgA00 = NPK.A00(npkA0J);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, strA0k);
        }
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, null, this.A0B, "auth_password", "auth_password", "passwordCredentials", true);
        NOy.A03(nOy);
        this.A01 = nOy;
        this.A02 = false;
    }
}
