package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.inject.FbInjector;
import com.facebook.privacy.e2ee.genericimpl.store.EncryptedSharedPreferencesFactory;

/* renamed from: X.CpN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27131CpN {
    public final SharedPreferences A00;
    public final C18U A01 = FbInjector.A00;

    public C27131CpN() {
        Context context = FbInjector.A02;
        C24750yX.A0C(context);
        this.A00 = EncryptedSharedPreferencesFactory.createEncryptedSharedPrefs(context, "encrypted_backups_network_verification_keys");
    }
}
