package com.facebook.quickpromotion.debug;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Set;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.C0RU;
import p000X.C18N;
import p000X.C23Z;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48773Nai;
import p000X.C58342jQ;

/* loaded from: classes9.dex */
public final class QuickPromotionTriggersActivity extends FbPreferenceActivity {
    public FbUserSession A00;
    public final C273418w A01 = C273518x.A00(131098);
    public final C273418w A02 = AbstractC22354AkF.A09();

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        preferenceCategory.setTitle("Active Triggers");
        preferenceScreenA00.addPreference(preferenceCategory);
        C58342jQ c58342jQ = (C58342jQ) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C58342jQ.A01(c58342jQ).A00();
        try {
            Set<InterstitialTrigger> setKeySet = C58342jQ.A09(fbUserSession).keySet();
            C58342jQ.A0M(c58342jQ);
            for (InterstitialTrigger interstitialTrigger : setKeySet) {
                Preference preference = new Preference(this);
                preference.setTitle(C23Z.A0A(interstitialTrigger.A00));
                C48773Nai.A01(preference, this, interstitialTrigger, 12);
                preferenceScreenA00.addPreference(preference);
            }
            PreferenceCategory preferenceCategory2 = new PreferenceCategory(this);
            preferenceCategory2.setTitle("All Triggers");
            preferenceScreenA00.addPreference(preferenceCategory2);
            int i = 0;
            do {
                int i2 = i;
                if (i < 0) {
                    i2 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                }
                InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(i2, (String) null);
                Preference preference2 = new Preference(this);
                preference2.setTitle(C23Z.A0A(interstitialTrigger2.A00));
                C48773Nai.A01(preference2, this, interstitialTrigger2, 12);
                preferenceScreenA00.addPreference(preference2);
                i++;
            } while (i < 10000);
            setPreferenceScreen(preferenceScreenA00);
        } catch (Throwable th) {
            C58342jQ.A0M(c58342jQ);
            throw th;
        }
    }
}
