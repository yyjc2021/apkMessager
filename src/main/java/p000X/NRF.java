package p000X;

import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NRF implements SharedPreferences {
    public C46986MZh A00;

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        C24750yX.A0G(str, 0);
        return C273418w.A0B(this.A00.A01).BRj(new C28051Cd(str));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw AnonymousClass001.A0p();
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw AnonymousClass001.A0p();
    }
}
