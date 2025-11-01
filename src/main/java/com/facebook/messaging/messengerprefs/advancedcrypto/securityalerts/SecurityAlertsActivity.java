package com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1CO;
import p000X.C1XP;
import p000X.C24750yX;
import p000X.C25704C6b;
import p000X.C25707C6e;
import p000X.C272118f;
import p000X.C27605CyS;
import p000X.C62082rd;
import p000X.C6Q;
import p000X.DOM;

/* loaded from: classes4.dex */
public final class SecurityAlertsActivity extends MessengerSettingActivity {
    public static final PrivacyContext A02;
    public FbUserSession A00;
    public String A01 = "";

    static {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        A02 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    public static final void A1A(C62082rd c62082rd, SecurityAlertsActivity securityAlertsActivity, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(AbstractC22351AkC.A00(400), securityAlertsActivity.A01);
        c62082rd.setArguments(bundleA0G);
        securityAlertsActivity.A3H(c62082rd, z);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof C25707C6e) {
            C25707C6e c25707C6e = (C25707C6e) fragment;
            c25707C6e.A02 = new DOM(this);
            C27605CyS c27605CyS = new C27605CyS();
            c27605CyS.A01 = 2132030666;
            c25707C6e.A05 = c27605CyS.A00();
        }
    }

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C62082rd c25704C6b;
        super.A31(bundle);
        this.A00 = ((C19p) C272118f.A01(66011)).A03(this);
        setTitle(2132030666);
        A3F();
        this.A01 = C18O.A0e();
        AbstractC272018e.A05(68005);
        if (this.A00 != null) {
            if (C1XP.A01()) {
                c25704C6b = new C25707C6e();
            } else if (this.A00 != null) {
                if (!C18N.A1X(C1CO.A08(), 36313789581827740L)) {
                    A3H(new C6Q(), false);
                    setRequestedOrientation(1);
                    return;
                }
                c25704C6b = new C25704C6b();
            }
            A1A(c25704C6b, this, false);
            setRequestedOrientation(1);
            return;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity
    public void A3H(C62082rd c62082rd, boolean z) {
        super.A3H(c62082rd, z);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        C24750yX.A0G(context, 0);
        super.attachBaseContext(context);
    }
}
