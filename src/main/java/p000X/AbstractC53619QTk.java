package p000X;

/* renamed from: X.QTk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53619QTk {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b A[PHI: r1
      0x005b: PHI (r1v4 boolean) = (r1v3 boolean), (r1v5 boolean) binds: [B:33:0x0052, B:36:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0060 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C6OJ c6oj, InterfaceC56102Rvs[] interfaceC56102RvsArr, long j) {
        boolean z;
        while (c6oj.A05() > 1) {
            int i = 0;
            while (true) {
                if (c6oj.A05() == 0) {
                    i = -1;
                    break;
                }
                int iA0B = c6oj.A0B();
                i += iA0B;
                if (iA0B != 255) {
                    break;
                }
            }
            int i2 = 0;
            while (true) {
                if (c6oj.A05() == 0) {
                    i2 = -1;
                    break;
                }
                int iA0B2 = c6oj.A0B();
                i2 += iA0B2;
                if (iA0B2 != 255) {
                    break;
                }
            }
            int i3 = c6oj.A01 + i2;
            if (i2 == -1 || i2 > c6oj.A05()) {
                AbstractC116545dq.A04("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i3 = c6oj.A00;
            } else if (i == 4 && i2 >= 8) {
                int iA0B3 = c6oj.A0B();
                int iA0G = c6oj.A0G();
                int iA06 = iA0G == 49 ? c6oj.A06() : 0;
                int iA0B4 = c6oj.A0B();
                if (iA0G == 47) {
                    c6oj.A0Y(1);
                }
                if (iA0B3 == 181 && (iA0G == 49 || iA0G == 47)) {
                    z = true;
                    if (iA0B4 != 3) {
                    }
                    if (iA0G != 49) {
                    }
                } else {
                    z = false;
                    if (iA0G != 49) {
                        if (!z) {
                            A01(c6oj, interfaceC56102RvsArr, j);
                        }
                    } else if (iA06 == 1195456820) {
                        z &= true;
                        if (!z) {
                        }
                    }
                }
            }
            c6oj.A0X(i3);
        }
    }

    public static void A01(C6OJ c6oj, InterfaceC56102Rvs[] interfaceC56102RvsArr, long j) {
        int iA0B = c6oj.A0B();
        if ((iA0B & 64) != 0) {
            c6oj.A0Y(1);
            int i = (iA0B & 31) * 3;
            int i2 = c6oj.A01;
            for (InterfaceC56102Rvs interfaceC56102Rvs : interfaceC56102RvsArr) {
                c6oj.A0X(i2);
                interfaceC56102Rvs.CtJ(c6oj, i);
                AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
                interfaceC56102Rvs.CtU(null, 1, i, 0, j);
            }
        }
    }
}
