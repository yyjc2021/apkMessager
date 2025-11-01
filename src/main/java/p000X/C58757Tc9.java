package p000X;

/* renamed from: X.Tc9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58757Tc9 implements InterfaceC60178UCi {
    public final float A00;
    public final float A01;

    public C58757Tc9(float f, float f2) {
        this.A00 = f;
        this.A01 = f2;
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A00;
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / this.A00;
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * this.A00;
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

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58757Tc9) {
                C58757Tc9 c58757Tc9 = (C58757Tc9) obj;
                if (Float.compare(this.A00, c58757Tc9.A00) != 0 || Float.compare(this.A01, c58757Tc9.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A00), this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0d("DensityImpl(density=", ", fontScale=", ')', this.A00, this.A01);
    }
}
