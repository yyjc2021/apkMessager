package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Set;

/* loaded from: classes9.dex */
public final class Lv5 extends AbstractC63362tn {
    public final /* synthetic */ C4GJ A00;
    public final /* synthetic */ LBO A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ InterfaceC44543KyP A05;
    public final /* synthetic */ InterfaceC44543KyP A06;
    public final /* synthetic */ String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lv5(C4GJ c4gj, LBO lbo, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, String str) {
        super("payments_get_server_request_response");
        this.A00 = c4gj;
        this.A07 = str;
        this.A01 = lbo;
        this.A03 = interfaceC44543KyP;
        this.A05 = interfaceC44543KyP2;
        this.A04 = interfaceC44543KyP3;
        this.A06 = interfaceC44543KyP4;
        this.A02 = c36624HaZ;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        C4GJ c4gj = this.A00;
        C46264LvG c46264LvG = new C46264LvG(c4gj);
        String str = this.A07;
        LBO lbo = this.A01;
        InterfaceC44543KyP interfaceC44543KyP = this.A03;
        InterfaceC44543KyP interfaceC44543KyP2 = this.A05;
        InterfaceC44543KyP interfaceC44543KyP3 = this.A04;
        NsT nsT = new NsT(1, c4gj, interfaceC44543KyP, this.A02, this.A06, interfaceC44543KyP3, lbo, interfaceC44543KyP2);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46264LvG.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, nsT);
        if (interfaceExecutorC879147rARm.CtE(new L7O(c46264LvG, mailboxFutureImplA06, str, 4))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
