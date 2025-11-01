package p000X;

import android.text.TextUtils;
import androidx.preference.ListPreference;
import androidx.preference.Preference;

/* renamed from: X.TcM */
/* loaded from: classes11.dex */
public final class C58768TcM implements InterfaceC60098U7s {
    public static C58768TcM A00;

    @Override // p000X.InterfaceC60098U7s
    public /* bridge */ /* synthetic */ CharSequence Cji(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        return TextUtils.isEmpty(listPreference.A0S()) ? listPreference.A0b.getString(2132029189) : listPreference.A0S();
    }
}
