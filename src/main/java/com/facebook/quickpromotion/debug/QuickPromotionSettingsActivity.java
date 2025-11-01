package com.facebook.quickpromotion.debug;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import p000X.AbstractC120575mF;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C119265jm;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48772Nah;
import p000X.C48773Nai;
import p000X.ECI;
import p000X.InterfaceC50468OUf;
import p000X.InterfaceC58382jU;
import p000X.MZ8;
import p000X.NOi;

/* loaded from: classes9.dex */
public final class QuickPromotionSettingsActivity extends FbPreferenceActivity {
    public FbUserSession A00;
    public Map A01;
    public Executor A02;
    public final C273418w A04 = C18N.A0L();
    public final C273418w A06 = C273318u.A01(this, 131668);
    public final C273418w A05 = AbstractC22354AkF.A0C();
    public final C273418w A03 = C273518x.A00(49301);
    public final NOi A07 = new NOi();

    public static final void A05(FbUserSession fbUserSession, QuickPromotionSettingsActivity quickPromotionSettingsActivity) {
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(quickPromotionSettingsActivity);
        Preference preference = new Preference(quickPromotionSettingsActivity);
        preference.setTitle("Global Filter Options");
        preference.setIntent(C18N.A0E(quickPromotionSettingsActivity, QuickPromotionFiltersActivity.class));
        preferenceScreenA00.addPreference(preference);
        Preference preference2 = new Preference(quickPromotionSettingsActivity);
        preference2.setTitle("Triggers Firing Page");
        preference2.setSummary("Tapping a trigger will show the eligible QP Interstitial");
        preference2.setIntent(C18N.A0E(quickPromotionSettingsActivity, QuickPromotionTriggersActivity.class));
        preferenceScreenA00.addPreference(preference2);
        PreferenceCategory preferenceCategory = new PreferenceCategory(quickPromotionSettingsActivity);
        preferenceScreenA00.addPreference(preferenceCategory);
        preferenceCategory.setTitle("Refresh & Reset");
        C272118f.A01(68431);
        Preference preference3 = new Preference(quickPromotionSettingsActivity);
        preference3.setTitle("Reset All NXX Counters");
        preference3.setOnPreferenceClickListener(new C48773Nai(fbUserSession, quickPromotionSettingsActivity, 9));
        preferenceScreenA00.addPreference(preference3);
        Preference preference4 = new Preference(quickPromotionSettingsActivity);
        C48772Nah.A01(preference4, quickPromotionSettingsActivity, 13);
        preference4.setTitle("Refresh Quick Promotion Data");
        preferenceScreenA00.addPreference(preference4);
        Preference preference5 = new Preference(quickPromotionSettingsActivity);
        preference5.setTitle("Reset Interstitial and Action Delays");
        preference5.setOnPreferenceClickListener(new C48773Nai(fbUserSession, quickPromotionSettingsActivity, 10));
        preferenceScreenA00.addPreference(preference5);
        Preference preference6 = new Preference(quickPromotionSettingsActivity);
        preference6.setTitle("Reset All Force Modes to Default");
        preference6.setOnPreferenceClickListener(new C48773Nai(fbUserSession, quickPromotionSettingsActivity, 11));
        preferenceScreenA00.addPreference(preference6);
        quickPromotionSettingsActivity.setPreferenceScreen(preferenceScreenA00);
    }

    public static final void A06(QuickPromotionSettingsActivity quickPromotionSettingsActivity, QuickPromotionDefinition.FilterClause filterClause) {
        Iterator<QuickPromotionDefinition.ContextualFilter> it = filterClause.filters.iterator();
        while (it.hasNext()) {
            Object objA00 = ((C119265jm) C273418w.A0D(quickPromotionSettingsActivity.A03)).A00(it.next().type);
            if (objA00 instanceof InterfaceC50468OUf) {
                ((InterfaceC50468OUf) objA00).Cry();
            }
        }
        Iterator<QuickPromotionDefinition.FilterClause> it2 = filterClause.clauses.iterator();
        while (it2.hasNext()) {
            A06(quickPromotionSettingsActivity, it2.next());
        }
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        this.A00 = AbstractC22360AkL.A0J(this, this.A05);
        this.A02 = ECI.A17();
        MZ8 mz8 = (MZ8) AbstractC272018e.A07(this, 16989);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator it = mz8.A01().iterator();
        while (true) {
            if (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    break;
                }
                InterfaceC58382jU interfaceC58382jUA00 = mz8.A00(fbUserSession, strA0h);
                if (interfaceC58382jUA00 instanceof AbstractC120575mF) {
                    AbstractC120575mF abstractC120575mF = (AbstractC120575mF) interfaceC58382jUA00;
                    builderA0O.put(abstractC120575mF.A04(), abstractC120575mF.AuD());
                }
            } else {
                this.A01 = builderA0O.build();
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    A05(fbUserSession2, this);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
