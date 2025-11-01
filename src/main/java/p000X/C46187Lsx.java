package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Lsx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46187Lsx extends AbstractC46195Lt5 {
    public static final String __redex_internal_original_name = "AccountLoginNewSSOInstagramFragment";
    public FbUserSession A00;
    public NOy A01;
    public final C0M4 A03 = AbstractC44814L6t.A0K(this);
    public final C0M4 A02 = AbstractC44811L6q.A0G();
    public final OY4 A05 = new C49551NqS(this, 2);
    public final MMk A06 = new C46211LtP(this, 5);
    public final C47725MnA A04 = new C47725MnA(this);

    public static void A03(C46187Lsx c46187Lsx, String str) {
        NPK npkA0J = AbstractC44810L6p.A0J(c46187Lsx.A02);
        AnonymousClass066.A00(c46187Lsx.A00);
        String strA0Z = AbstractC10760Rg.A0Z("IG_SSO_", str);
        C62112rg c62112rgA00 = NPK.A00(npkA0J);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, strA0Z);
        }
        View view = c46187Lsx.mView;
        if (view != null) {
            C40986JaG c40986JaGA00 = C40986JaG.A00(view, c46187Lsx.getString(2132033365));
            c40986JaGA00.A03(5);
            c40986JaGA00.A01();
        }
        c46187Lsx.A1b(EnumC46585MGs.A07);
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        AbstractC44810L6p.A0J(this.A02).A0A(EnumC46611MHt.A0r);
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, null, this.A06, "auth_password", "auth_password", "passwordCredentials", true);
        NOy.A03(nOy);
        this.A01 = nOy;
    }
}
