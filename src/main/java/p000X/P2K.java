package p000X;

/* loaded from: classes10.dex */
public final class P2K extends P37 implements InterfaceC56127RwS {
    public final InterfaceC56158Rwx A00;
    public final InterfaceC56157Rww A01;
    public volatile InterfaceC56135Rwa A02;
    public volatile InterfaceC56152Rwr A03;
    public volatile C54043Qmt A04;

    public P2K(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        Q6E q6e = InterfaceC56158Rwx.A00;
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((P37) this).A00;
        this.A00 = InterfaceC56103Rvt.A02(interfaceC56103Rvt2, q6e);
        this.A01 = (InterfaceC56157Rww) interfaceC56103Rvt2.AfK(InterfaceC56157Rww.A00);
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        P3F p3f = InterfaceC56133RwY.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P37) this).A00;
        this.A04 = ((P2Y) ((InterfaceC56133RwY) interfaceC56103Rvt.AfJ(p3f))).A02;
        P3F p3f2 = InterfaceC56135Rwa.A00;
        if (interfaceC56103Rvt.BVx(p3f2)) {
            this.A02 = (InterfaceC56135Rwa) interfaceC56103Rvt.AfJ(p3f2);
        }
        P3F p3f3 = InterfaceC56152Rwr.A00;
        if (interfaceC56103Rvt.BVx(p3f3)) {
            this.A03 = (InterfaceC56152Rwr) interfaceC56103Rvt.AfJ(p3f3);
        }
    }

    @Override // p000X.InterfaceC56159Rwy
    public P39 Auq() {
        return InterfaceC56127RwS.A00;
    }

    @Override // p000X.InterfaceC56127RwS
    public void B72(QQJ qqj) {
        AbstractC21080A2f.A02(this.A00, C0RG.A01, "BasicPhotoCaptureCoordinator", hashCode());
        C54043Qmt c54043Qmt = this.A04;
        P3T p3t = new P3T(qqj, this, 2);
        if (c54043Qmt == null) {
            p3t.A03(AnonymousClass001.A0P("CameraViewController is null"));
        } else {
            c54043Qmt.A0P.B6x(p3t);
        }
    }
}
