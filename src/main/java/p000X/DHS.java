package p000X;

/* loaded from: classes6.dex */
public final class DHS implements E9D {
    public final /* synthetic */ E9D A00;
    public final /* synthetic */ D51 A01;

    public DHS(E9D e9d, D51 d51) {
        this.A00 = e9d;
        this.A01 = d51;
    }

    @Override // p000X.E9D
    public void CXg(MS2 ms2) {
        this.A00.CXg(ms2);
        D51 d51 = D51.$redex_init_class;
    }

    @Override // p000X.E9D
    public void onFailure(Exception exc) {
        C24750yX.A0G(exc, 0);
        D51 d51 = D51.$redex_init_class;
        this.A00.onFailure(exc);
    }
}
