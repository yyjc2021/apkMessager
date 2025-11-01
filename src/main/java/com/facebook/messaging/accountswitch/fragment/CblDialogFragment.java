package com.facebook.messaging.accountswitch.fragment;

import android.os.Bundle;
import com.facebook.auth.credentials.CloudBasedLoginCredentials;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18P;
import p000X.ECG;
import p000X.EnumC46587MGu;
import p000X.EnumC46611MHt;

/* loaded from: classes9.dex */
public final class CblDialogFragment extends BaseLoadingActionDialogFragment {
    public CloudBasedLoginCredentials A00;
    public FbUserSession A01;
    public String A02;
    public boolean A03;

    public static final void A06(CblDialogFragment cblDialogFragment) {
        if (cblDialogFragment.A1f()) {
            return;
        }
        CloudBasedLoginCredentials cloudBasedLoginCredentials = cblDialogFragment.A00;
        if (cloudBasedLoginCredentials == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = cloudBasedLoginCredentials.A01;
        String str2 = cloudBasedLoginCredentials.A02;
        EnumC46587MGu enumC46587MGu = EnumC46587MGu.A01;
        CloudBasedLoginCredentials cloudBasedLoginCredentials2 = new CloudBasedLoginCredentials();
        cloudBasedLoginCredentials2.A01 = str;
        cloudBasedLoginCredentials2.A02 = str2;
        cloudBasedLoginCredentials2.A00 = enumC46587MGu;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("cblCredentials", cloudBasedLoginCredentials2);
        bundleA07.putString("targetUserId", cloudBasedLoginCredentials2.A01);
        cblDialogFragment.A1Y(bundleA07);
        AbstractC44813L6s.A14(cblDialogFragment, BaseLoadingActionDialogFragment.A0A(cblDialogFragment), "CblDialogFragment");
        cblDialogFragment.A1e("auth_switch_accounts_cbl", bundleA07);
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1U() {
        AbstractC44812L6r.A0b(this.A0D).A08(EnumC46611MHt.A0H);
        super.A1U();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_cbl";
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1260569862);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        C0DX.A08(-787186501, iA02);
    }
}
