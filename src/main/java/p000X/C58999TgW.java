package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TgW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58999TgW implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C52742Wq A03;
    public final /* synthetic */ MailboxFutureImpl A04;

    public C58999TgW(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, long j, long j2, long j3) {
        this.A03 = c52742Wq;
        this.A04 = mailboxFutureImpl;
        this.A00 = j;
        this.A02 = j2;
        this.A01 = j3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A04;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 57);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxCommunity", "IssueBulkDeleteCommunityChatSpamMessages", c56231RyfA00);
    }
}
