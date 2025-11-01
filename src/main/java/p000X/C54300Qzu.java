package p000X;

/* renamed from: X.Qzu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54300Qzu implements InterfaceC55948Rt3 {
    public boolean A00;
    public InterfaceC55948Rt3[] A01;

    /* JADX WARN: Multi-variable type inference failed */
    private boolean A00(InterfaceC55948Rt3 interfaceC55948Rt3) {
        int i;
        if (!(interfaceC55948Rt3 instanceof C54301Qzv)) {
            if (this.A00 && (interfaceC55948Rt3 instanceof C54288Qzi)) {
                C6M2 c6m2 = ((C54288Qzi) interfaceC55948Rt3).A07;
                if (c6m2.A01 == 1) {
                    C6M3 c6m3 = (C6M3) c6m2.A02.get(0);
                    if (c6m3.A01 == 1) {
                        i = c6m3.A02;
                    }
                }
            }
        }
        i = ((C54301Qzv) interfaceC55948Rt3).A01;
        return i == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    @Override // p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AIC(C6OA c6oa) {
        boolean zAIC;
        boolean z;
        boolean z2 = false;
        do {
            long jB20 = B20();
            if (jB20 == Long.MIN_VALUE) {
                break;
            }
            zAIC = false;
            for (InterfaceC55948Rt3 interfaceC55948Rt3 : this.A01) {
                long jB202 = interfaceC55948Rt3.B20();
                if (jB202 != Long.MIN_VALUE) {
                    z = jB202 <= c6oa.A02;
                }
                if (jB202 == jB20 || z) {
                    zAIC |= interfaceC55948Rt3.AIC(c6oa);
                }
            }
            z2 |= zAIC;
        } while (zAIC);
        return z2;
    }

    @Override // p000X.InterfaceC55948Rt3
    public final long Acc(long j) {
        InterfaceC55948Rt3[] interfaceC55948Rt3Arr = this.A01;
        int length = interfaceC55948Rt3Arr.length;
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            if (i < length) {
                InterfaceC55948Rt3 interfaceC55948Rt3 = interfaceC55948Rt3Arr[i];
                if (!A00(interfaceC55948Rt3)) {
                    long jAcc = interfaceC55948Rt3.Acc(j);
                    if (jAcc != Long.MIN_VALUE) {
                        if (jAcc <= 0) {
                            break;
                        }
                        jMin = Math.min(jMin, jAcc);
                    } else {
                        continue;
                    }
                }
                i++;
            } else if (jMin != Long.MAX_VALUE) {
                return jMin;
            }
        }
        return 0L;
    }

    @Override // p000X.InterfaceC55948Rt3
    public final long Acf() {
        long jMin = Long.MAX_VALUE;
        for (InterfaceC55948Rt3 interfaceC55948Rt3 : this.A01) {
            if (!A00(interfaceC55948Rt3)) {
                long jAcf = interfaceC55948Rt3.Acf();
                if (jAcf != Long.MIN_VALUE) {
                    jMin = Math.min(jMin, jAcf);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // p000X.InterfaceC55948Rt3
    public final long B20() {
        long jMin = Long.MAX_VALUE;
        for (InterfaceC55948Rt3 interfaceC55948Rt3 : this.A01) {
            if (!A00(interfaceC55948Rt3)) {
                long jB20 = interfaceC55948Rt3.B20();
                if (jB20 != Long.MIN_VALUE) {
                    jMin = Math.min(jMin, jB20);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // p000X.InterfaceC55948Rt3
    public boolean BYo() {
        for (InterfaceC55948Rt3 interfaceC55948Rt3 : this.A01) {
            if (interfaceC55948Rt3.BYo()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55948Rt3
    public final void Cln(long j) {
        for (InterfaceC55948Rt3 interfaceC55948Rt3 : this.A01) {
            interfaceC55948Rt3.Cln(j);
        }
    }
}
