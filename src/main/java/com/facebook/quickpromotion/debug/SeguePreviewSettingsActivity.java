package com.facebook.quickpromotion.debug;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Platform;
import java.lang.reflect.Field;
import p000X.AbstractC10760Rg;
import p000X.AbstractC121185nL;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC44810L6p;
import p000X.C03L;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C33651cP;
import p000X.C48764NaZ;
import p000X.C48769Nae;
import p000X.C4GU;
import p000X.LIL;
import p000X.LIN;
import p000X.Ny6;

/* loaded from: classes9.dex */
public final class SeguePreviewSettingsActivity extends FbPreferenceActivity {
    public PreferenceCategory A00;
    public final C273418w A03 = C273518x.A00(101175);
    public final C273418w A02 = C18N.A0L();
    public final C4GU A04 = new Ny6(this, 3);
    public String A01 = "";

    public static final void A05(SeguePreviewSettingsActivity seguePreviewSettingsActivity) {
        String str;
        boolean z;
        PreferenceCategory preferenceCategory = seguePreviewSettingsActivity.A00;
        if (preferenceCategory != null) {
            preferenceCategory.removeAll();
            Field[] declaredFields = C33651cP.class.getDeclaredFields();
            if (declaredFields != null) {
                boolean zAc7 = C273418w.A0B(seguePreviewSettingsActivity.A02).Ac7(AbstractC121185nL.A0B, false);
                C03L c03lA0y = AbstractC22352AkD.A0y("^fb://.*$");
                for (Field field : declaredFields) {
                    try {
                        Object obj = field.get(null);
                        AbstractC44810L6p.A1J(obj);
                        str = (String) obj;
                        if (str == null) {
                            str = "";
                        }
                        C24750yX.A0F(str);
                    } catch (ClassCastException | IllegalAccessException unused) {
                    }
                    if (!AbstractC18130li.A0V(str, "%s", false)) {
                        C24750yX.A0Q(0, str, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                        z = false;
                        if (str.endsWith(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR)) {
                        }
                        if (c03lA0y.A08(str) && (zAc7 || !z)) {
                            String lowerCaseLocaleSafe = StringLocaleUtil.toLowerCaseLocaleSafe(seguePreviewSettingsActivity.A01);
                            C24750yX.A0F(lowerCaseLocaleSafe);
                            String lowerCaseLocaleSafe2 = StringLocaleUtil.toLowerCaseLocaleSafe(str);
                            C24750yX.A0F(lowerCaseLocaleSafe2);
                            if (AbstractC18130li.A0V(lowerCaseLocaleSafe2, lowerCaseLocaleSafe, false)) {
                                Preference preference = new Preference(seguePreviewSettingsActivity);
                                preference.setSummary(str);
                                preference.setOnPreferenceClickListener(new C48769Nae(seguePreviewSettingsActivity, str, z));
                                PreferenceCategory preferenceCategory2 = seguePreviewSettingsActivity.A00;
                                if (preferenceCategory2 != null) {
                                    preferenceCategory2.addPreference(preference);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    z = true;
                    if (c03lA0y.A08(str)) {
                        continue;
                    }
                }
                return;
            }
            return;
        }
        C24750yX.A0O("surfaceCategory");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        C24750yX.A0F(preferenceScreenA00);
        LIN lin = new LIN(this);
        lin.setText(this.A01);
        lin.setTitle("Launch segue");
        lin.setSummary("Launch a user defined segue");
        lin.getEditText().setHint("fb://");
        C48764NaZ.A00(lin, preferenceScreenA00, this, 5);
        LIN lin2 = new LIN(this);
        lin2.setText(this.A01);
        lin2.setTitle("Filter segues");
        String text = lin2.getText();
        C24750yX.A0C(text);
        lin2.setSummary(Platform.stringIsNullOrEmpty(text) ? "No filter applied" : AbstractC10760Rg.A0Z("Filtered by: ", text));
        lin2.getEditText().setSelectAllOnFocus(true);
        C48764NaZ.A00(lin2, preferenceScreenA00, this, 4);
        LIL lil = new LIL(this);
        lil.A01(AbstractC121185nL.A0B);
        lil.setTitle("Show all segues");
        lil.setSummary("Show all segues including parameterized segues.");
        lil.setDefaultValue(C18N.A0g());
        preferenceScreenA00.addPreference(lil);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        this.A00 = preferenceCategory;
        preferenceCategory.setTitle("Segues");
        Preference preference = this.A00;
        if (preference == null) {
            C24750yX.A0O("surfaceCategory");
            throw C0RU.createAndThrow();
        }
        preferenceScreenA00.addPreference(preference);
        A05(this);
        setPreferenceScreen(preferenceScreenA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1879914333);
        super.onPause();
        C273418w.A0B(this.A02).DH1(this.A04, AbstractC121185nL.A0B);
        C0DX.A07(1238933195, iA00);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1162392003);
        super.onResume();
        C273418w.A0B(this.A02).CmX(this.A04, AbstractC121185nL.A0B);
        C0DX.A07(-494046444, iA00);
    }
}
