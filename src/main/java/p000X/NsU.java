package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes9.dex */
public final class NsU implements MailboxCallback {

    /* renamed from: $t */
    public final int f2928$t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    public NsU(Object obj, Object obj2, Object obj3, String str, int i, int i2, long j, long j2) {
        this.f2928$t = i2;
        this.A03 = obj;
        this.A05 = obj2;
        this.A04 = obj3;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A06 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeListenForTaskCompletion;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        L7S l7sA00;
        PrivacyContext privacyContext;
        String strA00;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.f2928$t != 0) {
            mailboxFutureImpl = (MailboxFutureImpl) this.A04;
            i = 0;
            z = false;
            privacyContext = (PrivacyContext) this.A05;
            l7sA00 = L7S.A00(this, 47);
            notificationScopeListenForTaskCompletion = null;
            strA00 = "MCAMailboxQP";
            str = "QuickPromotionContextualEventUpdate";
            i2 = 1;
            L7B l7b = C479629e.A00;
        } else {
            notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(C46266LvI.A00, (MailboxFutureImpl) this.A05, mailbox);
            mailboxFutureImpl = (MailboxFutureImpl) this.A04;
            i = 0;
            z = false;
            l7sA00 = L7S.A00(this, 40);
            privacyContext = null;
            strA00 = AbstractC22351AkC.A00(335);
            str = "OptimisticSetPinnedMessage";
            i2 = 1;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeListenForTaskCompletion, privacyContext, strA00, str, l7sA00);
    }
}
