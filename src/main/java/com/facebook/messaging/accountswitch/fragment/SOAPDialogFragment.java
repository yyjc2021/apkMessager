package com.facebook.messaging.accountswitch.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34130G8h;
import p000X.C85343yH;
import p000X.ECG;

/* loaded from: classes7.dex */
public final class SOAPDialogFragment extends BaseLoadingActionDialogFragment {
    public String A00;
    public String A01;
    public String A02;
    public FbUserSession A03;
    public String A04;
    public final C273418w A06 = C273318u.A00(98431);
    public final C273418w A05 = C273318u.A00(101293);

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public int A1R() {
        return C01932._name_removed__res_0x7f1e0787;
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1S() {
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        A1b(AbstractC22359AkK.A11(resourcesA05, this.A04, 2132029794));
        TextView textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06a2);
        ECG.A1B(textView, this.A09);
        textView.setText(resourcesA05.getString(2132029792));
        A1c(resourcesA05.getString(2132021598));
        A1d(resourcesA05.getString(2132021593));
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1T() {
        String str;
        String str2;
        String str3;
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession != null) {
            String str4 = ((FbUserSessionImpl) fbUserSession).A00;
            C34130G8h c34130G8h = (C34130G8h) C273418w.A0D(this.A05);
            if (this.A03 != null) {
                c34130G8h.A00(str4, this.A02, true);
                FbUserSession fbUserSession2 = this.A03;
                if (fbUserSession2 != null) {
                    String str5 = ((FbUserSessionImpl) fbUserSession2).A01;
                    String str6 = this.A02;
                    if (str6 != null && !str6.equals(str5)) {
                        C85343yH c85343yH = (C85343yH) C273418w.A0D(this.A06);
                        if (this.A03 != null) {
                            String str7 = this.A02;
                            if (str7 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c85343yH.A03(str7);
                        }
                    }
                    if (A1f() || (str = this.A00) == null || str.length() == 0 || (str2 = this.A02) == null || str2.length() == 0 || (str3 = this.A01) == null || str3.length() == 0) {
                        return;
                    }
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("accessToken", this.A00);
                    bundleA0G.putString("soapAccountId", this.A02);
                    bundleA0G.putString("sessionCookies", this.A01);
                    BaseLoadingActionDialogFragment.A0A(this).A02("SOAPDialogFragment");
                    BaseLoadingActionDialogFragment.A0B(this);
                    TraceLogger.broadcastEvent(10000008, 0, null);
                    A1e(AbstractC44809L6o.A00(5), bundleA0G);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1X(Dialog dialog) {
        Bundle bundle = this.mArguments;
        if (bundle == null || !bundle.containsKey("soap_user_name") || !bundle.containsKey("soap_token") || !bundle.containsKey("soap_uid") || !bundle.containsKey("soap_session_cookies")) {
            throw AnonymousClass001.A0T(AbstractC44809L6o.A00(276));
        }
        this.A02 = bundle.getString("soap_uid");
        this.A04 = bundle.getString("soap_user_name");
        this.A00 = bundle.getString("soap_token");
        this.A01 = bundle.getString("soap_session_cookies");
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public boolean A1g(ServiceException serviceException) {
        return false;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_soap";
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2085762106);
        super.onCreate(bundle);
        this.A03 = C18P.A0L(this);
        C0DX.A08(1314625885, iA02);
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        String str = ((FbUserSessionImpl) C18P.A0K()).A00;
        C34130G8h c34130G8h = (C34130G8h) C273418w.A0D(this.A05);
        if (this.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c34130G8h.A00(str, this.A02, false);
        super.onDismiss(dialogInterface);
    }
}
