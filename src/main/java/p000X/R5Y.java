package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public final class R5Y implements InterfaceC55800Rpu {
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ Handler A01;
    public final /* synthetic */ A54 A02;
    public final /* synthetic */ C54340R1n A03;
    public final /* synthetic */ InterfaceC55800Rpu A04;

    public R5Y(Handler handler, Handler handler2, A54 a54, C54340R1n c54340R1n, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A03 = c54340R1n;
        this.A02 = a54;
        this.A00 = handler;
        this.A04 = interfaceC55800Rpu;
        this.A01 = handler2;
    }

    @Override // p000X.InterfaceC55800Rpu
    public void C3H(AbstractC52316PkX abstractC52316PkX) {
        this.A04.C3H(abstractC52316PkX);
    }

    @Override // p000X.InterfaceC55800Rpu
    public void onSuccess() {
        C54340R1n c54340R1n = this.A03;
        C53937QjI c53937QjI = c54340R1n.A06;
        A54 a54 = this.A02;
        InterfaceC21926Ack interfaceC21926Ack = c54340R1n.A05;
        Handler handler = this.A00;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A04;
        Handler handler2 = this.A01;
        AbstractC50863Ofy.A1K(c53937QjI.A0G, "pr");
        if (c53937QjI.A09.post(new RVX(handler, handler2, interfaceC21926Ack, a54, c53937QjI, interfaceC55800Rpu))) {
            return;
        }
        handler2.post(new RunnableC54844RPv(c53937QjI, interfaceC55800Rpu));
    }
}
