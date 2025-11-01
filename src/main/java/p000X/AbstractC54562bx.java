package p000X;

import java.io.IOException;

/* renamed from: X.2bx */
/* loaded from: classes2.dex */
public abstract class AbstractC54562bx {
    /* JADX WARN: Removed duplicated region for block: B:102:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(C78303kQ c78303kQ, C49272Fd c49272Fd, C2CF c2cf, int i) throws IOException {
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        if (c2cf.A02 < 0 || c2cf.A05 < 0 || c2cf.A01 < 0) {
            return 1;
        }
        if (c78303kQ == null || (i3 = c78303kQ.A02) <= 0 || (i4 = c78303kQ.A03) <= 0) {
            f = 1.0f;
        } else {
            C2CF.A03(c2cf);
            if (c2cf.A05 != 0) {
                C2CF.A03(c2cf);
                if (c2cf.A01 != 0) {
                    if (c49272Fd.A00 == -1) {
                        C2CF.A03(c2cf);
                        int i7 = c2cf.A02;
                        if (i7 == 0) {
                            C2CF.A03(c2cf);
                            i5 = c2cf.A05;
                            C2CF.A03(c2cf);
                            i6 = c2cf.A01;
                            f = i4 / i5;
                            f2 = i3 / i6;
                            if (f < f2) {
                                f = f2;
                            }
                        } else {
                            if (i7 != 90) {
                                if (i7 != 180) {
                                    if (i7 != 270) {
                                        throw C18N.A0k();
                                    }
                                }
                                C2CF.A03(c2cf);
                                i5 = c2cf.A05;
                                C2CF.A03(c2cf);
                                i6 = c2cf.A01;
                                f = i4 / i5;
                                f2 = i3 / i6;
                                if (f < f2) {
                                }
                            }
                            C2CF.A03(c2cf);
                            i5 = c2cf.A01;
                            C2CF.A03(c2cf);
                            i6 = c2cf.A05;
                            f = i4 / i5;
                            f2 = i3 / i6;
                            if (f < f2) {
                            }
                        }
                    }
                }
            }
        }
        C2CF.A03(c2cf);
        C2Da c2Da = c2cf.A07;
        C2Da c2Da2 = C2E0.A07;
        if (c2Da == c2Da2) {
            i2 = 2;
            if (f <= 0.6666667f) {
                while (true) {
                    double d = 1.0d / (i2 * 2);
                    if (d + (d * 0.3333333432674408d) <= f) {
                        break;
                    }
                    i2 *= 2;
                }
            } else {
                i2 = 1;
            }
        } else if (f <= 0.6666667f) {
            int i8 = 2;
            while (true) {
                double d2 = i8;
                if ((1.0d / d2) + ((1.0d / (Math.pow(d2, 2.0d) - d2)) * 0.3333333432674408d) <= f) {
                    break;
                }
                i8++;
            }
            i2 = i8 - 1;
        }
        C2CF.A03(c2cf);
        int i9 = c2cf.A01;
        C2CF.A03(c2cf);
        int iMax = Math.max(i9, c2cf.A05);
        float f3 = c78303kQ != null ? c78303kQ.A00 : i;
        while (iMax / i2 > f3) {
            C2CF.A03(c2cf);
            i2 = c2cf.A07 == c2Da2 ? i2 * 2 : i2 + 1;
        }
        return i2;
    }
}
