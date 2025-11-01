package p000X;

/* renamed from: X.Gbv */
/* loaded from: classes7.dex */
public final class C34584Gbv implements InterfaceC36416HRw, HRT {

    /* renamed from: $t */
    public final int f1820$t;
    public final Object A00;

    public C34584Gbv(Object obj, int i) {
        this.f1820$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        switch (this.f1820$t) {
            case 0:
                ((EGB) this.A00).A05(th);
                break;
            case 1:
                break;
            default:
                C34965GiI.A00((C34965GiI) this.A00);
                break;
        }
    }

    @Override // p000X.InterfaceC36416HRw
    public void onSuccess() {
        if (2 - this.f1820$t != 0) {
            ((EGB) this.A00).A03();
        } else {
            C34965GiI.A00((C34965GiI) this.A00);
        }
    }
}
