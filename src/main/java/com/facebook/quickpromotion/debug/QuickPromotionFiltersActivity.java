package com.facebook.quickpromotion.debug;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import p000X.AbstractC121185nL;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1BN;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C48056Msq;
import p000X.C48768Nad;
import p000X.C48772Nah;
import p000X.C50194OGc;
import p000X.C7ZJ;

/* loaded from: classes9.dex */
public final class QuickPromotionFiltersActivity extends FbPreferenceActivity {
    public FbUserSession A00;
    public final C273418w A01 = C18N.A0L();

    public static final void A05(QuickPromotionFiltersActivity quickPromotionFiltersActivity) {
        C48056Msq c48056Msq = (C48056Msq) C272118f.A01(131682);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(quickPromotionFiltersActivity);
        Preference preference = new Preference(quickPromotionFiltersActivity);
        preference.setTitle("Reset All Overrides to Default");
        C48772Nah.A01(preference, quickPromotionFiltersActivity, 12);
        preferenceScreenA00.addPreference(preference);
        PreferenceCategory preferenceCategory = new PreferenceCategory(quickPromotionFiltersActivity);
        preferenceScreenA00.addPreference(preferenceCategory);
        preferenceCategory.setTitle("Filters");
        if (c48056Msq == null) {
            throw AnonymousClass001.A0O();
        }
        for (QuickPromotionDefinition.ContextualFilter.Type type : C50194OGc.A00(((C7ZJ) C273418w.A0D(c48056Msq.A00)).A00(), 15)) {
            C1BN.A09();
            Preference preference2 = new Preference(quickPromotionFiltersActivity);
            preference2.setTitle(type.name());
            preference2.setSummary(c48056Msq.A02[C18N.A05(c48056Msq.A01, AbstractC121185nL.A00(type))].filterStateCaption);
            preference2.setOnPreferenceClickListener(new C48768Nad(c48056Msq, quickPromotionFiltersActivity, type));
            preferenceScreenA00.addPreference(preference2);
        }
        quickPromotionFiltersActivity.setPreferenceScreen(preferenceScreenA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        A05(this);
    }
}
