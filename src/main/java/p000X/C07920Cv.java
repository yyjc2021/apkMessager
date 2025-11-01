package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.DeadObjectException;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Cv */
/* loaded from: classes.dex */
public final class C07920Cv implements C11T {
    public final Context A00;
    public final SharedPreferences A01;

    @Override // p000X.C11T
    public boolean contains(String str) {
        C24750yX.A0G(str, 0);
        SharedPreferences sharedPreferences = this.A01;
        if (sharedPreferences != null) {
            return sharedPreferences.contains(str);
        }
        C18960nH.A0F("SharedPreferencesManager", "sharedPreferences is null, returning false");
        return false;
    }

    @Override // p000X.C11T
    public long getLong(String str, long j) {
        C24750yX.A0G(str, 0);
        SharedPreferences sharedPreferences = this.A01;
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(str, j);
        }
        C18960nH.A0F("SharedPreferencesManager", "sharedPreferences is null, returning default long value");
        return j;
    }

    @Override // p000X.C11T
    public String getString(String str, String str2) {
        C24750yX.A0G(str, 0);
        SharedPreferences sharedPreferences = this.A01;
        if (sharedPreferences == null) {
            C18960nH.A0F("SharedPreferencesManager", "sharedPreferences is null, returning default string value");
        } else {
            String string = sharedPreferences.getString(str, str2);
            if (string != null) {
                return string;
            }
        }
        return str2;
    }

    @Override // p000X.C11T
    public C11S AQE() {
        SharedPreferences sharedPreferences = this.A01;
        if (sharedPreferences == null) {
            C18960nH.A0F("SharedPreferencesManager", "sharedPreferences is null, returning NoOpEditorImpl");
            return new C11X();
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        C24750yX.A0C(editorEdit);
        C11W c11w = new C11W();
        c11w.A00 = editorEdit;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c11w;
    }

    @Override // p000X.C11T
    public Map getAll() {
        SharedPreferences sharedPreferences = this.A01;
        if (sharedPreferences == null) {
            C18960nH.A0F("SharedPreferencesManager", "sharedPreferences is null, returning empty map");
            return C08540Fu.A00;
        }
        Map<String, ?> all = sharedPreferences.getAll();
        C24750yX.A0C(all);
        return all;
    }

    @Override // p000X.C11T
    public boolean getBoolean(String str, boolean z) {
        SharedPreferences sharedPreferences = this.A01;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(str, z);
        }
        C18960nH.A0F("SharedPreferencesManager", "sharedPreferences is null, returning default boolean value");
        return z;
    }

    @Override // p000X.C11T
    public int getInt(String str, int i) {
        SharedPreferences sharedPreferences = this.A01;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(str, i);
        }
        C18960nH.A0F("SharedPreferencesManager", "sharedPreferences is null, returning default int value");
        return i;
    }

    public C07920Cv(Context context, String str, boolean z) {
        SharedPreferences sharedPreferences;
        this.A00 = context;
        try {
            sharedPreferences = context.getSharedPreferences(str, z ? 4 : 0);
            C24750yX.A0C(sharedPreferences);
        } catch (DeadObjectException e) {
            C18960nH.A0I("SharedPreferencesManager", "DeadObjectException initializing SharedPreferences", e);
            sharedPreferences = null;
        }
        this.A01 = sharedPreferences;
    }
}
