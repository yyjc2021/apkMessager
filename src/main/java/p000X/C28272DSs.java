package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.DSs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28272DSs implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ CAr A02;
    public final /* synthetic */ MailboxFutureImpl A03;

    public C28272DSs(CAr cAr, MailboxFutureImpl mailboxFutureImpl, int i, int i2) {
        this.A02 = cAr;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, AbstractC165617oR.A0R(), 0, 0, "MCAMailboxCommunityMessagingSearch", "CommunityMessagingSearchRankingScores", C22420AlK.A01(this, 29));
    }
}
