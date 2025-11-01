package com.facebook.messaging.accountswitch.fragment;

import android.content.Intent;
import android.os.Bundle;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C272118f;
import p000X.C34368GKe;
import p000X.C34425GQr;
import p000X.C39511nr;
import p000X.EnumC46611MHt;
import p000X.NjO;

/* loaded from: classes9.dex */
public final class SsoDialogFragment extends BaseLoadingActionDialogFragment {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public final NjO A05 = (NjO) C272118f.A01(131563);
    public final C39511nr A06 = (C39511nr) C272118f.A01(67322);

    public static final void A06(SsoDialogFragment ssoDialogFragment) {
        if (ssoDialogFragment.A1f()) {
            return;
        }
        String str = ssoDialogFragment.A00;
        if (str == null || str.length() == 0) {
            A08(ssoDialogFragment);
            AbstractC44812L6r.A0b(ssoDialogFragment.A0D).A0H(EnumC46611MHt.A3X, ssoDialogFragment.A01);
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("accessToken", ssoDialogFragment.A00);
        bundleA0G.putString("targetUserId", ssoDialogFragment.A01);
        ssoDialogFragment.A1Y(bundleA0G);
        AbstractC44813L6s.A14(ssoDialogFragment, BaseLoadingActionDialogFragment.A0A(ssoDialogFragment), "SsoDialogFragment");
        ssoDialogFragment.A1e("auth_switch_accounts_sso", bundleA0G);
    }

    public static final void A08(SsoDialogFragment ssoDialogFragment) {
        C34425GQr c34425GQr = ssoDialogFragment.A08;
        if (c34425GQr != null) {
            C34368GKe c34368GKe = ssoDialogFragment.A07;
            if (c34368GKe == null) {
                throw AnonymousClass001.A0O();
            }
            Intent intentA06 = AbstractC44815L6u.A06(c34368GKe, "mswitch_accounts_sso");
            intentA06.putExtra("name", ssoDialogFragment.A02);
            intentA06.putExtra("user_id", ssoDialogFragment.A01);
            c34425GQr.A05(intentA06);
        }
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1U() {
        super.A1U();
        AbstractC44812L6r.A0b(this.A0D).A0H(EnumC46611MHt.A3S, this.A01);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_sso";
    }
}
