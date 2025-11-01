package p000X;

import java.io.IOException;

/* renamed from: X.6Nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133086Nj implements InterfaceC165217nY, InterfaceC56111RwB {
    public long A00 = -9223372036854775807L;
    public InterfaceC56111RwB A01;
    public InterfaceC165217nY A02;
    public InterfaceC56006RuA A03;
    public final long A04;
    public final C132726Lz A05;
    public final InterfaceC163387kN A06;

    public C133086Nj(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        this.A05 = c132726Lz;
        this.A06 = interfaceC163387kN;
        this.A04 = j;
    }

    public void A00(C132726Lz c132726Lz) {
        long j = this.A04;
        long j2 = this.A00;
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        InterfaceC56006RuA interfaceC56006RuA = this.A03;
        if (interfaceC56006RuA == null) {
            AbstractC116205dI.A01(interfaceC56006RuA);
            throw C0RU.createAndThrow();
        }
        InterfaceC165217nY interfaceC165217nYALM = interfaceC56006RuA.ALM(c132726Lz, this.A06, j);
        this.A02 = interfaceC165217nYALM;
        if (this.A01 != null) {
            interfaceC165217nYALM.CiS(this, j);
        }
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) {
        InterfaceC165217nY interfaceC165217nY = this.A02;
        return interfaceC165217nY != null && interfaceC165217nY.AIC(c6oa);
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
        this.A02.AOY(j, z);
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        return this.A02.AY9(c116795eF, j);
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        InterfaceC165217nY interfaceC165217nY = this.A02;
        if (interfaceC165217nY == null) {
            return 0L;
        }
        return interfaceC165217nY.Acc(j);
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long Acf() {
        return this.A02.Acf();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        return this.A02.B20();
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        return this.A02.BKe();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        InterfaceC165217nY interfaceC165217nY = this.A02;
        return interfaceC165217nY != null && interfaceC165217nY.BYo();
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() throws IOException {
        try {
            InterfaceC165217nY interfaceC165217nY = this.A02;
            if (interfaceC165217nY != null) {
                interfaceC165217nY.Bjj();
                return;
            }
            InterfaceC56006RuA interfaceC56006RuA = this.A03;
            if (interfaceC56006RuA != null) {
                interfaceC56006RuA.Bjk();
            }
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // p000X.InterfaceC55605RlS
    public /* bridge */ /* synthetic */ void ByI(InterfaceC55948Rt3 interfaceC55948Rt3) {
        this.A01.ByI(this);
    }

    @Override // p000X.InterfaceC56111RwB
    public void CM0(InterfaceC165217nY interfaceC165217nY) {
        this.A01.CM0(this);
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        this.A01 = interfaceC56111RwB;
        InterfaceC165217nY interfaceC165217nY = this.A02;
        if (interfaceC165217nY != null) {
            long j2 = this.A04;
            long j3 = this.A00;
            if (j3 != -9223372036854775807L) {
                j2 = j3;
            }
            interfaceC165217nY.CiS(this, j2);
        }
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        return this.A02.Cku();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
        this.A02.Cln(j);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cuf(long j) {
        return this.A02.Cuf(j);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) {
        long j2 = this.A00;
        if (j2 == -9223372036854775807L || j != this.A04) {
            j2 = j;
        } else {
            this.A00 = -9223372036854775807L;
        }
        return this.A02.Cul(interfaceC133076NiArr, interfaceC132646LrArr, zArr, zArr2, j2);
    }
}
