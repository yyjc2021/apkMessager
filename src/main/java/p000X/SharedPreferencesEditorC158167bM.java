package p000X;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.7bM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class SharedPreferencesEditorC158167bM implements SharedPreferences.Editor {
    public C48c A00;
    public C28051Cd A01;

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.A00.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        this.A00.Cph(this.A01);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        this.A00.commit();
        return true;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        C24750yX.A0G(str, 0);
        this.A00.putBoolean(C18O.A0K(this.A01, str), z);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        C24750yX.A0G(str, 0);
        this.A00.Ck6(C18O.A0K(this.A01, str), f);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        C24750yX.A0G(str, 0);
        this.A00.Ck8(C18O.A0K(this.A01, str), i);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        C24750yX.A0G(str, 0);
        this.A00.CkB(C18O.A0K(this.A01, str), j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (str2 == null) {
            remove(str);
            return this;
        }
        this.A00.CkF(C18O.A0K(this.A01, str), str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set set) {
        C24750yX.A0G(str, 0);
        if (set == null) {
            remove(str);
            return this;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("__data__", set);
        this.A00.CkF(C18O.A0K(this.A01, str), new JSONObject(mapA0w).toString());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        C24750yX.A0G(str, 0);
        this.A00.Co4(C18O.A0K(this.A01, str));
        return this;
    }
}
