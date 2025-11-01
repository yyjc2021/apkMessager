package p000X;

import com.facebook.common.dextricks.Constants;

/* renamed from: X.TaR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58654TaR implements InterfaceC60175UCf {
    public float A01;
    public float A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public AbstractC57225SjC A0B;
    public InterfaceC60085U7f A0C;
    public InterfaceC60178UCi A0D;
    public EnumC56738STv A0E;
    public boolean A0F;
    public float A02 = 1.0f;
    public float A03 = 1.0f;
    public float A00 = 1.0f;

    public C58654TaR() {
        long j = AbstractC57759Suh.A00;
        this.A07 = j;
        this.A09 = j;
        this.A01 = 8.0f;
        this.A0A = TGS.A01;
        this.A0C = AbstractC57760Sui.A00;
        this.A08 = 9205357640488583168L;
        this.A0D = new C58757Tc9(1.0f, 1.0f);
        this.A0E = EnumC56738STv.A02;
        this.A05 = 3;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A0D.AjX();
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A0D.ApI();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.InterfaceC60175UCf
    public void Cw7(float f) {
        if (this.A00 != f) {
            this.A06 |= 4;
            this.A00 = f;
        }
    }

    @Override // p000X.InterfaceC60175UCf
    public void CwA(long j) {
        long j2 = this.A07;
        long j3 = TVs.A01;
        if (j2 != j) {
            this.A06 |= 64;
            this.A07 = j;
        }
    }

    @Override // p000X.InterfaceC60175UCf
    public void CxM(boolean z) {
        if (this.A0F != z) {
            this.A06 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            this.A0F = z;
        }
    }

    @Override // p000X.InterfaceC60175UCf
    public void D4H(float f) {
        if (this.A02 != f) {
            this.A06 |= 1;
            this.A02 = f;
        }
    }

    @Override // p000X.InterfaceC60175UCf
    public void D4I(float f) {
        if (this.A03 != f) {
            this.A06 |= 2;
            this.A03 = f;
        }
    }

    @Override // p000X.InterfaceC60175UCf
    public void D4Z(InterfaceC60085U7f interfaceC60085U7f) {
        if (C24750yX.areEqual(this.A0C, interfaceC60085U7f)) {
            return;
        }
        this.A06 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        this.A0C = interfaceC60085U7f;
    }

    @Override // p000X.InterfaceC60175UCf
    public void D4r(long j) {
        long j2 = this.A09;
        long j3 = TVs.A01;
        if (j2 != j) {
            this.A06 |= 128;
            this.A09 = j;
        }
    }

    @Override // p000X.InterfaceC60175UCf
    public void D5m(long j) {
        long j2 = this.A0A;
        long j3 = TGS.A01;
        if (j2 != j) {
            this.A06 |= 4096;
            this.A0A = j;
        }
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / this.A0D.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * this.A0D.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFD(long j) {
        return AbstractC58547TNg.A02(this, j);
    }

    @Override // p000X.UAA
    public /* synthetic */ long DFE(float f) {
        return AbstractC58469THq.A01(this, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }
}
