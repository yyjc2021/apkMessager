package p000X;

import java.security.SecureRandom;

/* loaded from: classes9.dex */
public abstract class NB7 {
    public static final SecureRandom A00 = new SecureRandom();

    public static String A00() {
        byte[] bArr = new byte[16];
        A00.nextBytes(bArr);
        return AbstractC44811L6q.A0m(bArr);
    }
}
