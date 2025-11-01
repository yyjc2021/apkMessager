package p000X;

/* loaded from: classes10.dex */
public final class QZC {
    public QZC(int i) {
    }

    public /* bridge */ /* synthetic */ C53934QjE A00(Object message) {
        PPK ppk = (PPK) message;
        C53934QjE c53934QjE = ppk.unknownFields;
        if (c53934QjE != C53934QjE.A05) {
            return c53934QjE;
        }
        C53934QjE c53934QjE2 = new C53934QjE();
        ppk.unknownFields = c53934QjE2;
        return c53934QjE2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A01(C54019QmG c54019QmG, Object obj) throws Pd2 {
        long jA0P;
        C53934QjE c53934QjE;
        int i;
        Object objValueOf;
        int i2;
        C53934QjE c53934QjE2;
        RKR rkrA0T;
        int i3 = c54019QmG.A02;
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        if (i5 == 0) {
            C54019QmG.A02(c54019QmG, 0);
            jA0P = c54019QmG.A03.A0P();
            c53934QjE = (C53934QjE) obj;
            i = i4 << 3;
        } else {
            if (i5 != 1) {
                if (i5 == 2) {
                    C54019QmG.A02(c54019QmG, 2);
                    i2 = (i4 << 3) | 2;
                    rkrA0T = c54019QmG.A03.A0T();
                    c53934QjE2 = (C53934QjE) obj;
                } else {
                    if (i5 != 3) {
                        if (i5 == 4) {
                            return false;
                        }
                        if (i5 != 5) {
                            throw Pd2.A00();
                        }
                        C54019QmG.A02(c54019QmG, 5);
                        c53934QjE = (C53934QjE) obj;
                        i = (i4 << 3) | 5;
                        objValueOf = Integer.valueOf(c54019QmG.A03.A0H());
                        c53934QjE.A02(i, objValueOf);
                        return true;
                    }
                    C53934QjE c53934QjE3 = new C53934QjE();
                    int i6 = i4 << 3;
                    int i7 = i6 | 4;
                    do {
                        int iA0L = c54019QmG.A01;
                        if (iA0L == 0) {
                            iA0L = c54019QmG.A03.A0L();
                            c54019QmG.A02 = iA0L;
                            if (iA0L == 0) {
                                break;
                            }
                        } else {
                            c54019QmG.A02 = iA0L;
                            c54019QmG.A01 = 0;
                        }
                        if (iA0L == c54019QmG.A00) {
                            break;
                        }
                    } while (A01(c54019QmG, c53934QjE3));
                    if (i7 != c54019QmG.A02) {
                        throw Pd2.A01("Protocol message end-group tag did not match expected tag.");
                    }
                    if (c53934QjE3.A02) {
                        c53934QjE3.A02 = false;
                    }
                    i2 = i6 | 3;
                    rkrA0T = c53934QjE3;
                    c53934QjE2 = (C53934QjE) obj;
                }
                c53934QjE2.A02(i2, rkrA0T);
                return true;
            }
            C54019QmG.A02(c54019QmG, 1);
            jA0P = c54019QmG.A03.A0O();
            c53934QjE = (C53934QjE) obj;
            i = (i4 << 3) | 1;
        }
        objValueOf = Long.valueOf(jA0P);
        c53934QjE.A02(i, objValueOf);
        return true;
    }

    public QZC() {
    }
}
