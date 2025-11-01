package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import p000X.AbstractC57434SnD;
import p000X.S8g;

/* loaded from: classes11.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, AbstractC57434SnD.A00(context, R.attr._name_removed__res_0x7f040ad4, android.R.attr.preferenceCategoryStyle));
    }

    @Override // androidx.preference.Preference
    public void A0G(S8g s8g) {
        super.A0G(s8g);
        s8g.A0I.setAccessibilityHeading(true);
    }

    @Override // androidx.preference.Preference
    public boolean A0O() {
        return false;
    }

    @Override // androidx.preference.Preference
    public boolean A0P() {
        return !super.A0O();
    }
}
