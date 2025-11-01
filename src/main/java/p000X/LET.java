package p000X;

/* loaded from: classes9.dex */
public final class LET implements InterfaceC50497OVo {

    /* renamed from: $t */
    public final int f2697$t;
    public final Object A00;

    public LET(InterfaceC89104Dm interfaceC89104Dm, int i) {
        this.f2697$t = i;
        this.A00 = interfaceC89104Dm;
    }

    @Override // p000X.InterfaceC50497OVo
    public /* bridge */ /* synthetic */ void C3M(Object obj) {
        Throwable th = (Throwable) obj;
        C24750yX.A0G(th, 0);
        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
        if (interfaceC89104Dm.BV1()) {
            interfaceC89104Dm.resumeWith(AbstractC22352AkD.A0u(th));
        }
    }

    @Override // p000X.InterfaceC50497OVo
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        if (this.f2697$t == 0) {
            InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
            if (interfaceC89104Dm.BV1()) {
                interfaceC89104Dm.resumeWith(C0Es.A00);
                return;
            }
            return;
        }
        C24750yX.A0G(obj, 0);
        InterfaceC89104Dm interfaceC89104Dm2 = (InterfaceC89104Dm) this.A00;
        if (interfaceC89104Dm2.BV1()) {
            interfaceC89104Dm2.resumeWith(obj);
        }
    }
}
