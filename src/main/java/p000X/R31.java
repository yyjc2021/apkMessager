package p000X;

/* loaded from: classes10.dex */
public final class R31 implements E9D {
    public final /* synthetic */ C52730PsO A00;

    public R31(C52730PsO c52730PsO) {
        this.A00 = c52730PsO;
    }

    @Override // p000X.E9D
    public void CXg(MS2 ms2) {
        C52730PsO c52730PsO = this.A00;
        String str = c52730PsO.A0L;
        C24750yX.A0G(str, 0);
        C48168MvA c48168MvAA00 = NG2.A00(str);
        c52730PsO.A06.Cyd(ms2.A01, c52730PsO.A05, new R2U(c52730PsO, 1), c48168MvAA00, ms2.A02);
    }

    @Override // p000X.E9D
    public void onFailure(Exception exc) {
        C24750yX.A0G(exc, 0);
    }
}
