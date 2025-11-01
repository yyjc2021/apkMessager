package p000X;

/* renamed from: X.Qze, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54284Qze implements InterfaceC165217nY {
    public InterfaceC56111RwB A00;
    public InterfaceC165217nY A01;
    public C52633Pqf A02;
    public boolean A03;
    public boolean A04;

    public static long A00(C54284Qze c54284Qze, InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        InterfaceC132646Lr[] interfaceC132646LrArr2;
        int length;
        C52633Pqf c52633Pqf = c54284Qze.A02;
        if (c52633Pqf != null) {
            int length2 = interfaceC133076NiArr.length;
            InterfaceC133076Ni[] interfaceC133076NiArr2 = c52633Pqf.A01;
            int length3 = interfaceC133076NiArr2.length;
            AbstractC116205dI.A06(AnonymousClass001.A1P(length2, length3));
            long jCul = c52633Pqf.A00;
            if (j == jCul) {
                boolean[] zArr3 = c52633Pqf.A04;
                InterfaceC132646Lr[] interfaceC132646LrArr3 = c52633Pqf.A02;
                boolean z = false;
                for (int i = 0; i < interfaceC132646LrArr.length; i++) {
                    InterfaceC132646Lr interfaceC132646Lr = interfaceC132646LrArr[i];
                    InterfaceC132646Lr interfaceC132646Lr2 = interfaceC132646LrArr3[i];
                    if (interfaceC132646Lr != null || interfaceC132646Lr2 != null) {
                        boolean[] zArr4 = c52633Pqf.A03;
                        zArr4[i] = false;
                        if (interfaceC132646Lr == null) {
                            interfaceC132646LrArr2 = c52633Pqf.A02;
                            interfaceC132646Lr = null;
                        } else {
                            if (interfaceC132646Lr2 != null && AbstractC57752iI.A00(interfaceC132646Lr.BKd(), interfaceC132646Lr2.BKd()) && (length = interfaceC132646Lr.length()) == interfaceC132646Lr2.length()) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 < length) {
                                        if (interfaceC132646Lr.Asu(i2) != interfaceC132646Lr2.Asu(i2)) {
                                            break;
                                        }
                                        i2++;
                                    } else {
                                        int i3 = interfaceC132646Lr.BKd().A02;
                                        if (i3 == 2 || i3 == 1 || interfaceC132646Lr.BCp() == interfaceC132646Lr2.BCp()) {
                                            zArr4[i] = true;
                                        }
                                    }
                                }
                            }
                            interfaceC132646LrArr2 = c52633Pqf.A02;
                        }
                        interfaceC132646LrArr2[i] = interfaceC132646Lr;
                        z = true;
                    }
                }
                if (z) {
                    zArr3 = new boolean[zArr3.length];
                    InterfaceC165217nY interfaceC165217nY = c54284Qze.A01;
                    InterfaceC132646Lr[] interfaceC132646LrArr4 = c52633Pqf.A02;
                    boolean[] zArr5 = c52633Pqf.A03;
                    jCul = interfaceC165217nY.Cul(c52633Pqf.A01, interfaceC132646LrArr4, zArr5, zArr3, jCul);
                    for (int i4 = 0; i4 < zArr5.length; i4++) {
                        if (zArr5[i4]) {
                            zArr3[i4] = true;
                        }
                    }
                }
                InterfaceC133076Ni[] interfaceC133076NiArr3 = c52633Pqf.A01;
                System.arraycopy(interfaceC133076NiArr3, 0, interfaceC133076NiArr, 0, interfaceC133076NiArr3.length);
                System.arraycopy(zArr3, 0, zArr2, 0, zArr3.length);
                c54284Qze.A02 = null;
                return jCul;
            }
            for (int i5 = 0; i5 < length3; i5++) {
                if (interfaceC133076NiArr2[i5] != null) {
                    interfaceC133076NiArr[i5] = interfaceC133076NiArr2[i5];
                    zArr[i5] = false;
                }
            }
            c54284Qze.A02 = null;
        }
        return c54284Qze.A01.Cul(interfaceC133076NiArr, interfaceC132646LrArr, zArr, zArr2, j);
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) {
        return this.A01.AIC(c6oa);
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
        this.A01.AOY(j, z);
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        return this.A01.AY9(c116795eF, j);
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        return this.A01.Acc(j);
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long Acf() {
        return this.A01.Acf();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        return this.A01.B20();
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        return this.A01.BKe();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A01.BYo();
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() {
        this.A01.Bjj();
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        this.A00 = interfaceC56111RwB;
        if (this.A04) {
            interfaceC56111RwB.CM0(this);
        } else {
            if (this.A03) {
                return;
            }
            this.A03 = true;
            this.A01.CiS(new C54281Qzb(this), j);
        }
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        return this.A01.Cku();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
        this.A01.Cln(j);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cuf(long j) {
        return this.A01.Cuf(j);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        return A00(this, interfaceC133076NiArr, interfaceC132646LrArr, zArr, zArr2, j);
    }
}
