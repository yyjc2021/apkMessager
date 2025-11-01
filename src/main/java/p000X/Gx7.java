package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class Gx7 implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ F7l A05;

    public Gx7(MailboxFutureImpl mailboxFutureImpl, F7l f7l, double d, int i, int i2, long j) {
        this.A05 = f7l;
        this.A04 = mailboxFutureImpl;
        this.A02 = i;
        this.A00 = d;
        this.A01 = i2;
        this.A03 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A04, C18N.A0g(), this.A02, 1, "MCAMailboxRanking", "UpdateRetrievalCandidates", ECV.A02(this, 153));
    }
}
