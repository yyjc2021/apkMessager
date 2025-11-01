package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgr */
/* loaded from: classes11.dex */
public final class C59020Tgr implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ CBN A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;

    public C59020Tgr(CBN cbn, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, int i, long j) {
        this.A02 = cbn;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A05 = number;
        this.A04 = number2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, false, 0, 1, AbstractC22351AkC.A00(109), "ThreadCentricThreadsRangesQuery", C56231Ryf.A00(this, 128));
    }
}
