package com.facebook.storage.keystats.fbapps;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C48c;
import p000X.C4GU;
import p000X.Ny4;
import p000X.SharedPreferencesEditorC158167bM;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class FbSharedPreferencesCompat implements SharedPreferences {
    public C273418w A00;
    public C28051Cd A01;
    public Map A02;

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        C24750yX.A0G(str, 0);
        return C273418w.A0B(this.A00).BRj(C18O.A0K(this.A01, str));
    }

    @Override // android.content.SharedPreferences
    public /* bridge */ /* synthetic */ SharedPreferences.Editor edit() {
        C28051Cd c28051Cd = this.A01;
        C48c c48cEdit = C273418w.A0B(this.A00).edit();
        C18P.A1I(c28051Cd, c48cEdit);
        SharedPreferencesEditorC158167bM sharedPreferencesEditorC158167bM = new SharedPreferencesEditorC158167bM();
        sharedPreferencesEditorC158167bM.A01 = c28051Cd;
        sharedPreferencesEditorC158167bM.A00 = c48cEdit;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sharedPreferencesEditorC158167bM;
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        C28051Cd c28051Cd = this.A01;
        int length = c28051Cd.A01().length();
        Set<C28051Cd> setAvC = C273418w.A0B(this.A00).AvC(c28051Cd);
        HashMap mapA0w = AnonymousClass001.A0w();
        for (C28051Cd c28051Cd2 : setAvC) {
            String strA01 = c28051Cd2.A01();
            C24750yX.A0C(strA01);
            mapA0w.put(AbstractC93734aB.A18(strA01, length), C273418w.A0B(this.A00).BMb(c28051Cd2));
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
    public Set getStringSet(String str, Set set) throws JSONException {
        C24750yX.A0G(str, 0);
        String string = getString(str, null);
        if (string != null) {
            try {
                JSONArray jSONArray = C18N.A18(string).getJSONArray("__data__");
                if (jSONArray != null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String string2 = jSONArray.getString(i);
                        C24750yX.A0C(string2);
                        hashSetA0x.add(string2);
                    }
                    return hashSetA0x;
                }
            } catch (JSONException unused) {
                return set;
            }
        }
        return set;
    }

    @Override // android.content.SharedPreferences
    public synchronized void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        C24750yX.A0G(onSharedPreferenceChangeListener, 0);
        C28051Cd c28051Cd = this.A01;
        Ny4 ny4 = new Ny4(onSharedPreferenceChangeListener, this, c28051Cd.A01().length());
        Map map = this.A02;
        if (map.containsKey(onSharedPreferenceChangeListener)) {
            unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        }
        map.put(onSharedPreferenceChangeListener, ny4);
        C273418w.A0B(this.A00).CmX(ny4, c28051Cd);
    }

    @Override // android.content.SharedPreferences
    public synchronized void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        C24750yX.A0G(onSharedPreferenceChangeListener, 0);
        C4GU c4gu = (C4GU) this.A02.get(onSharedPreferenceChangeListener);
        if (c4gu != null) {
            C273418w.A0B(this.A00).DH1(c4gu, this.A01);
        }
    }
}
