package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public abstract class QSa {
    /* JADX WARN: Removed duplicated region for block: B:35:0x002c A[PHI: r1
      0x002c: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:27:0x0017, B:34:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A00(byte b, byte b2) {
        int i;
        int i2 = b & 255;
        int i3 = i2 & 3;
        int i4 = 1;
        if (i3 != 0) {
            i4 = 2;
            if (i3 != 1 && i3 != 2) {
                i4 = b2 & 63;
            }
        }
        int i5 = i2 >> 3;
        int i6 = i5 & 3;
        int i7 = 2500;
        if (i5 < 16) {
            i7 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
            if (i5 >= 12) {
                i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS << (i6 & 1);
            } else {
                i = 60000;
                if (i6 != 3) {
                    i = i7 << i6;
                }
            }
        }
        return i4 * i;
    }

    public static ArrayList A01(byte[] bArr) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        arrayListA0u.add(bArr);
        AbstractC50867Og2.A17(arrayListA0u, (((bArr[10] & 255) | ((bArr[11] & 255) << 8)) * 1000000000) / 48000);
        AbstractC50867Og2.A17(arrayListA0u, 80000000L);
        return arrayListA0u;
    }
}
