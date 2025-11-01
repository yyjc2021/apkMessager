package p000X;

import java.util.Arrays;

/* renamed from: X.OuB */
/* loaded from: classes10.dex */
public final class C51490OuB extends QQF {
    public boolean A00;
    public static final byte[] A02 = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] A01 = {79, 112, 117, 115, 84, 97, 103, 115};

    public static boolean A00(C6OJ c6oj, byte[] bArr) {
        if (c6oj.A05() < 8) {
            return false;
        }
        int i = c6oj.A01;
        byte[] bArr2 = new byte[8];
        c6oj.A0a(bArr2, 0, 8);
        c6oj.A0X(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p000X.QQF
    public void A02(boolean z) {
        super.A02(z);
        if (z) {
            this.A00 = false;
        }
    }
}
