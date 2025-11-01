package p000X;

/* loaded from: classes9.dex */
public final class Ni7 implements OW5 {
    public final /* synthetic */ MZZ A00;
    public final /* synthetic */ OW6 A01;

    public Ni7(MZZ mzz, OW6 ow6) {
        this.A00 = mzz;
        this.A01 = ow6;
    }

    @Override // p000X.OW5
    public void CXf(EnumC40006IyV enumC40006IyV) {
        this.A00.A01(enumC40006IyV);
        this.A01.CXf(enumC40006IyV);
    }

    @Override // p000X.OW5
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A01.C4w();
    }
}
