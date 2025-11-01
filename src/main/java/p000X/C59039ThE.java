package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.ThE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59039ThE implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C52742Wq A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ PrivacyContext A05;
    public final /* synthetic */ Number A06;

    public C59039ThE(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Number number, int i, long j, long j2) {
        this.A03 = c52742Wq;
        this.A04 = mailboxFutureImpl;
        this.A05 = privacyContext;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A06 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A04;
        MailboxNullable mailboxNullableA0x = ECF.A0x(null);
        PrivacyContext privacyContext = this.A05;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 58);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0x, 0, 1, null, privacyContext, "MCAMailboxCommunity", "IssueCommunityAdminModerationActionsFetch", c56231RyfA00);
    }
}
