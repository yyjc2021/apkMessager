package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgo */
/* loaded from: classes11.dex */
public final class C59017Tgo implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C52742Wq A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ String A05;

    public C59017Tgo(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, String str, int i, long j, long j2) {
        this.A03 = c52742Wq;
        this.A04 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A05 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A04;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 82);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxCommunity", "UpdatePendingMemberChatSuggestionStatus", c56231RyfA00);
    }
}
