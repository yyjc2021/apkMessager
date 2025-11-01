package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.List;

/* renamed from: X.Thb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59062Thb implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C52742Wq A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ PrivacyContext A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public C59062Thb(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Number number, String str, List list, int i, long j) {
        this.A02 = c52742Wq;
        this.A03 = mailboxFutureImpl;
        this.A04 = privacyContext;
        this.A00 = i;
        this.A01 = j;
        this.A07 = list;
        this.A05 = number;
        this.A06 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        PrivacyContext privacyContext = this.A04;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 77);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "SendBulkCommunityChannelInvitation", c56231RyfA00);
    }
}
