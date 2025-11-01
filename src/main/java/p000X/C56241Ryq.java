package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ryq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56241Ryq implements MailboxCallback {

    /* renamed from: $t */
    public final int f3259$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C56241Ryq(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3259$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        C56231Ryf c56231RyfA00;
        String str;
        String str2;
        int i;
        int i2;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i3;
        boolean z;
        PrivacyContext privacyContext;
        C56229Ryd c56229RydA00;
        NotificationScope notificationScopeA0Z;
        String str3;
        String str4;
        switch (this.f3259$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56231RyfA00 = C56231Ryf.A00(this, 41);
                str = "MCAMailboxClientNotifications";
                str2 = "NotPresentedClientNotifications";
                i = 0;
                i2 = 1;
                break;
            case 1:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C22C.A00, 54);
                NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 19);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxEncryptedBackupsJNI.dispatchVOOOO(18, accountSession, this.A03, notificationScopeA00, this.A02);
                return;
            case 2:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C22C.A00, 58);
                NotificationScope notificationScopeA002 = C56233Ryh.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G2, 15);
                ECF.A1U(notificationScopeA002, this.A01, strA1G2);
                MailboxEncryptedBackupsJNI.dispatchVOOOO(27, accountSession2, this.A03, this.A02, notificationScopeA002);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56231RyfA00 = C56231Ryf.A00(this, 129);
                str = "MCAMailboxFriendsTab";
                str2 = "OrcaFriendsTabStoryItems";
                i = 0;
                i2 = 0;
                break;
            case 4:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A03;
                c56229RydA00 = C56229Ryd.A00(this, 61);
                notificationScopeA0Z = null;
                str3 = "MCAMailboxPresence";
                str4 = "OnDemandFetchPresence";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i3, 1, notificationScopeA0Z, privacyContext, str3, str4, c56229RydA00);
                return;
            default:
                mailbox2 = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C476027o.A00, mailbox2, this.A02);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                i3 = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 130);
                privacyContext = null;
                str3 = "MCAMailboxStatus";
                str4 = "RichStatusOnDemandFetch";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i3, 1, notificationScopeA0Z, privacyContext, str3, str4, c56229RydA00);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i2, str, str2, c56231RyfA00);
    }
}
