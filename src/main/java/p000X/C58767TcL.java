package p000X;

import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;

/* renamed from: X.TcL */
/* loaded from: classes11.dex */
public final class C58767TcL implements InterfaceC60098U7s {
    public static C58767TcL A00;

    @Override // p000X.InterfaceC60098U7s
    public /* bridge */ /* synthetic */ CharSequence Cji(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        return TextUtils.isEmpty(editTextPreference.A00) ? editTextPreference.A0b.getString(2132029189) : editTextPreference.A00;
    }
}
