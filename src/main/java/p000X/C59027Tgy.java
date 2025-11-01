package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Tgy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59027Tgy implements MailboxCallback {

    /* renamed from: $t */
    public final int f3382$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C59027Tgy(int i, long j, long j2, Object obj, Object obj2, Object obj3) {
        this.f3382$t = i;
        this.A02 = obj;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C56231Ryf c56231RyfA00;
        PrivacyContext privacyContext;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.f3382$t != 0) {
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            i = 0;
            z = false;
            privacyContext = (PrivacyContext) this.A04;
            c56231RyfA00 = C56231Ryf.A00(this, 90);
            notificationScopeA0Z = null;
            str = "MCAMailboxCommunity";
            str2 = "RemoveCommunityMembersAndRange";
            i2 = 1;
            L7B l7b = C52742Wq.A00;
        } else {
            notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A04);
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            i = 0;
            z = false;
            c56231RyfA00 = C56231Ryf.A00(this, 52);
            privacyContext = null;
            str = "MCAMailboxCommunity";
            str2 = "FetchCommunityJoinInfo";
            i2 = 1;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
    }
}
