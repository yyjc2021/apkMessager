package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public abstract class R1Z implements InterfaceC56038Rum {
    public static final C53742Qa8 A02 = new C53742Qa8(32);
    public int A00;
    public AtomicLong A01;

    public static C52526Pot A00(InputStream inputStream, boolean z) throws IOException {
        C53742Qa8 c53742Qa8 = A02;
        C52526Pot c52526Pot = (C52526Pot) c53742Qa8.A00();
        if (c52526Pot == null) {
            c52526Pot = new C52526Pot();
            c52526Pot.A01 = null;
            c52526Pot.A02 = new byte[131072];
            c52526Pot.A00 = 0;
        }
        byte[] bArr = c52526Pot.A02;
        int i = 0;
        while (true) {
            try {
                int i2 = inputStream.read(bArr, i, bArr.length - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
                int length = bArr.length;
                if (i >= length) {
                    byte[] bArr2 = new byte[length << 1];
                    System.arraycopy(bArr, 0, bArr2, 0, length);
                    bArr = bArr2;
                }
            } catch (IOException e) {
                if (!z || i == 0) {
                    c53742Qa8.A02(c52526Pot);
                    if (!z) {
                        throw e;
                    }
                    C53996QlE.A0S.A04(e);
                    return null;
                }
            }
        }
        if (bArr == bArr) {
            c52526Pot.A00 = i;
            return c52526Pot;
        }
        c53742Qa8.A02(c52526Pot);
        C52526Pot c52526Pot2 = new C52526Pot();
        c52526Pot2.A01 = null;
        c52526Pot2.A02 = bArr;
        c52526Pot2.A00 = i;
        return c52526Pot2;
    }

    public static void A01(C52526Pot c52526Pot) {
        if (c52526Pot.A02.length == 131072) {
            c52526Pot.A01 = null;
            A02.A02(c52526Pot);
        }
    }
}
