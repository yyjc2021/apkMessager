package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.DSz */
/* loaded from: classes6.dex */
public final class C28279DSz implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ CB5 A03;
    public final /* synthetic */ boolean A04;

    public C28279DSz(MailboxFutureImpl mailboxFutureImpl, CB5 cb5, long j, long j2, boolean z) {
        this.A03 = cb5;
        this.A02 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, new C27252CrQ(), 0, 1, AbstractC56223RyW.A00(76), "MessageDataForAIReview", C22420AlK.A01(this, 71));
    }
}
