package p000X;

/* loaded from: classes10.dex */
public final class R6J implements InterfaceC55910RsC, InterfaceC55538Rk5 {
    public float A00;
    public QYK A01;
    public QjH A02;
    public C8F9 A03;
    public boolean A04;
    public R6I A05;
    public R6I A06;

    public static final R6I A00(R6J r6j) {
        R6I r6i;
        QjH qjH = r6j.A02;
        if (qjH == null) {
            throw AnonymousClass001.A0P("GlRenderChain.init() must be called before getFrameBuffer()");
        }
        if (r6j.A04) {
            r6i = r6j.A05;
            if (r6i == null) {
                R6I r6i2 = new R6I(r6j.A01, new C51793P2y(), new C51788P2t(), true);
                qjH.A03(r6i2);
                r6j.A05 = r6i2;
                return r6i2;
            }
        } else {
            r6i = r6j.A06;
            if (r6i == null) {
                R6I r6i3 = new R6I(r6j.A01, new C51793P2y(), new C51788P2t(), true);
                qjH.A03(r6i3);
                r6j.A06 = r6i3;
                return r6i3;
            }
        }
        return r6i;
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        C24750yX.A0G(qjH, 0);
        this.A02 = qjH;
    }

    @Override // p000X.InterfaceC55910RsC
    public synchronized void release() {
        this.A05 = null;
        this.A06 = null;
    }
}
