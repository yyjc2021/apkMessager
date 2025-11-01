package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Thp */
/* loaded from: classes11.dex */
public final class C59076Thp implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ F7s A04;
    public final /* synthetic */ Object A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public C59076Thp(MailboxFutureImpl mailboxFutureImpl, F7s f7s, Object obj, String str, String str2, int i, long j, long j2) {
        this.A04 = f7s;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A06 = str;
        this.A05 = obj;
        this.A07 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxTamReportingShim", "TamSendImpersonationReportShim", C56230Rye.A00(this, 30));
    }
}
