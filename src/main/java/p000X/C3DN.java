package p000X;

import java.util.Random;

/* renamed from: X.3DN, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DN {
    public static final String A00() {
        byte[] bArr = new byte[3];
        new Random().nextBytes(bArr);
        char[] cArr = new char[6];
        int i = 0;
        do {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = C32I.A0O;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
            i++;
        } while (i < 3);
        return C24750yX.A05(new String(cArr), 0, 5);
    }
}
