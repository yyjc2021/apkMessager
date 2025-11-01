package com.facebook.ixt.playground;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import java.io.IOException;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.C0DX;
import p000X.C18N;
import p000X.C1C7;
import p000X.C48773Nai;
import p000X.DEO;
import p000X.ECK;
import p000X.LIX;
import p000X.LIY;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class IXTTriggerPlaygroundActivity extends FbPreferenceActivity {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        getListView().setDivider(null);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        preferenceCategory.setTitle("SERVER DRIVEN EXPERIENCE");
        preferenceScreenA00.addPreference(preferenceCategory);
        PreferenceCategory preferenceCategory2 = new PreferenceCategory(this);
        preferenceCategory2.setTitle("API EXAMPLES");
        preferenceScreenA00.addPreference(preferenceCategory2);
        PreferenceCategory preferenceCategory3 = new PreferenceCategory(this);
        preferenceCategory3.setTitle("PRODUCTS");
        preferenceScreenA00.addPreference(preferenceCategory3);
        FbUserSession fbUserSession = this.A00;
        LIY liy = new LIY(this);
        liy.A01 = fbUserSession;
        liy.A02 = ECK.A0N();
        liy.A00 = this;
        liy.setTitle("IXT Publisher Test");
        liy.setOnPreferenceClickListener(new DEO(0, fbUserSession, liy, C1C7.A04(fbUserSession, 131298)));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        preferenceCategory.addPreference(liy);
        Preference preference = new Preference(this);
        preference.setTitle("More Examples");
        preference.setIntent(C18N.A0E(this, IXTProductExamplesActivity.class));
        preferenceCategory3.addPreference(preference);
        FbUserSession fbUserSession2 = this.A00;
        LIX lix = new LIX(this);
        lix.A01 = fbUserSession2;
        lix.A02 = AbstractC22352AkD.A0J(this, 131705);
        lix.A00 = this;
        lix.setTitle("Default API");
        C48773Nai.A00(lix, fbUserSession2, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        preferenceCategory2.addPreference(lix);
        Preference preference2 = new Preference(this);
        preference2.setTitle("Content API");
        preference2.setIntent(C18N.A0E(this, IXTContentTriggerTestUserActivity.class));
        preferenceCategory2.addPreference(preference2);
        setPreferenceScreen(preferenceScreenA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        int iA00 = C0DX.A00(1021236286);
        super.onCreate(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        C0DX.A07(-303866466, iA00);
    }
}
