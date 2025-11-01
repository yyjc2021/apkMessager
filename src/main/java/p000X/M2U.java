package p000X;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class M2U extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "CustomerSupportMessengerPayPreferences";
    public C48277MyU A00;
    public PreferenceCategory A01;
    public FbUserSession A02;
    public final C0M4 A04 = AbstractC44811L6q.A0E();
    public final C0M4 A03 = AbstractC44814L6t.A0I();

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A02 = AbstractC44815L6u.A0B(this);
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A01 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e065f);
        this.A01.setTitle(2132032955);
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return true;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        this.A01.removeAll();
        PreferenceCategory preferenceCategory = this.A01;
        String strA00 = NOr.A04(this.A03) ? "https://www.facebook.com/help/pay?ref=learn_more" : AbstractC36434HSp.A00(46);
        String string = getString(2132032930);
        String strA002 = C18M.A00(1963);
        Preference preference = new Preference(getContext());
        preference.setLayoutResource(C01932._name_removed__res_0x7f1e060a);
        preference.setTitle(string);
        preference.setOnPreferenceClickListener(new C48770Naf(preference, this, strA002, strA00));
        preferenceCategory.addPreference(preference);
        PreferenceCategory preferenceCategory2 = this.A01;
        String string2 = getString(2132032927);
        String strA003 = C18M.A00(1960);
        Preference preference2 = new Preference(getContext());
        preference2.setLayoutResource(C01932._name_removed__res_0x7f1e060a);
        preference2.setTitle(string2);
        preference2.setOnPreferenceClickListener(new C48770Naf(preference2, this, strA003, "https://m.facebook.com/help/contact/614010102040957"));
        preferenceCategory2.addPreference(preference2);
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
