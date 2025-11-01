package p000X;

/* renamed from: X.0DH */
/* loaded from: classes.dex */
public abstract class C0DH {
    public static final byte[] A00;
    public static final char[] A01;
    public static final char[] A02;

    public static final String A00(byte[] bArr, boolean z) {
        C24750yX.A0G(bArr, 0);
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = b & 255;
            if (i2 == 0 && z) {
                break;
            }
            int i3 = i + 1;
            cArr[i] = A01[i2];
            i = i3 + 1;
            cArr[i3] = A02[i2];
        }
        return new String(cArr, 0, i);
    }

    public static final byte[] A01(String str) {
        byte[] bArr;
        byte b;
        byte b2;
        C24750yX.A0G(str, 0);
        int length = str.length();
        if ((length & 1) != 0) {
            throw AnonymousClass001.A0L("Odd number of characters.");
        }
        byte[] bArr2 = new byte[length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt <= 'f' && (b = (bArr = A00)[cCharAt]) != -1) {
                i = i3 + 1;
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 <= 'f' && (b2 = bArr[cCharAt2]) != -1) {
                    bArr2[i2] = (byte) ((b << 4) | b2);
                    i2++;
                }
            }
            throw AbstractC10760Rg.A04("Invalid hexadecimal digit: ", str);
        }
        return bArr2;
    }

    static {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[256];
        A01 = cArr2;
        char[] cArr3 = new char[256];
        A02 = cArr3;
        int i = 0;
        int i2 = 0;
        do {
            cArr2[i2] = cArr[(i2 >> 4) & 15];
            cArr3[i2] = cArr[i2 & 15];
            i2++;
        } while (i2 < 256);
        byte[] bArr = new byte[103];
        A00 = bArr;
        int i3 = 0;
        do {
            bArr[i3] = -1;
            i3++;
        } while (i3 <= 70);
        int i4 = 0;
        do {
            bArr[i4 + 48] = (byte) i4;
            i4++;
        } while (i4 < 10);
        do {
            byte b = (byte) (i + 10);
            bArr[i + 65] = b;
            bArr[i + 97] = b;
            i++;
        } while (i < 6);
    }
}
