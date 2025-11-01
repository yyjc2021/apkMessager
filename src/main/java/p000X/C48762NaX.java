package p000X;

import android.preference.Preference;
import android.text.TextUtils;

/* renamed from: X.NaX */
/* loaded from: classes9.dex */
public final class C48762NaX implements Preference.OnPreferenceChangeListener {
    public final /* synthetic */ LIO A00;
    public final /* synthetic */ String A01;

    public C48762NaX(LIO lio, String str) {
        this.A00 = lio;
        this.A01 = str;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        if (!(obj instanceof String)) {
            return true;
        }
        String str = (String) obj;
        LIO lio = this.A00;
        if (TextUtils.isEmpty(str)) {
            str = this.A01;
        }
        lio.setSummary(str);
        return true;
    }
}
