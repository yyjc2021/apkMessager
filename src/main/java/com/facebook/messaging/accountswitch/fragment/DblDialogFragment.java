package com.facebook.messaging.accountswitch.fragment;

import android.os.Bundle;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dbllite.data.DblLiteCredentials;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18P;
import p000X.ECG;
import p000X.EnumC46588MGv;
import p000X.EnumC46611MHt;

/* loaded from: classes9.dex */
public final class DblDialogFragment extends BaseLoadingActionDialogFragment {
    public FbUserSession A00;
    public DblLiteCredentials A01;
    public String A02;
    public boolean A03;

    public static final void A06(DblDialogFragment dblDialogFragment) {
        if (dblDialogFragment.A1f()) {
            return;
        }
        DblLiteCredentials dblLiteCredentials = dblDialogFragment.A01;
        if (dblLiteCredentials == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = dblLiteCredentials.userId;
        String str2 = dblLiteCredentials.nonce;
        EnumC46588MGv enumC46588MGv = EnumC46588MGv.A01;
        DeviceBasedLoginCredentials deviceBasedLoginCredentials = new DeviceBasedLoginCredentials();
        deviceBasedLoginCredentials.A01 = str;
        deviceBasedLoginCredentials.A02 = str2;
        deviceBasedLoginCredentials.A03 = "";
        deviceBasedLoginCredentials.A00 = enumC46588MGv;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("dblCredentials", deviceBasedLoginCredentials);
        bundleA07.putString("targetUserId", deviceBasedLoginCredentials.A01);
        dblDialogFragment.A1Y(bundleA07);
        AbstractC44813L6s.A14(dblDialogFragment, BaseLoadingActionDialogFragment.A0A(dblDialogFragment), "DblDialogFragment");
        dblDialogFragment.A1e("auth_switch_accounts_dbl", bundleA07);
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1U() {
        super.A1U();
        AbstractC44812L6r.A0b(this.A0D).A0H(EnumC46611MHt.A3N, this.A02);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_dbl";
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-417139641);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(-1069554689, iA02);
    }
}
