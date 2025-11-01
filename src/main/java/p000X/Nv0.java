package p000X;

/* loaded from: classes9.dex */
public final class Nv0 implements InterfaceC50513OWf {

    /* renamed from: $t */
    public final int f2942$t;
    public final Object A00;

    public Nv0(int i) {
        MGn mGn;
        this.f2942$t = i;
        switch (i) {
            case 0:
                mGn = MGn.A0A;
                break;
            case 1:
                mGn = MGn.A04;
                break;
            case 2:
            case 4:
                mGn = MGn.A0D;
                break;
            case 3:
            default:
                mGn = MGn.A03;
                break;
        }
        this.A00 = mGn;
    }

    @Override // p000X.InterfaceC50513OWf
    public /* synthetic */ String Aip() {
        return "";
    }

    @Override // p000X.InterfaceC50513OWf
    public MGn BAn() {
        return (MGn) this.A00;
    }
}
