package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59019Tgq implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C52742Wq A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ MailboxFutureImpl A05;

    public C59019Tgq(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, int i, int i2, long j) {
        this.A03 = c52742Wq;
        this.A05 = mailboxFutureImpl;
        this.A04 = mailboxFutureImpl2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A04, false, 0, 1, MailboxFeature.listenForTaskCompletion(C52742Wq.A00, this.A05, mailbox), null, "MCAMailboxCommunity", "AcceptOrDeclineThreadRoleInvite", C56231Ryf.A00(this, 93));
    }
}
