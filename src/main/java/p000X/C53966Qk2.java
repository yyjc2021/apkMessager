package p000X;

import java.io.IOException;
import java.util.Locale;

/* renamed from: X.Qk2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53966Qk2 {
    public static final String[] A01;
    public static final String[] A02;
    public static final C111865Md A00 = C111865Md.A03("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] A03 = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    static {
        int i = 0;
        String[] strArr = new String[64];
        A02 = strArr;
        String[] strArr2 = new String[256];
        A01 = strArr2;
        for (int i2 = 0; i2 < 256; i2++) {
            strArr2[i2] = AbstractC50865Og0.A0v("%8s", new Object[]{Integer.toBinaryString(i2)}).replace(' ', '0');
        }
        strArr[0] = "";
        strArr[1] = "END_STREAM";
        int[] iArr = {1};
        strArr[8] = "PADDED";
        for (char c = 0; c < 1; c = 1) {
            int i3 = iArr[c];
            strArr[i3 | 8] = AbstractC10760Rg.A0Z(strArr[i3], "|PADDED");
        }
        strArr[4] = "END_HEADERS";
        strArr[32] = "PRIORITY";
        strArr[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i4 = 0;
        do {
            int i5 = iArr2[i4];
            int i6 = iArr[0];
            int i7 = i6 | i5;
            strArr[i7] = AbstractC10760Rg.A0b(strArr[i6], strArr[i5], '|');
            strArr[i7 | 8] = AbstractC10760Rg.A0m(strArr[i6], strArr[i5], "|PADDED", '|');
            i4++;
        } while (i4 < 3);
        do {
            if (strArr[i] == null) {
                strArr[i] = A01[i];
            }
            i++;
        } while (i < 64);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(byte b, byte b2, int i, int i2, boolean z) {
        String strReplace;
        String str;
        String str2;
        String strA0v = b < 10 ? A03[b] : AbstractC50865Og0.A0v("0x%02x", new Object[]{Byte.valueOf(b)});
        if (b2 == 0) {
            strReplace = "";
        } else if (b == 2 || b == 3) {
            strReplace = A01[b2];
        } else if (b == 4 || b == 6) {
            if (b2 == 1) {
                strReplace = "ACK";
            }
        } else if (b != 7 && b != 8) {
            String[] strArr = A02;
            if (b2 >= 64) {
                strArr = A01;
            }
            strReplace = strArr[b2];
            if (b == 5) {
                if ((b2 & 4) != 0) {
                    str = "HEADERS";
                    str2 = "PUSH_PROMISE";
                    strReplace = strReplace.replace(str, str2);
                }
            } else if (b == 0 && (b2 & 32) != 0) {
                str = "PRIORITY";
                str2 = "COMPRESSED";
                strReplace = strReplace.replace(str, str2);
            }
        }
        return AbstractC50865Og0.A0v("%s 0x%08x %5d %-13s %s", new Object[]{z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), strA0v, strReplace});
    }

    public static void A01(String str, Object... objArr) throws IOException {
        byte[] bArr = AbstractC54088QoN.A07;
        throw AbstractC50864Ofz.A0n(str, Locale.US, objArr);
    }
}
