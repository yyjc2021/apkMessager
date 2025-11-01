package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class NsD implements MailboxCallback {

    /* renamed from: $t */
    public final int f2919$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public NsD(int i, int i2, long j, Object obj, Object obj2, Object obj3) {
        this.f2919$t = i2;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = j;
        this.A04 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.f2919$t != 0) {
            String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 17);
            NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 54);
            ECF.A1U(notificationScopeA00, this.A03, strA1G);
            MailboxSDKJNI.dispatchVJOOO(78, this.A01, mailbox, this.A04, notificationScopeA00);
            return;
        }
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        L7S l7sA00 = L7S.A00(this, 6);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, "MCAMailboxCommunity", "UpdateCommunityChannelDirectInvite", l7sA00);
    }
}
