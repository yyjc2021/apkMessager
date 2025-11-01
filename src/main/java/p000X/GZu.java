package p000X;

import android.preference.Preference;

/* loaded from: classes7.dex */
public final class GZu implements Preference.OnPreferenceChangeListener {
    public final /* synthetic */ Preference.OnPreferenceChangeListener A00;
    public final /* synthetic */ C40311pR A01;

    public GZu(Preference.OnPreferenceChangeListener onPreferenceChangeListener, C40311pR c40311pR) {
        this.A00 = onPreferenceChangeListener;
        this.A01 = c40311pR;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        Preference.OnPreferenceChangeListener onPreferenceChangeListener = this.A00;
        if (onPreferenceChangeListener != null && !onPreferenceChangeListener.onPreferenceChange(preference, obj)) {
            return false;
        }
        if (!preference.isPersistent()) {
            preference.setPersistent(true);
        }
        C40311pR c40311pR = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Click on checkbox: ");
        sbA0k.append((Object) preference.getTitle());
        C40311pR.A0G(c40311pR, AnonymousClass001.A0Z(obj, "new value: ", sbA0k));
        GC7 gc7 = (GC7) AbstractC29061Hl.A06(c40311pR.A09, 101048);
        C24750yX.A0K(obj, C18M.A00(1));
        gc7.A00(preference, AnonymousClass001.A1U(obj));
        return true;
    }
}
