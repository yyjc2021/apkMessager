package p000X;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.orca.R$layout.C01932;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class M2S extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "PaymentReminderPreferenceFragment";
    public C48277MyU A00;
    public PreferenceCategory A01;
    public final C0M4 A02 = C271918d.A00(68409);

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A01 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e065f);
        this.A01.setTitle(2132030286);
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        this.A02.get();
        return false;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        this.A01.removeAll();
        PreferenceCategory preferenceCategory = this.A01;
        Preference preferenceA0J = LT4.A0J(this);
        preferenceA0J.setTitle(2132030288);
        preferenceA0J.setKey(__redex_internal_original_name);
        C48772Nah.A01(preferenceA0J, this, 7);
        preferenceCategory.addPreference(preferenceA0J);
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
        this.A00 = c48277MyU;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }
}
