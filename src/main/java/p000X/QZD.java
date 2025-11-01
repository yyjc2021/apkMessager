package p000X;

/* loaded from: classes10.dex */
public final class QZD {
    public QZD(int i) {
    }

    public /* bridge */ /* synthetic */ C53935QjF A00(Object message) {
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) message;
        C53935QjF c53935QjF = abstractC51992PRh.A01;
        if (c53935QjF != C53935QjF.A05) {
            return c53935QjF;
        }
        C53935QjF c53935QjF2 = new C53935QjF();
        abstractC51992PRh.A01 = c53935QjF2;
        return c53935QjF2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A01(C54020QmH c54020QmH, Object obj, int i) throws Pd3 {
        long jA05;
        C53935QjF c53935QjF;
        int i2;
        Object objValueOf;
        int i3;
        C53935QjF c53935QjF2;
        RKS rksA05;
        int i4 = c54020QmH.A02;
        int i5 = i4 >>> 3;
        int i6 = i4 & 7;
        if (i6 == 0) {
            C54020QmH.A02(c54020QmH, 0);
            jA05 = C54071Qni.A05(c54020QmH.A03);
            c53935QjF = (C53935QjF) obj;
            i2 = i5 << 3;
        } else {
            if (i6 != 1) {
                if (i6 == 2) {
                    i3 = (i5 << 3) | 2;
                    rksA05 = c54020QmH.A05();
                    c53935QjF2 = (C53935QjF) obj;
                } else {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            return false;
                        }
                        if (i6 != 5) {
                            throw Pd3.A00();
                        }
                        C54020QmH.A02(c54020QmH, 5);
                        c53935QjF = (C53935QjF) obj;
                        i2 = (i5 << 3) | 5;
                        objValueOf = Integer.valueOf(C54071Qni.A01(c54020QmH.A03));
                        c53935QjF.A02(i2, objValueOf);
                        return true;
                    }
                    C53935QjF c53935QjF3 = new C53935QjF();
                    int i7 = i5 << 3;
                    int i8 = i7 | 4;
                    int i9 = i + 1;
                    if (i9 >= 100) {
                        throw Pd3.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    do {
                        int iA08 = c54020QmH.A01;
                        if (iA08 == 0) {
                            iA08 = c54020QmH.A03.A08();
                            c54020QmH.A02 = iA08;
                            if (iA08 == 0) {
                                break;
                            }
                        } else {
                            c54020QmH.A02 = iA08;
                            c54020QmH.A01 = 0;
                        }
                        if (iA08 == c54020QmH.A00) {
                            break;
                        }
                    } while (A01(c54020QmH, c53935QjF3, i9));
                    if (i8 != c54020QmH.A02) {
                        throw Pd3.A01("Protocol message end-group tag did not match expected tag.");
                    }
                    if (c53935QjF3.A02) {
                        c53935QjF3.A02 = false;
                    }
                    i3 = i7 | 3;
                    rksA05 = c53935QjF3;
                    c53935QjF2 = (C53935QjF) obj;
                }
                c53935QjF2.A02(i3, rksA05);
                return true;
            }
            C54020QmH.A02(c54020QmH, 1);
            jA05 = C54071Qni.A04(c54020QmH.A03);
            c53935QjF = (C53935QjF) obj;
            i2 = (i5 << 3) | 1;
        }
        objValueOf = Long.valueOf(jA05);
        c53935QjF.A02(i2, objValueOf);
        return true;
    }

    public QZD() {
    }
}
