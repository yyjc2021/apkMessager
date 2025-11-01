package p000X;

import android.preference.Preference;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class EO9 extends Preference implements InterfaceC83863v3, InterfaceC36307HNi {
    public static final String __redex_internal_original_name = "ManageContactsPreference";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C273418w A04;

    @Override // p000X.InterfaceC36307HNi
    public void ABu() {
        setTitle(2132032934);
        setOnPreferenceClickListener(new GZx(this, 0));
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
