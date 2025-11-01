package com.facebook.ixt.playground;

import android.os.Bundle;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0M4;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1E6;
import p000X.C1OB;
import p000X.C45608Lgp;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C85303yD;
import p000X.ECG;
import p000X.LGU;

/* loaded from: classes9.dex */
public class IXTContentTriggerTestUserActivity extends FbPreferenceActivity {
    public FbUserSession A00;
    public C0M4 A01;

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        this.A01 = ECG.A0B();
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        preferenceCategory.setTitle("TEST USERS");
        preferenceScreenA00.addPreference(preferenceCategory);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45608Lgp.class, null, "TestUsersQuery", null, "fbandroid", null, -1005023046, 0, 934157300L, 934157300L, false, true));
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        C85303yD c85303yDA03 = ((C1OB) C1C7.A04(fbUserSession, 16586)).A03(c84793wtA0F);
        LGU lgu = new LGU(5, this, preferenceCategory, this);
        C0M4 c0m4 = this.A01;
        AnonymousClass066.A00(c0m4);
        C1E6.A0C(c0m4, lgu, c85303yDA03);
        setPreferenceScreen(preferenceScreenA00);
    }
}
