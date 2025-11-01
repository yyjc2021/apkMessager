package p000X;

import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;

/* renamed from: X.OKh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50286OKh extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() throws GeneralSecurityException {
        SecureRandom secureRandom;
        try {
        } catch (GeneralSecurityException unused) {
            secureRandom = new SecureRandom();
        }
        try {
            try {
                try {
                    try {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", "GmsCore_OpenSSL");
                    } catch (GeneralSecurityException unused2) {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null));
                    }
                } catch (GeneralSecurityException unused3) {
                    secureRandom = SecureRandom.getInstance("SHA1PRNG", "AndroidOpenSSL");
                }
            } catch (GeneralSecurityException unused4) {
                secureRandom = SecureRandom.getInstance("SHA1PRNG", "Conscrypt");
            }
            secureRandom.nextLong();
            return secureRandom;
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            throw new GeneralSecurityException("Failed to get Conscrypt provider", e);
        }
    }
}
