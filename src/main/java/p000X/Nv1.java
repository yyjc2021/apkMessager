package p000X;

/* loaded from: classes9.dex */
public final class Nv1 implements InterfaceC50513OWf {

    /* renamed from: $t */
    public final int f2943$t;
    public final Object A00;

    public Nv1(int i) {
        MGn mGn;
        this.f2943$t = i;
        switch (i) {
            case 0:
            case 2:
            case 3:
                mGn = MGn.A0A;
                break;
            case 1:
            default:
                mGn = MGn.A04;
                break;
        }
        this.A00 = mGn;
    }

    @Override // p000X.InterfaceC50513OWf
    public /* synthetic */ String Aip() {
        switch (this.f2943$t) {
            case 0:
            case 2:
            case 3:
                return "";
            case 1:
                return "Inline initialization failed";
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC50513OWf
    public MGn BAn() {
        return (MGn) this.A00;
    }
}
