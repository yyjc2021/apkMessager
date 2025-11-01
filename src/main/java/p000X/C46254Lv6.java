package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Set;

/* renamed from: X.Lv6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46254Lv6 extends AbstractC63362tn {

    /* renamed from: $t */
    public final int f2768$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final String A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46254Lv6(C4GJ c4gj, LBO lbo, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, String str, String str2, int i) {
        super("payments_get_server_request_response");
        this.f2768$t = i;
        this.A04 = c4gj;
        this.A08 = str;
        this.A05 = lbo;
        if (i != 0) {
            this.A02 = interfaceC44543KyP;
            this.A01 = interfaceC44543KyP2;
            this.A03 = interfaceC44543KyP3;
            this.A07 = str2;
            this.A06 = interfaceC44543KyP4;
        } else {
            this.A06 = interfaceC44543KyP;
            this.A03 = interfaceC44543KyP2;
            this.A02 = interfaceC44543KyP3;
            this.A01 = interfaceC44543KyP4;
            this.A07 = str2;
        }
        this.A00 = c36624HaZ;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        InterfaceC44543KyP interfaceC44543KyP;
        InterfaceC44543KyP interfaceC44543KyP2;
        InterfaceC44543KyP interfaceC44543KyP3;
        InterfaceC44543KyP interfaceC44543KyP4;
        String str;
        C36624HaZ c36624HaZ;
        int i;
        int i2 = this.f2768$t;
        C4GJ c4gj = (C4GJ) this.A04;
        C46264LvG c46264LvG = new C46264LvG(c4gj);
        String str2 = this.A08;
        LBO lbo = (LBO) this.A05;
        if (i2 != 0) {
            interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
            interfaceC44543KyP2 = (InterfaceC44543KyP) this.A01;
            interfaceC44543KyP3 = (InterfaceC44543KyP) this.A03;
            str = this.A07;
            interfaceC44543KyP4 = (InterfaceC44543KyP) this.A06;
            c36624HaZ = (C36624HaZ) this.A00;
            i = 3;
        } else {
            interfaceC44543KyP = (InterfaceC44543KyP) this.A06;
            interfaceC44543KyP2 = (InterfaceC44543KyP) this.A03;
            interfaceC44543KyP3 = (InterfaceC44543KyP) this.A02;
            interfaceC44543KyP4 = (InterfaceC44543KyP) this.A01;
            str = this.A07;
            c36624HaZ = (C36624HaZ) this.A00;
            i = 2;
        }
        C49661Nsv c49661Nsv = new C49661Nsv(c4gj, lbo, c36624HaZ, interfaceC44543KyP, interfaceC44543KyP2, interfaceC44543KyP3, interfaceC44543KyP4, str, i);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46264LvG.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c49661Nsv);
        if (interfaceExecutorC879147rARm.CtE(new L7O(c46264LvG, mailboxFutureImplA06, str2, 4))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
