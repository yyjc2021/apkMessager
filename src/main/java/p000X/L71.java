package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes9.dex */
public final class L71 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2627$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public L71(Object obj, Object obj2, String str, int i) {
        this.f2627$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        switch (this.f2627$t) {
            case 0:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C2S9.A00, 45);
                notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 6);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                i = 2;
                break;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C2S9.A00, 46);
                notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 8);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                i = 3;
                break;
            case 2:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C22C.A00, 80);
                NotificationScope notificationScopeA002 = accountSession2.getSessionedNotificationCenterCallbackManager().A00(new C28290DTk(this, 1), strA1G3);
                ECF.A1U(notificationScopeA002, this.A01, strA1G3);
                MailboxEncryptedBackupsJNI.dispatchVOOO(22, accountSession2, this.A02, notificationScopeA002);
                return;
            case 3:
                AccountSession accountSession3 = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C22C.A00, 74);
                NotificationScope notificationScopeA003 = C44816L6x.A00(accountSession3.getSessionedNotificationCenterCallbackManager(), this, strA1G4, 15);
                ECF.A1U(notificationScopeA003, this.A01, strA1G4);
                MailboxEncryptedBackupsJNI.dispatchVOOO(31, accountSession3, notificationScopeA003, this.A02);
                return;
            default:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                L7S l7sA00 = L7S.A00(this, 50);
                L7B l7b = C479629e.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxQP", "ChatEntityUserControlByMessageId", l7sA00);
                return;
        }
        MailboxCoreJNI.dispatchVOOO(i, accountSession, this.A02, notificationScopeA00);
    }
}
