package com.facebook.messaging.accessibility.settingsurface;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18M;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C62112rg;
import p000X.C6J;
import p000X.D8L;

/* loaded from: classes6.dex */
public final class AccessibilitySettingActivity extends MessengerSettingActivity {
    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setTitle(getString(2132017791));
        A3F();
        A3G(new C6J());
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(this);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        C24750yX.A0G(fbUserSessionA0B, 1);
        D8L d8l = (D8L) AbstractC93734aB.A0L(fbUserSessionA0B, 82387).get();
        C24750yX.A0G(migColorSchemeA0Y, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8l.A00), C18M.A00(1875));
        if (c62112rgA0A.isSampled()) {
            D8L.A01(c62112rgA0A, d8l);
            C62112rg.A07(c62112rgA0A, "setting_value", D8L.A00(migColorSchemeA0Y));
            c62112rgA0A.Beo();
        }
    }
}
