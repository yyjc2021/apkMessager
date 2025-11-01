package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.List;

/* loaded from: classes7.dex */
public final class GxM implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C52742Wq A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ PrivacyContext A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ List A06;

    public GxM(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Number number, List list, int i, long j) {
        this.A02 = c52742Wq;
        this.A03 = mailboxFutureImpl;
        this.A04 = privacyContext;
        this.A00 = i;
        this.A01 = j;
        this.A06 = list;
        this.A05 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        PrivacyContext privacyContext = this.A04;
        ECV ecvA02 = ECV.A02(this, 43);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "SendBulkCommunityInvitation", ecvA02);
    }
}
