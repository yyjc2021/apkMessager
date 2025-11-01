package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* renamed from: X.ThS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59053ThS implements MailboxCallback {

    /* renamed from: $t */
    public final int f3394$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C59053ThS(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, List list, int i, int i2, long j) {
        this.f3394$t = i2;
        this.A02 = c52742Wq;
        this.A04 = mailboxFutureImpl;
        this.A03 = mailboxFutureImpl2;
        this.A00 = i;
        this.A01 = j;
        this.A05 = list;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C56231Ryf c56231RyfA00;
        PrivacyContext privacyContext;
        String str;
        String str2;
        int i = this.f3394$t;
        Mailbox mailbox = (Mailbox) obj;
        NotificationScope notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A04);
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        switch (i) {
            case 0:
                c56231RyfA00 = C56231Ryf.A00(this, 45);
                privacyContext = null;
                str = "MCAMailboxCommunity";
                str2 = "CancelThreadRoleInvite";
                break;
            case 1:
                c56231RyfA00 = C56231Ryf.A00(this, 76);
                privacyContext = null;
                str = "MCAMailboxCommunity";
                str2 = "RemoveThreadRole";
                break;
            default:
                c56231RyfA00 = C56231Ryf.A00(this, 78);
                privacyContext = null;
                str = "MCAMailboxCommunity";
                str2 = "SendThreadRoleInvite";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
    }
}
