package p000X;

import android.preference.Preference;
import android.preference.TwoStatePreference;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Gyr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35693Gyr implements C4GU {
    public final /* synthetic */ Preference A00;
    public final /* synthetic */ C40311pR A01;

    public C35693Gyr(Preference preference, C40311pR c40311pR) {
        this.A00 = preference;
        this.A01 = c40311pR;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 1);
        Preference preference = this.A00;
        if (preference instanceof C46455M2k) {
            C40311pR c40311pR = this.A01;
            ((TwoStatePreference) preference).setChecked(C18N.A1W(C40311pR.A02(c40311pR), c28051Cd));
            C40311pR.A0F(c40311pR);
        }
    }
}
