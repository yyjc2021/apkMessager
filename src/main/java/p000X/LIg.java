package p000X;

import android.preference.Preference;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class LIg extends Preference {
    public InterfaceC76673fl A00;
    public FbSharedPreferences A01;

    public static void A00(LIg lIg) {
        boolean zA1W = C18N.A1W(lIg.A01, C18N.A0T(((AnonymousClass498) AbstractC272018e.A09(lIg.A00, 69207)).A06));
        lIg.setTitle("Reset Forced Sticky Mode");
        lIg.setSummary(zA1W ? "Force Sticky Mode Disabled" : "Force Sticky Mode Enabled");
    }
}
