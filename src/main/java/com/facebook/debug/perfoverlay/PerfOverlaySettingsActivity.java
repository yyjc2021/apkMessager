package com.facebook.debug.perfoverlay;

import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C10E;
import p000X.C1KA;
import p000X.C23943BRu;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C3LF;
import p000X.C46456M2l;
import p000X.C48763NaY;
import p000X.ECF;
import p000X.ECG;
import p000X.L77;

/* loaded from: classes9.dex */
public final class PerfOverlaySettingsActivity extends FbPreferenceActivity {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public L77 A03;
    public Set A04;
    public C0M4 A05;

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        String str;
        super.A0F(bundle);
        this.A03 = (L77) C272118f.A01(65777);
        this.A02 = AbstractC22354AkF.A09();
        Set setA0A = AbstractC272018e.A0A(374);
        C24750yX.A0C(setA0A);
        this.A04 = setA0A;
        this.A05 = ECG.A0O(this);
        this.A01 = C273518x.A00(67640);
        this.A00 = AbstractC22361AkM.A0B(this);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        setPreferenceScreen(preferenceScreenA00);
        C24750yX.A0F(preferenceScreenA00);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        preferenceCategory.setTitle(2132024292);
        preferenceScreenA00.addPreference(preferenceCategory);
        C46456M2l c46456M2l = new C46456M2l(this);
        c46456M2l.setTitle(2132024341);
        c46456M2l.setSummary(2132024342);
        C28051Cd c28051Cd = C1KA.A00;
        c46456M2l.A01(c28051Cd);
        c46456M2l.setDefaultValue(false);
        FbPreferenceActivity.A03(c46456M2l, preferenceCategory, this, 0);
        PreferenceCategory preferenceCategory2 = new PreferenceCategory(this);
        preferenceCategory2.setTitle(2132024293);
        preferenceScreenA00.addPreference(preferenceCategory2);
        preferenceCategory2.setDependency(c28051Cd.A01());
        preferenceCategory2.setShouldDisableView(true);
        Set set = this.A04;
        if (set == null) {
            str = "perfOverlayTagSetProviders";
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                for (C23943BRu c23943BRu : ((C3LF) it.next()).A00()) {
                    C46456M2l c46456M2l2 = new C46456M2l(this);
                    c46456M2l2.setTitle(c23943BRu.A02);
                    c46456M2l2.setSummary(c23943BRu.A01);
                    c46456M2l2.A01(C1KA.A00(c23943BRu));
                    c46456M2l2.setDefaultValue(false);
                    c46456M2l2.setOnPreferenceChangeListener(new C48763NaY(c23943BRu, this, 1));
                    preferenceCategory2.addPreference(c46456M2l2);
                }
            }
            L77 l77 = this.A03;
            if (l77 == null) {
                str = "runtimePermissionsUtil";
            } else {
                if (l77.A0B()) {
                    return;
                }
                C0M4 c0m4 = this.A05;
                if (c0m4 == null) {
                    str = "toaster";
                } else {
                    AbstractC22355AkG.A1V(ECF.A10(c0m4), "Need to give permission to draw overlay first");
                    C0M4 c0m42 = this.A02;
                    if (c0m42 == null) {
                        str = "secureContextHelper";
                    } else {
                        C10E c10eA0n = AbstractC44812L6r.A0n(c0m42);
                        L77 l772 = this.A03;
                        if (l772 != null) {
                            c10eA0n.A0A(this, l772.A01(true), 1338);
                            return;
                        }
                        str = "runtimePermissionsUtil";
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
