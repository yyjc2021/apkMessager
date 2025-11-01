package com.facebook.messaging.accountswitch.fragment;

import android.os.Bundle;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.EnumC46611MHt;

/* loaded from: classes9.dex */
public final class IGSSODialogFragment extends BaseLoadingActionDialogFragment {
    public LinkedFbUserFromIgSessionInfo A00;
    public FbUserSession A01;
    public final C273418w A02 = C273318u.A00(132363);

    public static final void A06(IGSSODialogFragment iGSSODialogFragment) {
        AbstractC44812L6r.A0b(iGSSODialogFragment.A02).A0A(EnumC46611MHt.A0h);
        if (iGSSODialogFragment.A1f()) {
            return;
        }
        Integer num = C0RG.A03;
        LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = iGSSODialogFragment.A00;
        if (linkedFbUserFromIgSessionInfo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Bundle bundleA07 = AbstractC44814L6t.A07(new PasswordCredentials(linkedFbUserFromIgSessionInfo.A02, num, linkedFbUserFromIgSessionInfo.A01));
        iGSSODialogFragment.A1Y(bundleA07);
        AbstractC44813L6s.A14(iGSSODialogFragment, BaseLoadingActionDialogFragment.A0A(iGSSODialogFragment), "IGSSODialogFragment");
        iGSSODialogFragment.A1e("auth_switch_accounts", bundleA07);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_ig_sso";
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-816516844);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        C0DX.A08(73398797, iA02);
    }
}
