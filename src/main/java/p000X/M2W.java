package p000X;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class M2W extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "ManageFacebookPayInfoPreference";
    public PreferenceCategory A00;
    public C48277MyU A01;
    public String A02;
    public boolean A03;
    public FbUserSession A04;
    public final C0M4 A06 = ECF.A0V(this, 98758);
    public final C0M4 A05 = AbstractC44814L6t.A0I();

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A04 = ECJ.A09(this);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        String string = bundle2.getString("session_id");
        AnonymousClass066.A00(string);
        this.A02 = string;
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A00 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e065f);
        this.A00.setTitle(2132032935);
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        FYH fyh = (FYH) this.A06.get();
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        C24750yX.A0G(fbUserSession, 0);
        if (!AbstractC85763z2.A02(fyh.A02)) {
            C273418w.A0G(fyh.A01);
            fyh.A02 = C1O9.A02(fbUserSession).A06(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45645Lhf.class, null, "FBPayHubMenuQuery", null, "fbandroid", null, -2142341373, 0, 3909699580L, 3909699580L, false, true)));
        }
        return L7T.A00(fyh.A02, MjM.A00, 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
    @Override // p000X.InterfaceC50557OYl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
        boolean z;
        C46958MYc c46958MYc = (C46958MYc) obj;
        if (c46958MYc != null) {
            z = c46958MYc.A00;
        }
        this.A03 = z;
        this.A00.removeAll();
        PreferenceCategory preferenceCategory = this.A00;
        Preference preferenceA0J = LT4.A0J(this);
        this.A05.get();
        preferenceA0J.setTitle(NOr.A03() ? 2132025306 : 2132022695);
        C48772Nah.A01(preferenceA0J, this, 4);
        preferenceCategory.addPreference(preferenceA0J);
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
        this.A01 = c48277MyU;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }
}
