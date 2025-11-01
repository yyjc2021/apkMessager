package com.facebook.quickpromotion.debug;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.quickpromotion.model.CustomRenderType;
import com.google.common.collect.ImmutableCollection;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C1288665f;
import p000X.C18N;
import p000X.C18O;
import p000X.C272118f;
import p000X.C4GG;
import p000X.NF0;

/* loaded from: classes9.dex */
public final class QpInjectionSettingsActivity extends FbPreferenceActivity {
    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) {
        super.A0F(bundle);
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        PreferenceCategory preferenceCategory = new PreferenceCategory(this);
        preferenceCategory.setTitle("Custom Renderers");
        preferenceScreenA00.addPreference(preferenceCategory);
        Iterator itA0v = C18O.A0v(((C1288665f) C272118f.A01(131263)).A00);
        while (itA0v.hasNext()) {
            CustomRenderType customRenderType = (CustomRenderType) itA0v.next();
            Preference preference = new Preference(this);
            preference.setTitle(customRenderType.name());
            preferenceCategory.addPreference(preference);
        }
        PreferenceCategory preferenceCategory2 = new PreferenceCategory(this);
        preferenceCategory2.setTitle("Fragment Classes");
        preferenceScreenA00.addPreference(preferenceCategory2);
        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) ((NF0) C272118f.A01(131680)).A02.entrySet());
        while (c4ggA0e.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
            Preference preference2 = new Preference(this);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(entryA13.getKey());
            sbA0k.append(AnonymousClass000.A00(33));
            preference2.setTitle(AnonymousClass001.A0e(((Class) entryA13.getValue()).getName(), sbA0k));
            preferenceCategory2.addPreference(preference2);
        }
        setPreferenceScreen(preferenceScreenA00);
    }
}
