package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes11.dex */
public final class Th8 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3392$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public Th8(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.f3392$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A04 = str;
        this.A03 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f3392$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 1, AbstractC56224RyX.A0Z(LAD.A00, mailbox, this.A02), null, "MCAMailboxAvatarArtifacto", "IssueOptimisticAvatarFeatureConfigUpdate", C56231Ryf.A00(this, 21));
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxBusinessInbox", "CreateBusinessSavedReplies", C56231Ryf.A00(this, 25));
                break;
            default:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C22C.A00, 49);
                NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 26);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxEncryptedBackupsJNI.dispatchVOOOOO(29, accountSession, this.A03, this.A02, this.A04, notificationScopeA00);
                break;
        }
    }
}
