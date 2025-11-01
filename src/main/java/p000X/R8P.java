package p000X;

/* loaded from: classes10.dex */
public final class R8P implements InterfaceC55808Rq2 {
    public final C53390QFb A00;
    public final QQs A01;
    public final InterfaceC55698Rmz A02;
    public volatile int A03;
    public volatile InterfaceC55937Rso A04;
    public volatile Boolean A05;

    public R8P(C53390QFb c53390QFb) {
        this.A03 = 0;
        C54479R7m c54479R7m = new C54479R7m(this);
        this.A02 = c54479R7m;
        this.A00 = c53390QFb;
        QQs qQs = new QQs();
        this.A01 = qQs;
        qQs.A00 = c54479R7m;
    }

    @Override // p000X.InterfaceC55808Rq2
    public void AC6() {
        this.A01.A00();
    }

    @Override // p000X.InterfaceC55808Rq2
    public /* bridge */ /* synthetic */ Object BAr() {
        if (this.A05 == null) {
            throw AnonymousClass001.A0P("Configure Preview operation hasn't completed yet.");
        }
        if (this.A05.booleanValue()) {
            return this.A04;
        }
        throw new C55160RbY("Failed to configure preview.");
    }

    public R8P() {
        this(null);
    }
}
