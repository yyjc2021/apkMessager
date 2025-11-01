package p000X;

/* loaded from: classes8.dex */
public final class KDX implements InterfaceC44451Kwt {
    public final /* synthetic */ C42348K4b A00;

    public KDX(C42348K4b c42348K4b) {
        this.A00 = c42348K4b;
    }

    @Override // p000X.InterfaceC44451Kwt
    public void Bzr() {
        C42348K4b c42348K4b = this.A00;
        if (!c42348K4b.A0d.isEmpty() && c42348K4b.A0d.size() == 1 && (c42348K4b.A0d.get(0) instanceof C38787IZp)) {
            C42348K4b.A0B(c42348K4b, ((AbstractC42001JtZ) C42348K4b.A08(c42348K4b, 0)).A06);
        }
    }

    @Override // p000X.InterfaceC44451Kwt
    public void CAB(boolean z) {
        EnumC39851Ivw enumC39851Ivw;
        C40911JXo c40911JXo = this.A00.A0Q;
        if (c40911JXo != null) {
            C42041JuR c42041JuR = c40911JXo.A01;
            if (z) {
                enumC39851Ivw = EnumC39851Ivw.A02;
            } else if (c42041JuR.A0s != EnumC39851Ivw.A02) {
                return;
            } else {
                enumC39851Ivw = EnumC39851Ivw.A0I;
            }
            C42041JuR.A0H(c42041JuR, enumC39851Ivw);
        }
    }
}
