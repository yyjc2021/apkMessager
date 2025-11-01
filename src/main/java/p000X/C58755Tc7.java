package p000X;

/* renamed from: X.Tc7 */
/* loaded from: classes11.dex */
public final class C58755Tc7 implements InterfaceC60178UCi {
    public float A00;
    public float A01;
    public U9I A02;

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
    public float DF4(long j) {
        if (C58567TSv.A01(j) == 4294967296L) {
            return this.A02.AIU(AbstractC56224RyX.A03(j));
        }
        throw AnonymousClass001.A0P("Only Sp can convert to Px");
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
    public long DFE(float f) {
        return AbstractC58470THr.A00(this.A02.AIQ(f), 4294967296L);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58755Tc7) {
                C58755Tc7 c58755Tc7 = (C58755Tc7) obj;
                if (Float.compare(this.A00, c58755Tc7.A00) != 0 || Float.compare(this.A01, c58755Tc7.A01) != 0 || !C24750yX.areEqual(this.A02, c58755Tc7.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DensityWithConverter(density=");
        sbA0k.append(this.A00);
        sbA0k.append(", fontScale=");
        sbA0k.append(this.A01);
        sbA0k.append(", converter=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
