package p000X;

/* renamed from: X.AAo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21158AAo implements InterfaceC22097Aff {
    public final /* synthetic */ InterfaceC22084AfR A00;
    public final /* synthetic */ C8FU A01;
    public final /* synthetic */ C54057QnH A02;

    public C21158AAo(InterfaceC22084AfR interfaceC22084AfR, C8FU c8fu, C54057QnH c54057QnH) {
        this.A01 = c8fu;
        this.A02 = c54057QnH;
        this.A00 = interfaceC22084AfR;
    }

    @Override // p000X.InterfaceC22097Aff
    public void ASQ(Exception exc) {
        this.A00.onFailure(exc);
    }

    @Override // p000X.InterfaceC22097Aff
    public /* bridge */ /* synthetic */ void DE3() {
        C8FU c8fu = this.A01;
        C8FU.A00(c8fu, c8fu.A02, this.A02);
        this.A00.CYM();
    }
}
