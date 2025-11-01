package com.facebook.debug.saddataoverlay;

import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC48601NBr;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C10E;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1KD;
import p000X.C1KE;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C46456M2l;
import p000X.C48764NaZ;
import p000X.C48772Nah;
import p000X.C61662qv;
import p000X.ECF;
import p000X.ECG;
import p000X.L77;
import p000X.LIM;

/* loaded from: classes9.dex */
public final class SadDataOverlaySettingsActivity extends FbPreferenceActivity {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public L77 A05;
    public C0M4 A06;
    public Set A07;

    public static final void A05(PreferenceCategory preferenceCategory, SadDataOverlaySettingsActivity sadDataOverlaySettingsActivity) {
        String str;
        C0M4 c0m4 = sadDataOverlaySettingsActivity.A03;
        if (c0m4 == null) {
            str = "sadDataOverlayUtils";
        } else {
            C1KD c1kd = (C1KD) c0m4.get();
            FbUserSession fbUserSession = sadDataOverlaySettingsActivity.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                LinkedHashMap linkedHashMapA00 = c1kd.A00(fbUserSession);
                Set set = sadDataOverlaySettingsActivity.A07;
                if (set != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        for (C61662qv c61662qv : ((C1KE) it.next()).A00()) {
                            C28051Cd c28051CdA00 = AbstractC48601NBr.A00(c61662qv);
                            Preference preference = new Preference(sadDataOverlaySettingsActivity);
                            preference.setDefaultValue(0);
                            preference.setKey(c28051CdA00.A01());
                            String str2 = c61662qv.A02;
                            C0M4 c0m42 = sadDataOverlaySettingsActivity.A01;
                            if (c0m42 == null) {
                                str = "fbSharedPreferences";
                            } else {
                                preference.setTitle(AbstractC10760Rg.A0h(str2, ": ", C18N.A0Q(c0m42).Atr(c28051CdA00, 0)));
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(c61662qv.A01);
                                sbA0k.append(" (Threshold: ");
                                preference.setSummary(AnonymousClass001.A0a(linkedHashMapA00.get(str2), sbA0k));
                                C48772Nah.A01(preference, sadDataOverlaySettingsActivity, 1);
                                preferenceCategory.addPreference(preference);
                            }
                        }
                    }
                    return;
                }
                str = "sadDataOverlayTagSetProviders";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        String str;
        super.A0F(bundle);
        this.A05 = (L77) C272118f.A01(65777);
        this.A04 = AbstractC22354AkF.A09();
        Set setA0A = AbstractC272018e.A0A(98);
        C24750yX.A0C(setA0A);
        this.A07 = setA0A;
        this.A06 = ECG.A0O(this);
        this.A02 = C273518x.A00(132312);
        this.A01 = C18N.A0L();
        this.A03 = C273518x.A00(131159);
        this.A00 = AbstractC22361AkM.A0B(this);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        setPreferenceScreen(preferenceScreenA00);
        C24750yX.A0F(preferenceScreenA00);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        preferenceCategory.setTitle(2132024299);
        preferenceScreenA00.addPreference(preferenceCategory);
        C46456M2l c46456M2l = new C46456M2l(this);
        c46456M2l.setTitle(2132024352);
        c46456M2l.setSummary(2132024353);
        c46456M2l.A01(AbstractC48601NBr.A00);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            str = "sadDataOverlayUtils";
        } else {
            c0m4.get();
            if (this.A00 == null) {
                str = "fbUserSession";
            } else {
                c46456M2l.setDefaultValue(Boolean.valueOf(AnonymousClass001.A1N(C18N.A1X(C1CO.A08(), 36317431706300938L) ? 1 : 0)));
                C48764NaZ.A00(c46456M2l, preferenceCategory, this, 1);
                LIM lim = new LIM(this);
                lim.setTitle(2132024354);
                lim.setSummary(2132024356);
                lim.setKey(AbstractC48601NBr.A01.A01());
                preferenceCategory.addPreference(lim);
                PreferenceCategory preferenceCategory2 = new PreferenceCategory(this);
                preferenceCategory2.setTitle(2132024300);
                preferenceScreenA00.addPreference(preferenceCategory2);
                A05(preferenceCategory2, this);
                L77 l77 = this.A05;
                if (l77 == null) {
                    str = "runtimePermissionsUtil";
                } else {
                    if (l77.A0B()) {
                        return;
                    }
                    C0M4 c0m42 = this.A06;
                    if (c0m42 == null) {
                        str = "toaster";
                    } else {
                        AbstractC22355AkG.A1V(ECF.A10(c0m42), "Need to give permission to draw overlay first");
                        C0M4 c0m43 = this.A04;
                        if (c0m43 == null) {
                            str = "secureContextHelper";
                        } else {
                            C10E c10e = (C10E) AbstractC36435HSq.A10(c0m43).A01.get();
                            L77 l772 = this.A05;
                            if (l772 != null) {
                                c10e.A0A(this, l772.A01(true), 1338);
                                return;
                            }
                            str = "runtimePermissionsUtil";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1338 || i2 == -1) {
            return;
        }
        finish();
    }
}
