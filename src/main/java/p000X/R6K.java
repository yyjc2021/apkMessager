package p000X;

/* loaded from: classes10.dex */
public final class R6K implements InterfaceC55910RsC, InterfaceC55538Rk5 {
    public int A00;
    public int A01;
    public InterfaceC55992Rtt A02;
    public InterfaceC22245AiP A03;
    public boolean A04;
    public final InterfaceC55635Rlx A05;
    public final C8DF A06;
    public final C8DS A07;
    public final C8D8 A08;

    public R6K(InterfaceC55635Rlx interfaceC55635Rlx) {
        this.A05 = interfaceC55635Rlx;
        C8DF c8df = new C8DF();
        c8df.A01 = null;
        float[] fArr = C8DF.A06;
        c8df.A04 = fArr;
        c8df.A05 = fArr;
        c8df.A03 = fArr;
        this.A06 = c8df;
        this.A08 = new C8D8(true);
        this.A07 = new C8DS();
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        C24750yX.A0G(interfaceC55992Rtt, 0);
        this.A02 = interfaceC55992Rtt;
        InterfaceC22245AiP interfaceC22245AiP = this.A03;
        if (interfaceC22245AiP != null) {
            interfaceC22245AiP.CYc(interfaceC55992Rtt.B7k());
        }
        C8D8 c8d8 = this.A08;
        InterfaceC55907Rs9 interfaceC55907Rs9B7k = interfaceC55992Rtt.B7k();
        C24750yX.A0C(interfaceC55907Rs9B7k);
        c8d8.A00 = interfaceC55907Rs9B7k;
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        InterfaceC22245AiP interfaceC22245AiP = this.A03;
        if (interfaceC22245AiP != null) {
            interfaceC22245AiP.CYe();
        }
        this.A08.CYe();
        this.A02 = null;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        InterfaceC22245AiP interfaceC22245AiP = this.A03;
        InterfaceC22245AiP interfaceC22245AiP2 = ((R6K) obj).A03;
        if (interfaceC22245AiP != interfaceC22245AiP2) {
            return interfaceC22245AiP != null && interfaceC22245AiP.equals(interfaceC22245AiP2);
        }
        return true;
    }

    public int hashCode() {
        InterfaceC22245AiP interfaceC22245AiP = this.A03;
        if (interfaceC22245AiP != null) {
            return interfaceC22245AiP.hashCode();
        }
        return 0;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GlLegacyRenderer(");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    public R6K() {
        this(new C54374R2y());
    }
}
