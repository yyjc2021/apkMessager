package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public final class QZE {
    public QZE(int i) {
    }

    public /* bridge */ /* synthetic */ C51199OmU A00(Object message) {
        AbstractC51181Om7 abstractC51181Om7 = (AbstractC51181Om7) message;
        C51199OmU c51199OmU = abstractC51181Om7.unknownFields;
        if (c51199OmU != C51199OmU.A05) {
            return c51199OmU;
        }
        C51199OmU c51199OmU2 = new C51199OmU();
        abstractC51181Om7.unknownFields = c51199OmU2;
        return c51199OmU2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A01(C51187OmF c51187OmF, Object obj, int i) throws IOException {
        long jA0P;
        C51199OmU c51199OmU;
        int i2;
        Object objValueOf;
        int i3;
        C51199OmU c51199OmU2;
        AbstractC51192OmL abstractC51192OmLA0C;
        int i4 = c51187OmF.A02;
        int i5 = i4 >>> 3;
        int i6 = i4 & 7;
        if (i6 == 0) {
            jA0P = c51187OmF.A03.A0P();
            c51199OmU = (C51199OmU) obj;
            i2 = i5 << 3;
        } else {
            if (i6 != 1) {
                if (i6 == 2) {
                    i3 = (i5 << 3) | 2;
                    abstractC51192OmLA0C = c51187OmF.A0C();
                    c51199OmU2 = (C51199OmU) obj;
                } else {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            return false;
                        }
                        if (i6 != 5) {
                            throw Pd4.A00();
                        }
                        C51187OmF.A08(c51187OmF, 5);
                        c51199OmU = (C51199OmU) obj;
                        i2 = (i5 << 3) | 5;
                        objValueOf = Integer.valueOf(c51187OmF.A03.A0H());
                        c51199OmU.A02(i2, objValueOf);
                        return true;
                    }
                    C51199OmU c51199OmU3 = new C51199OmU();
                    int i7 = i5 << 3;
                    int i8 = i7 | 4;
                    int i9 = i + 1;
                    if (i9 >= 100) {
                        throw Pd4.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    while (c51187OmF.A0B() != Integer.MAX_VALUE && A01(c51187OmF, c51199OmU3, i9)) {
                    }
                    if (i8 != c51187OmF.A02) {
                        throw Pd4.A01("Protocol message end-group tag did not match expected tag.");
                    }
                    if (c51199OmU3.A02) {
                        c51199OmU3.A02 = false;
                    }
                    i3 = i7 | 3;
                    abstractC51192OmLA0C = c51199OmU3;
                    c51199OmU2 = (C51199OmU) obj;
                }
                c51199OmU2.A02(i3, abstractC51192OmLA0C);
                return true;
            }
            C51187OmF.A08(c51187OmF, 1);
            jA0P = c51187OmF.A03.A0O();
            c51199OmU = (C51199OmU) obj;
            i2 = (i5 << 3) | 1;
        }
        objValueOf = Long.valueOf(jA0P);
        c51199OmU.A02(i2, objValueOf);
        return true;
    }

    public QZE() {
    }
}
