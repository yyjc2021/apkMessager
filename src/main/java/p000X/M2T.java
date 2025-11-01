package p000X;

import android.os.Bundle;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class M2T extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "SharedPaymentsEntrypointPayPreferences";
    public FbUserSession A00;
    public Preference A01;
    public final C0M4 A02 = C271818c.A00(49324);
    public final C0M4 A03 = C271818c.A00(32774);

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = AbstractC44815L6u.A0B(this);
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        Preference preference = this.A01;
        if (preference != null) {
            return preference;
        }
        Preference preference2 = new Preference(requireContext());
        preference2.setLayoutResource(C01932._name_removed__res_0x7f1e071b);
        preference2.setTitle(AbstractC93744aC.A05(this).getString(2132029986));
        C48772Nah.A01(preference2, this, 10);
        this.A01 = preference2;
        return preference2;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return getContext() != null;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        return C1FJ.A01;
    }

    @Override // p000X.InterfaceC50557OYl
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }
}
