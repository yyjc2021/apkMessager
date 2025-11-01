package p000X;

/* loaded from: classes9.dex */
public final class Ni6 implements OW5 {
    public final /* synthetic */ MZZ A00;

    public Ni6(MZZ mzz) {
        this.A00 = mzz;
    }

    @Override // p000X.OW5
    public void CXf(EnumC40006IyV enumC40006IyV) {
        MZZ mzz = this.A00;
        mzz.A01(enumC40006IyV);
        mzz.A05 = false;
    }

    @Override // p000X.OW5
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        MZZ mzz = this.A00;
        th.getMessage();
        mzz.A05 = false;
    }
}
