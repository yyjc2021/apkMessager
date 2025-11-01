package p000X;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: X.0Tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11310Tu {
    public final C0U3 A00;
    public final String A01;
    public final PublicKey A02;

    public C11310Tu(C0U3 c0u3, String str) {
        this.A00 = c0u3;
        this.A01 = str;
        this.A02 = KeyFactory.getInstance(1 - c0u3.A00.intValue() != 0 ? "RSA" : "EC").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----", "").replaceAll("\\n", "").replace("-----END PUBLIC KEY-----", ""), 0)));
    }
}
