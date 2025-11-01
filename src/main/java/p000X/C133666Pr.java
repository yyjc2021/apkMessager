package p000X;

/* renamed from: X.6Pr */
/* loaded from: classes4.dex */
public final class C133666Pr implements InterfaceC165217nY, InterfaceC56111RwB {
    public long A00;
    public long A01;
    public C52132Pcg A02;
    public InterfaceC56111RwB A03;
    public long A04;
    public C54295Qzp[] A05 = new C54295Qzp[0];
    public final InterfaceC165217nY A06;

    public C133666Pr(InterfaceC165217nY interfaceC165217nY, long j, long j2) {
        this.A06 = interfaceC165217nY;
        this.A04 = j;
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean A00() {
        return this.A04 != -9223372036854775807L;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) {
        return this.A06.AIC(c6oa);
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
        this.A06.AOY(j, z);
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        C116795eF c116795eF2 = c116795eF;
        long j2 = this.A01;
        if (j == j2) {
            return j2;
        }
        long j3 = c116795eF2.A01;
        long jMax = Math.max(0L, Math.min(j3, j - j2));
        long j4 = c116795eF2.A00;
        long j5 = this.A00;
        long jMax2 = Math.max(0L, Math.min(j4, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j));
        if (jMax != j3 || jMax2 != j4) {
            c116795eF2 = new C116795eF(jMax, jMax2);
        }
        return this.A06.AY9(c116795eF2, j);
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        return this.A06.Acc(j);
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long Acf() {
        long jAcf = this.A06.Acf();
        if (jAcf != Long.MIN_VALUE) {
            long j = this.A00;
            if (j == Long.MIN_VALUE || jAcf < j) {
                return jAcf;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        long jB20 = this.A06.B20();
        if (jB20 != Long.MIN_VALUE) {
            long j = this.A00;
            if (j == Long.MIN_VALUE || jB20 < j) {
                return jB20;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        return this.A06.BKe();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A06.BYo();
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() throws C52132Pcg {
        C52132Pcg c52132Pcg = this.A02;
        if (c52132Pcg != null) {
            throw c52132Pcg;
        }
        this.A06.Bjj();
    }

    @Override // p000X.InterfaceC55605RlS
    public /* bridge */ /* synthetic */ void ByI(InterfaceC55948Rt3 interfaceC55948Rt3) {
        InterfaceC56111RwB interfaceC56111RwB = this.A03;
        AbstractC116205dI.A01(interfaceC56111RwB);
        interfaceC56111RwB.ByI(this);
    }

    @Override // p000X.InterfaceC56111RwB
    public void CM0(InterfaceC165217nY interfaceC165217nY) {
        if (this.A02 == null) {
            InterfaceC56111RwB interfaceC56111RwB = this.A03;
            AbstractC116205dI.A01(interfaceC56111RwB);
            interfaceC56111RwB.CM0(this);
        }
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        this.A03 = interfaceC56111RwB;
        this.A06.CiS(this, j);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        if (A00()) {
            long j = this.A04;
            this.A04 = -9223372036854775807L;
            long jCku = Cku();
            return jCku != -9223372036854775807L ? jCku : j;
        }
        long jCku2 = this.A06.Cku();
        if (jCku2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        AbstractC116205dI.A06(C18O.A1S((jCku2 > this.A01 ? 1 : (jCku2 == this.A01 ? 0 : -1))));
        long j2 = this.A00;
        if (j2 != Long.MIN_VALUE && jCku2 > j2) {
            z = false;
        }
        AbstractC116205dI.A06(z);
        return jCku2;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
        this.A06.Cln(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0033  */
    @Override // p000X.InterfaceC165217nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cuf(long j) {
        this.A04 = -9223372036854775807L;
        boolean z = false;
        for (C54295Qzp c54295Qzp : this.A05) {
            if (c54295Qzp != null) {
                c54295Qzp.A00 = false;
            }
        }
        long jCuf = this.A06.Cuf(j);
        if (jCuf == j) {
            z = true;
        } else if (jCuf >= this.A01) {
            long j2 = this.A00;
            if (j2 == Long.MIN_VALUE || jCuf <= j2) {
            }
        }
        AbstractC116205dI.A06(z);
        return jCuf;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x006e  */
    @Override // p000X.InterfaceC165217nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        int length = interfaceC133076NiArr.length;
        C54295Qzp[] c54295QzpArr = new C54295Qzp[length];
        this.A05 = c54295QzpArr;
        InterfaceC133076Ni[] interfaceC133076NiArr2 = new InterfaceC133076Ni[length];
        int i = 0;
        while (true) {
            InterfaceC133076Ni interfaceC133076Ni = null;
            if (i >= length) {
                break;
            }
            C54295Qzp c54295Qzp = (C54295Qzp) interfaceC133076NiArr[i];
            c54295QzpArr[i] = c54295Qzp;
            if (c54295Qzp != null) {
                interfaceC133076Ni = c54295Qzp.A01;
            }
            interfaceC133076NiArr2[i] = interfaceC133076Ni;
            i++;
        }
        long jCul = this.A06.Cul(interfaceC133076NiArr2, interfaceC132646LrArr, zArr, zArr2, j);
        if (A00()) {
            long j3 = this.A01;
            if (j != j3 || j3 == 0) {
                j2 = -9223372036854775807L;
            } else {
                for (InterfaceC132646Lr interfaceC132646Lr : interfaceC132646LrArr) {
                    if (interfaceC132646Lr != null) {
                        C132756Mc c132756McBCn = interfaceC132646Lr.BCn();
                        if (!AbstractC116985ea.A0A(c132756McBCn.A0b, c132756McBCn.A0W)) {
                            j2 = jCul;
                            break;
                        }
                    }
                }
                j2 = -9223372036854775807L;
            }
        }
        this.A04 = j2;
        if (jCul == j) {
            z = true;
        } else {
            if (jCul >= this.A01) {
                long j4 = this.A00;
                if (j4 == Long.MIN_VALUE || jCul <= j4) {
                }
            }
            z = false;
        }
        AbstractC116205dI.A06(z);
        for (int i2 = 0; i2 < length; i2++) {
            InterfaceC133076Ni interfaceC133076Ni2 = interfaceC133076NiArr2[i2];
            C54295Qzp[] c54295QzpArr2 = this.A05;
            if (interfaceC133076Ni2 == null) {
                c54295QzpArr2[i2] = null;
            } else {
                C54295Qzp c54295Qzp2 = c54295QzpArr2[i2];
                if (c54295Qzp2 == null || c54295Qzp2.A01 != interfaceC133076NiArr2[i2]) {
                    c54295QzpArr2[i2] = new C54295Qzp(this, interfaceC133076NiArr2[i2]);
                }
            }
            interfaceC133076NiArr[i2] = c54295QzpArr2[i2];
        }
        return jCul;
    }
}
