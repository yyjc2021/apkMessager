package p000X;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* renamed from: X.Mlz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47654Mlz {
    public SecretKey A00;

    public C47654Mlz() {
        SecretKey secretKeyGenerateKey = KeyGenerator.getInstance("AES").generateKey();
        C24750yX.A0C(secretKeyGenerateKey);
        this.A00 = secretKeyGenerateKey;
    }
}
