package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TfR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58943TfR implements InterfaceC36334HOj {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C22I A01;
    public final /* synthetic */ InterfaceC164947n1 A02;
    public final /* synthetic */ C56308S0a A03;
    public final /* synthetic */ String A04;

    public C58943TfR(C22I c22i, InterfaceC164947n1 interfaceC164947n1, C56308S0a c56308S0a, String str, long j) {
        this.A02 = interfaceC164947n1;
        this.A00 = j;
        this.A03 = c56308S0a;
        this.A04 = str;
        this.A01 = c22i;
    }

    @Override // p000X.InterfaceC36334HOj
    public void CYI(Integer num, Long l, String str, String str2, String str3, int i, int i2, long j) {
        C18O.A1M(str, 0, str3);
        InterfaceC164947n1 interfaceC164947n1 = this.A02;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint((int) this.A00, "receiver_fetch_over_graphql_END");
        }
        C56308S0a c56308S0a = this.A03;
        String str4 = this.A04;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56308S0a.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C59090Ti3(c56308S0a, mailboxFutureImpl, l, num, str4, str, str2, str3, i, i2, j), false);
        this.A01.A05(str);
    }

    @Override // p000X.InterfaceC36334HOj
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0H(AbstractC50862Ofx.A00(3), "fetchReceiverFetchCDNUrl, receiverFetchProvider onFailure", th);
        InterfaceC164947n1 interfaceC164947n1 = this.A02;
        if (interfaceC164947n1 != null) {
            int i = (int) this.A00;
            interfaceC164947n1.markerAnnotate(i, "error", th.getMessage());
            interfaceC164947n1.markerPoint(i, "receiver_fetch_over_graphql_FAIL");
        }
        this.A01.A03();
    }
}
