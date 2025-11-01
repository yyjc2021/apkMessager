package p000X;

import androidx.media3.common.util.Util;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.QTl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53620QTl {
    public static int A00(C6OJ c6oj, int i) {
        int i2;
        int i3;
        int iA0B;
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                iA0B = c6oj.A0B();
                return iA0B + 1;
            case 7:
                iA0B = c6oj.A0G();
                return iA0B + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = i - 8;
                i3 = 256;
                return i3 << i2;
            default:
                return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C6OJ c6oj, C53416QGh c53416QGh, Qj0 qj0, int i) {
        int i2;
        int iA0G;
        long jA0L = c6oj.A0L();
        long j = jA0L >>> 16;
        if (j == i) {
            boolean zA1O = AnonymousClass001.A1O(((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)));
            int i3 = (int) ((jA0L >> 12) & 15);
            int i4 = (int) ((jA0L >> 8) & 15);
            int i5 = (int) (15 & (jA0L >> 4));
            int i6 = (int) ((jA0L >> 1) & 7);
            boolean zA1O2 = AnonymousClass001.A1O(((jA0L & 1) > 1L ? 1 : ((jA0L & 1) == 1L ? 0 : -1)));
            if (i5 <= 7) {
                i2 = qj0.A02 - 1;
            } else if (i5 <= 10) {
                i5 = qj0.A02;
                i2 = 2;
            }
            if (i5 == i2 && ((i6 == 0 || i6 == qj0.A01) && !zA1O2)) {
                try {
                    long jA0N = c6oj.A0N();
                    if (!zA1O) {
                        jA0N *= qj0.A03;
                    }
                    c53416QGh.A00 = jA0N;
                    int iA00 = A00(c6oj, i3);
                    if (iA00 != -1 && iA00 <= qj0.A03) {
                        int i7 = qj0.A07;
                        if (i4 == 0) {
                            int iA0B = c6oj.A0B();
                            int i8 = c6oj.A01;
                            byte[] bArr = c6oj.A02;
                            int i9 = i8 - 1;
                            int i10 = 0;
                            for (int i11 = c6oj.A01; i11 < i9; i11++) {
                                i10 = Util.A0A[i10 ^ (bArr[i11] & 255)];
                            }
                            if (iA0B == i10) {
                                return true;
                            }
                        } else if (i4 > 11) {
                            if (i4 == 12) {
                                iA0G = c6oj.A0B() * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            } else if (i4 <= 14) {
                                iA0G = c6oj.A0G();
                                if (i4 == 14) {
                                    iA0G *= 10;
                                }
                            }
                            if (iA0G == i7) {
                            }
                        } else if (i4 == qj0.A08) {
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return false;
    }
}
