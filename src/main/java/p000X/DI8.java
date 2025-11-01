package p000X;

/* loaded from: classes6.dex */
public final class DI8 implements C4Z9 {

    /* renamed from: $t */
    public final int f1225$t;
    public final Object A00;

    public DI8(InterfaceC89104Dm interfaceC89104Dm, int i) {
        this.f1225$t = i;
        this.A00 = interfaceC89104Dm;
    }

    @Override // p000X.C4Z9
    public void C4b(String str) {
        switch (this.f1225$t) {
            case 0:
                C24750yX.A0G(str, 0);
                C18960nH.A0E("VideoLinkHandlerHelper", AbstractC10760Rg.A0Z("deidentified request provider failure: ", str));
                AbstractC22364AkP.A1A(str, (InterfaceC09350Kg) this.A00);
                break;
            case 1:
                C24750yX.A0G(str, 0);
                AbstractC22364AkP.A1A(str, (InterfaceC09350Kg) this.A00);
                break;
            case 2:
                C24750yX.A0G(str, 0);
                C18960nH.A0E("MessengerReelsViewerDataProviderImpl", AbstractC10760Rg.A0Z("deidentified request provider failure: ", str));
                AbstractC22364AkP.A1A(str, (InterfaceC09350Kg) this.A00);
                break;
            default:
                C24750yX.A0G(str, 0);
                AbstractC22364AkP.A1A(str, (InterfaceC09350Kg) this.A00);
                break;
        }
    }

    @Override // p000X.C4Z9
    public void CXj(C92434Tx c92434Tx) {
        C24750yX.A0G(c92434Tx, 0);
        ((InterfaceC09350Kg) this.A00).resumeWith(c92434Tx);
    }
}
