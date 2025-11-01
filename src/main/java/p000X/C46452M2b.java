package p000X;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.SwitchPreference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.M2b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46452M2b extends LT4 implements InterfaceC50557OYl {
    public static final ImmutableMap A06 = ImmutableMap.m425of((Object) EnumC46641MIx.MFS_PH, (Object) Country.A00(null, "PH"), (Object) EnumC46641MIx.MFS_PE, (Object) Country.A00(null, "PE"));
    public static final String __redex_internal_original_name = "PrimaryProductMessengerPayPreferences";
    public PreferenceCategory A00;
    public FbUserSession A01;
    public C48277MyU A02;
    public final Preference.OnPreferenceClickListener A03 = new C48772Nah(this, 8);
    public final NjN A05 = AbstractC44814L6t.A0b();
    public final C0M4 A04 = ECK.A0N();

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = ECJ.A09(this);
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A00 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e0661);
        this.A00.setTitle(2132032933);
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return false;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        NjN njN = this.A05;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        return L7T.A00(njN.A07(fbUserSession, null), njN, 44);
    }

    @Override // p000X.InterfaceC50557OYl
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
        LocaleMember localeMember = (LocaleMember) obj;
        this.A00.removeAll();
        if (localeMember != null) {
            for (EnumC46641MIx enumC46641MIx : EnumC46641MIx.values()) {
                if (enumC46641MIx != EnumC46641MIx.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) {
                    SwitchPreference switchPreference = new SwitchPreference(getContext());
                    switchPreference.setOnPreferenceClickListener(this.A03);
                    String string = enumC46641MIx.toString();
                    switchPreference.setTitle(string);
                    switchPreference.getExtras().putString("product", string);
                    ImmutableMap immutableMap = A06;
                    if (immutableMap.containsKey(enumC46641MIx)) {
                        string = LocaleMember.A01((LocaleMember) immutableMap.get(enumC46641MIx));
                    }
                    switchPreference.setChecked(LocaleMember.A01(localeMember).equals(string));
                    this.A00.addPreference(switchPreference);
                }
            }
        }
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
        this.A02 = c48277MyU;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }
}
