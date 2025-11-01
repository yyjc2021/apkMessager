package p000X;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;

/* renamed from: X.N1z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48387N1z {
    public KeyGenParameterSpec A00;
    public Integer A01;
    public final Context A02;

    public C48387N1z(Context context) {
        this.A02 = context.getApplicationContext();
    }

    public void A00(KeyGenParameterSpec keyGenParameterSpec) {
        if (this.A01 != null) {
            throw AnonymousClass001.A0L("KeyGenParamSpec set after setting a KeyScheme");
        }
        if (!"_androidx_security_master_key_".equals(keyGenParameterSpec.getKeystoreAlias())) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("KeyGenParamSpec's key alias does not match provided alias (", "_androidx_security_master_key_", " vs ", keyGenParameterSpec.getKeystoreAlias()));
        }
        this.A00 = keyGenParameterSpec;
    }

    public void A01(Integer num) {
        if (this.A00 != null) {
            throw AnonymousClass001.A0L("KeyScheme set after setting a KeyGenParamSpec");
        }
        this.A01 = num;
    }
}
