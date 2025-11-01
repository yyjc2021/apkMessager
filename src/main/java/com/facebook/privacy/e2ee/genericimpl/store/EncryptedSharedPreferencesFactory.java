package com.facebook.privacy.e2ee.genericimpl.store;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import p000X.AbstractC44813L6s;
import p000X.C24750yX;
import p000X.C48387N1z;
import p000X.Ma0;
import p000X.SharedPreferencesC54106QpJ;

/* loaded from: classes9.dex */
public final class EncryptedSharedPreferencesFactory {
    public static final EncryptedSharedPreferencesFactory INSTANCE = new EncryptedSharedPreferencesFactory();

    public static final SharedPreferences createEncryptedSharedPrefs(Context context, String str) {
        C24750yX.A0I(context, str);
        KeyGenParameterSpec keyGenParameterSpecA09 = AbstractC44813L6s.A09();
        C24750yX.A0C(keyGenParameterSpecA09);
        C48387N1z c48387N1z = new C48387N1z(context);
        c48387N1z.A00(keyGenParameterSpecA09);
        return SharedPreferencesC54106QpJ.A00(context, Ma0.A00(c48387N1z), str);
    }
}
