package p000X;

import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.1P8 */
/* loaded from: classes2.dex */
public final class C1P8 {
    public final InterfaceC90234Iy A02;
    public final C1Ae A05;
    public final InterfaceC90234Iy A01 = (InterfaceC90234Iy) C272118f.A01(66267);
    public final C4BJ A00 = (C4BJ) C272118f.A01(66262);
    public final C4Hc A04 = new C4Hc() { // from class: X.1P9
        public C1P9() {
        }

        @Override // p000X.C4Hc
        public void AFD() {
            C1P8 c1p8 = this.A00;
            c1p8.A01.Chh();
            c1p8.A02.Chh();
        }
    };
    public final C4Hc A03 = new C4Hc() { // from class: X.1PA
        @Override // p000X.C4Hc
        public void AFD() {
        }
    };

    public C1P8(C1Ae c1Ae) {
        this.A05 = c1Ae;
        this.A02 = (InterfaceC90234Iy) AbstractC272018e.A08(null, c1Ae.A00.A00, 65552);
    }

    public final C4Hc A00(C4FP c4fp) {
        InterfaceC90234Iy interfaceC90234Iy;
        ViewerContext viewerContextB40;
        ViewerContext viewerContextBO7;
        if (c4fp == null || (viewerContextBO7 = c4fp.BO7()) == null || viewerContextBO7 == ViewerContext.A01) {
            interfaceC90234Iy = this.A02;
            if (interfaceC90234Iy.B40() == null) {
                return this.A03;
            }
            this.A01.Cjs(interfaceC90234Iy.B40());
            viewerContextB40 = interfaceC90234Iy.B40();
        } else {
            this.A01.Cjs(viewerContextBO7);
            interfaceC90234Iy = this.A02;
            viewerContextB40 = c4fp.BO7();
        }
        interfaceC90234Iy.Cjs(viewerContextB40);
        return this.A04;
    }
}
