package p000X;

/* loaded from: classes10.dex */
public final class R65 implements InterfaceC55910RsC {
    public C8DC A00;
    public C51047Oj9 A01;
    public QYK A02;
    public InterfaceC55992Rtt A03;
    public Integer A04;

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        InterfaceC55992Rtt interfaceC55992Rtt2 = this.A03;
        if (interfaceC55992Rtt2 != null && interfaceC55992Rtt2 != interfaceC55992Rtt) {
            this.A02.A00(PhV.A0V);
        }
        this.A03 = interfaceC55992Rtt;
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        C51047Oj9 c51047Oj9 = this.A01;
        if (c51047Oj9 != null) {
            c51047Oj9.A02();
            this.A01 = null;
        }
        this.A03 = null;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }
}
