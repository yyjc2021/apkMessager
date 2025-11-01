package p000X;

import java.util.Random;

/* loaded from: classes9.dex */
public abstract class NBE {
    public static final ThreadLocal A00 = new C50286OKh();

    public static byte[] A00(int size) {
        byte[] bArr = new byte[size];
        ((Random) A00.get()).nextBytes(bArr);
        return bArr;
    }
}
