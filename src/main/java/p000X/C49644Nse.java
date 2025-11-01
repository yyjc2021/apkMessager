package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Nse */
/* loaded from: classes9.dex */
public final class C49644Nse implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ MailboxCallback A04;
    public final /* synthetic */ MailboxCallback A05;
    public final /* synthetic */ C46268LvK A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    public C49644Nse(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, C46268LvK c46268LvK, String str, String str2, long j, long j2, long j3, long j4, boolean z) {
        this.A09 = z;
        this.A06 = c46268LvK;
        this.A03 = j;
        this.A07 = str;
        this.A02 = j2;
        this.A08 = str2;
        this.A01 = j3;
        this.A00 = j4;
        this.A04 = mailboxCallback;
        this.A05 = mailboxCallback2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        long j = (ecsA0e == null || C18N.A04(ecsA0e) <= 0) ? 0L : ecsA0e.mResultSet.getLong(0, 0);
        if (!this.A09) {
            C46268LvK c46268LvK = this.A06;
            long j2 = this.A00;
            long j3 = this.A03;
            String str = this.A07;
            long j4 = this.A01;
            long j5 = this.A02;
            c46268LvK.A01(this.A04, this.A05, null, str, this.A08, AbstractC47394MhP.A00(C0RG.A00), j2, j3, j4, j5, j, true);
            return;
        }
        C46268LvK c46268LvK2 = this.A06;
        long j6 = this.A03;
        String str2 = this.A07;
        long j7 = this.A02;
        int iA00 = AbstractC47394MhP.A00(C0RG.A00);
        String str3 = this.A08;
        long j8 = this.A01;
        long j9 = this.A00;
        MailboxCallback mailboxCallback = this.A04;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46268LvK2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C49640Nsa(mailboxFutureImplA06, c46268LvK2, str2, str3, iA00, j6, j7, j8, j9))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
