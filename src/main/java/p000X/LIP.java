package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.ListPreference;

/* loaded from: classes9.dex */
public class LIP extends ListPreference {
    public C46986MZh A00;

    public LIP(Context context) {
        super(context);
        this.A00 = ((HTL) AbstractC93744aC.A0a(391)).A1D(this);
    }

    @Override // android.preference.Preference
    public String getPersistedString(String str) {
        return this.A00.A00(str);
    }

    @Override // android.preference.Preference
    public SharedPreferences getSharedPreferences() {
        return this.A00.A02;
    }

    @Override // android.preference.Preference
    public boolean persistString(String str) {
        return this.A00.A02(str);
    }
}
