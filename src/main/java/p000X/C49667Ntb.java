package p000X;

import com.facebook.messaging.accountlogin.AccountLoginActivity;

/* renamed from: X.Ntb */
/* loaded from: classes9.dex */
public final class C49667Ntb implements InterfaceC44456Kwy {
    public final /* synthetic */ C46182Lss A00;

    public C49667Ntb(C46182Lss c46182Lss) {
        this.A00 = c46182Lss;
    }

    @Override // p000X.InterfaceC44456Kwy
    public void C0Y() {
        C46182Lss c46182Lss = this.A00;
        ((AbstractC44967LEr) c46182Lss).A01.A04("rejected_tos_acceptance");
        InterfaceC50408ORj interfaceC50408ORj = c46182Lss.A04;
        if (interfaceC50408ORj != null) {
            NM3 nm3 = ((AccountLoginActivity) interfaceC50408ORj).A04;
            AnonymousClass066.A00(nm3);
            nm3.A01();
        }
        AbstractC22353AkE.A1B(c46182Lss);
    }

    @Override // p000X.InterfaceC44456Kwy
    public void CaQ() {
        this.A00.A1Z();
    }
}
