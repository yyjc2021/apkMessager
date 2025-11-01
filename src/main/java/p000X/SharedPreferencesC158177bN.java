package p000X;

import android.content.SharedPreferences;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: X.7bN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class SharedPreferencesC158177bN implements SharedPreferences {
    public C273418w A00;
    public C28051Cd A01;

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        C24750yX.A0G(str, 0);
        return C273418w.A0B(this.A00).BRj(C18O.A0K(this.A01, str));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        final C48c c48cA0A = C273418w.A0A(this.A00);
        return new SharedPreferences.Editor(this) { // from class: X.4Vh
            public final /* synthetic */ SharedPreferencesC158177bN A00;

            {
                this.A00 = this;
            }

            @Override // android.content.SharedPreferences.Editor
            public void apply() {
                c48cA0A.commit();
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor clear() {
                c48cA0A.Cph(this.A00.A01);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public boolean commit() {
                c48cA0A.commitImmediately();
                return true;
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor putBoolean(String str, boolean z) {
                C24750yX.A0G(str, 0);
                c48cA0A.putBoolean(C18O.A0K(this.A00.A01, str), z);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor putFloat(String str, float f) {
                C24750yX.A0G(str, 0);
                c48cA0A.Ck6(C18O.A0K(this.A00.A01, str), f);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor putInt(String str, int i) {
                C24750yX.A0G(str, 0);
                c48cA0A.Ck8(C18O.A0K(this.A00.A01, str), i);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor putLong(String str, long j) {
                C24750yX.A0G(str, 0);
                c48cA0A.CkB(C18O.A0K(this.A00.A01, str), j);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor putString(String str, String str2) {
                C24750yX.A0G(str, 0);
                c48cA0A.CkF(C18O.A0K(this.A00.A01, str), str2);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor putStringSet(String str, Set set) {
                throw AnonymousClass001.A0p();
            }

            @Override // android.content.SharedPreferences.Editor
            public SharedPreferences.Editor remove(String str) {
                C24750yX.A0G(str, 0);
                c48cA0A.Co4(C18O.A0K(this.A00.A01, str));
                return this;
            }
        };
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A00);
        C28051Cd c28051Cd = this.A01;
        TreeMap treeMapAmS = fbSharedPreferencesA0B.AmS(c28051Cd);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(treeMapAmS);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA02 = ((C4JC) entryA13.getKey()).A02(c28051Cd);
            C24750yX.A0C(strA02);
            mapA0w.put(strA02, entryA13.getValue());
        }
        return mapA0w;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        C24750yX.A0G(str, 0);
        return C273418w.A0B(this.A00).Ac7(C18O.A0K(this.A01, str), z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        C24750yX.A0G(str, 0);
        return C273418w.A0B(this.A00).Ap8(C18O.A0K(this.A01, str), f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        C24750yX.A0G(str, 0);
        return C273418w.A0B(this.A00).Atr(C18O.A0K(this.A01, str), i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        C24750yX.A0G(str, 0);
        return C273418w.A0B(this.A00).AxM(C18O.A0K(this.A01, str), j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        C24750yX.A0G(str, 0);
        String strBGH = C273418w.A0B(this.A00).BGH(C18O.A0K(this.A01, str));
        return strBGH == null ? str2 : strBGH;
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
