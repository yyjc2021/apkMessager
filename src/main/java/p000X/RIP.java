package p000X;

/* loaded from: classes10.dex */
public final class RIP implements InterfaceC55891Rrs {
    public long A00;
    public final C53588QQb A01;
    public final C53588QQb A02;

    public RIP(long[] jArr, long[] jArr2, long j) {
        int length = jArr.length;
        int length2 = jArr2.length;
        AbstractC116205dI.A05(AnonymousClass001.A1P(length, length2));
        if (length2 <= 0 || jArr2[0] <= 0) {
            C53588QQb c53588QQb = new C53588QQb();
            c53588QQb.A01 = new long[length2];
            this.A01 = c53588QQb;
            C53588QQb c53588QQb2 = new C53588QQb();
            c53588QQb2.A01 = new long[length2];
            this.A02 = c53588QQb2;
        } else {
            int i = length2 + 1;
            C53588QQb c53588QQb3 = new C53588QQb();
            c53588QQb3.A01 = new long[i];
            this.A01 = c53588QQb3;
            C53588QQb c53588QQb4 = new C53588QQb();
            c53588QQb4.A01 = new long[i];
            this.A02 = c53588QQb4;
            c53588QQb3.A01(0L);
            c53588QQb4.A01(0L);
        }
        this.A01.A02(jArr);
        this.A02.A02(jArr2);
        this.A00 = j;
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        C53745QaB c53745QaB;
        C53588QQb c53588QQb = this.A02;
        int i = c53588QQb.A00;
        if (i == 0) {
            c53745QaB = C53745QaB.A02;
        } else {
            int i2 = i - 1;
            int i3 = 0;
            int i4 = 0;
            while (i4 <= i2) {
                int i5 = (i4 + i2) >>> 1;
                if (c53588QQb.A00(i5) < j) {
                    i4 = i5 + 1;
                } else {
                    i2 = i5 - 1;
                }
            }
            int i6 = i2 + 1;
            if (i6 < c53588QQb.A00 && c53588QQb.A00(i6) == j) {
                i3 = i6;
            } else if (i2 != -1) {
                i3 = i2;
            }
            long jA00 = c53588QQb.A00(i3);
            C53588QQb c53588QQb2 = this.A01;
            c53745QaB = new C53745QaB(jA00, c53588QQb2.A00(i3));
            if (c53745QaB.A01 != j && i3 != c53588QQb.A00 - 1) {
                int i7 = i3 + 1;
                return C53740Qa6.A00(c53745QaB, c53588QQb.A00(i7), c53588QQb2.A00(i7));
            }
        }
        return new C53740Qa6(c53745QaB, c53745QaB);
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return this.A02.A00 > 0;
    }
}
