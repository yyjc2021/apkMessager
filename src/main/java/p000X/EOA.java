package p000X;

import android.preference.Preference;
import android.view.View;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class EOA extends Preference implements InterfaceC83863v3, InterfaceC36307HNi, CallerContextable {
    public static final String __redex_internal_original_name = "ContactsSyncingPreference";
    public C48403N2z A00;
    public C1Ae A01;
    public C33741Fuq A02;
    public C4GU A03;
    public FbSharedPreferences A04;

    @Override // p000X.InterfaceC36307HNi
    public void ABu() {
        setTitle(2132025349);
        setSummary(this.A00.A02() ? 2132030805 : 2132030803);
        setOnPreferenceClickListener(new GZx(this, 1));
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "orca_neue_pref";
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        C24750yX.A0G(view, 0);
        super.onBindView(view);
        ABu();
    }
}
