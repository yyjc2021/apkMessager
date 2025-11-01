package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Qzf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54285Qzf implements InterfaceC165217nY, InterfaceC56111RwB {
    public long A00;
    public InterfaceC56111RwB A01;
    public InterfaceC165217nY A02;

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) {
        return this.A02.AIC(new C6OA(c6oa.A00, c6oa.A01, c6oa.A02 - this.A00));
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
        this.A02.AOY(j - this.A00, z);
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        InterfaceC165217nY interfaceC165217nY = this.A02;
        long j2 = this.A00;
        return interfaceC165217nY.AY9(c116795eF, j - j2) + j2;
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        return this.A02.Acc(j);
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long Acf() {
        long jAcf = this.A02.Acf();
        if (jAcf != Long.MIN_VALUE) {
            return this.A00 + jAcf;
        }
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        long jB20 = this.A02.B20();
        if (jB20 != Long.MIN_VALUE) {
            return this.A00 + jB20;
        }
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        return this.A02.BKe();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A02.BYo();
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() {
        this.A02.Bjj();
    }

    @Override // p000X.InterfaceC55605RlS
    public /* bridge */ /* synthetic */ void ByI(InterfaceC55948Rt3 interfaceC55948Rt3) {
        InterfaceC56111RwB interfaceC56111RwB = this.A01;
        AbstractC116205dI.A01(interfaceC56111RwB);
        interfaceC56111RwB.ByI(this);
    }

    @Override // p000X.InterfaceC56111RwB
    public void CM0(InterfaceC165217nY interfaceC165217nY) {
        InterfaceC56111RwB interfaceC56111RwB = this.A01;
        AbstractC116205dI.A01(interfaceC56111RwB);
        interfaceC56111RwB.CM0(this);
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        this.A01 = interfaceC56111RwB;
        this.A02.CiS(this, j - this.A00);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        long jCku = this.A02.Cku();
        if (jCku != -9223372036854775807L) {
            return this.A00 + jCku;
        }
        return -9223372036854775807L;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
        this.A02.Cln(j - this.A00);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cuf(long j) {
        InterfaceC165217nY interfaceC165217nY = this.A02;
        long j2 = this.A00;
        return interfaceC165217nY.Cuf(j - j2) + j2;
    }

    @Override // p000X.InterfaceC165217nY
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        int length = interfaceC133076NiArr.length;
        InterfaceC133076Ni[] interfaceC133076NiArr2 = new InterfaceC133076Ni[length];
        int i = 0;
        while (true) {
            InterfaceC133076Ni interfaceC133076Ni = null;
            if (i >= length) {
                break;
            }
            C54292Qzm c54292Qzm = (C54292Qzm) interfaceC133076NiArr[i];
            if (c54292Qzm != null) {
                interfaceC133076Ni = c54292Qzm.A01;
            }
            interfaceC133076NiArr2[i] = interfaceC133076Ni;
            i++;
        }
        InterfaceC165217nY interfaceC165217nY = this.A02;
        long j2 = this.A00;
        long jCul = interfaceC165217nY.Cul(interfaceC133076NiArr2, interfaceC132646LrArr, zArr, zArr2, j - j2);
        for (int i2 = 0; i2 < length; i2++) {
            InterfaceC133076Ni interfaceC133076Ni2 = interfaceC133076NiArr2[i2];
            if (interfaceC133076Ni2 == null) {
                interfaceC133076NiArr[i2] = null;
            } else {
                InterfaceC133076Ni interfaceC133076Ni3 = interfaceC133076NiArr[i2];
                if (interfaceC133076Ni3 == null || ((C54292Qzm) interfaceC133076Ni3).A01 != interfaceC133076Ni2) {
                    C54292Qzm c54292Qzm2 = new C54292Qzm();
                    c54292Qzm2.A01 = interfaceC133076Ni2;
                    c54292Qzm2.A00 = j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC133076NiArr[i2] = c54292Qzm2;
                }
            }
        }
        return jCul + j2;
    }
}
