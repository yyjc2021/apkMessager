package p000X;

/* loaded from: classes6.dex */
public final class DI6 implements C4Z9 {
    public final /* synthetic */ InterfaceC89104Dm A00;

    public DI6(InterfaceC89104Dm interfaceC89104Dm) {
        this.A00 = interfaceC89104Dm;
    }

    @Override // p000X.C4Z9
    public void C4b(String str) {
        C24750yX.A0G(str, 0);
        C18960nH.A0E(AbstractC93724aA.A00(109), AbstractC10760Rg.A0Z("deidentified request provider failure: ", str));
        InterfaceC89104Dm interfaceC89104Dm = this.A00;
        if (interfaceC89104Dm.BV1()) {
            AbstractC22364AkP.A1A(str, interfaceC89104Dm);
        }
    }

    @Override // p000X.C4Z9
    public void CXj(C92434Tx c92434Tx) {
        C24750yX.A0G(c92434Tx, 0);
        InterfaceC89104Dm interfaceC89104Dm = this.A00;
        if (interfaceC89104Dm.BV1()) {
            interfaceC89104Dm.resumeWith(c92434Tx);
        }
    }
}
