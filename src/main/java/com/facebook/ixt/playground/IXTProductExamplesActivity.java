package com.facebook.ixt.playground;

import android.os.Bundle;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93754aD;
import p000X.C44989LIa;
import p000X.C48773Nai;
import p000X.LIZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class IXTProductExamplesActivity extends FbPreferenceActivity {
    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        preferenceCategory.setTitle("Templates");
        preferenceScreenA00.addPreference(preferenceCategory);
        PreferenceCategory preferenceCategory2 = new PreferenceCategory(this);
        preferenceCategory2.setTitle("Product Examples");
        preferenceScreenA00.addPreference(preferenceCategory2);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this);
        LIZ liz = new LIZ(this);
        liz.A01 = fbUserSessionA0N;
        liz.A02 = AbstractC22352AkD.A0J(this, 131705);
        liz.A00 = this;
        liz.setTitle("Title Body Template");
        C48773Nai.A00(liz, fbUserSessionA0N, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        preferenceCategory.addPreference(liz);
        C44989LIa c44989LIa = new C44989LIa(this);
        c44989LIa.A01 = fbUserSessionA0N;
        c44989LIa.A02 = AbstractC22352AkD.A0J(this, 131706);
        c44989LIa.A00 = this;
        c44989LIa.setTitle("Sample Warning Screens See Why Trigger");
        C48773Nai.A00(c44989LIa, fbUserSessionA0N, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        preferenceCategory2.addPreference(c44989LIa);
        setPreferenceScreen(preferenceScreenA00);
    }
}
