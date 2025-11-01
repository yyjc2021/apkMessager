package p000X;

/* loaded from: classes10.dex */
public final class R32 implements E9D {
    public final /* synthetic */ P3H A00;
    public final /* synthetic */ String A01;

    public R32(P3H p3h, String str) {
        this.A01 = str;
        this.A00 = p3h;
    }

    @Override // p000X.E9D
    public void CXg(MS2 ms2) {
        String str = this.A01;
        C24750yX.A0G(str, 0);
        C48168MvA c48168MvAA00 = NG2.A00(str);
        InterfaceC56160Rwz interfaceC56160RwzAfJ = this.A00.A00.AfJ(InterfaceC56142Rwh.A01);
        C24750yX.A0C(interfaceC56160RwzAfJ);
        ((InterfaceC56142Rwh) interfaceC56160RwzAfJ).Cyd(ms2.A01, null, new R2T(), c48168MvAA00, ms2.A02);
    }

    @Override // p000X.E9D
    public void onFailure(Exception exc) {
    }
}
