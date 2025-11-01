package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.privacy.e2ee.EncryptedBlob;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ryj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56235Ryj implements MailboxCallback {

    /* renamed from: $t */
    public final int f3258$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C56235Ryj(C22C c22c, MailboxFutureImpl mailboxFutureImpl, Number number, int i) {
        this.f3258$t = i;
        this.A00 = c22c;
        switch (i) {
            case 2:
            case 3:
            case 4:
                this.A01 = mailboxFutureImpl;
                this.A02 = number;
                break;
            default:
                this.A02 = mailboxFutureImpl;
                this.A01 = number;
                break;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        Object obj2;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullable;
        C56229Ryd c56229Ryd;
        String str;
        String str2;
        switch (this.f3258$t) {
            case 0:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G = ECF.A1G(C1XD.A00, 7);
                NotificationScope notificationScopeA002 = C56243Rys.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G, 0);
                ECF.A1U(notificationScopeA002, this.A02, strA1G);
                MailboxAdvancedCryptoTransportJNI.dispatchVOOO(6, accountSession2, this.A01, notificationScopeA002);
                break;
            case 1:
                AccountSession accountSession3 = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C1XD.A00, 25);
                NotificationScope notificationScopeA003 = C56243Rys.A00((C41651s1) accountSession3.getNotificationCenterCallbackManager(), this, strA1G2, 2);
                ECF.A1U(notificationScopeA003, this.A01, strA1G2);
                MailboxAdvancedCryptoTransportJNI.dispatchVOOOZ(24, accountSession3, this.A02, notificationScopeA003, true);
                break;
            case 2:
                accountSession = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C22C.A00, 51);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G3, 21);
                ECF.A1U(notificationScopeA00, this.A01, strA1G3);
                i = 20;
                obj2 = this.A02;
                MailboxEncryptedBackupsJNI.dispatchVOOO(i, accountSession, obj2, notificationScopeA00);
                break;
            case 3:
                accountSession = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C22C.A00, 69);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G4, 28);
                ECF.A1U(notificationScopeA00, this.A01, strA1G4);
                i = 38;
                obj2 = this.A02;
                MailboxEncryptedBackupsJNI.dispatchVOOO(i, accountSession, obj2, notificationScopeA00);
                break;
            case 4:
                accountSession = (AccountSession) obj;
                String strA1G5 = ECF.A1G(C22C.A00, 71);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G5, 31);
                ECF.A1U(notificationScopeA00, this.A01, strA1G5);
                i = 42;
                obj2 = this.A02;
                MailboxEncryptedBackupsJNI.dispatchVOOO(i, accountSession, obj2, notificationScopeA00);
                break;
            case 5:
                accountSession = (AccountSession) obj;
                String strA1G6 = ECF.A1G(C22C.A00, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G6, 33);
                ECF.A1U(notificationScopeA00, this.A02, strA1G6);
                i = 44;
                obj2 = this.A01;
                MailboxEncryptedBackupsJNI.dispatchVOOO(i, accountSession, obj2, notificationScopeA00);
                break;
            case 6:
                AccountSession accountSession4 = (AccountSession) obj;
                String strA1G7 = ECF.A1G(C22C.A00, 102);
                NotificationScope notificationScopeA004 = C56243Rys.A00((C41651s1) accountSession4.getNotificationCenterCallbackManager(), this, strA1G7, 35);
                ECF.A1U(notificationScopeA004, this.A02, strA1G7);
                MailboxEncryptedBackupsJNI.dispatchVOOO(47, accountSession4, this.A01, notificationScopeA004);
                break;
            case 7:
                AccountSession accountSession5 = (AccountSession) obj;
                String str3 = (String) C22C.A00.A00(19);
                NotificationScope notificationScopeA01 = ((C41651s1) accountSession5.getNotificationCenterCallbackManager()).A01(new C56243Rys(str3, this, 37), str3, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
                ((MailboxFutureImpl) this.A02).setNotification(str3, notificationScopeA01);
                MailboxEncryptedBackupsJNI.dispatchVOOOOOOOO(6, accountSession5, "ENCRYPTED_BACKUP_ONBOARDED_KEY", this.A01, null, null, null, null, notificationScopeA01);
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                c56229Ryd = new C56229Ryd(this, 85);
                str = "MCAMailboxRecentMessages";
                str2 = "GetLastMessageContentTypeOpen";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 0, str, str2, c56229Ryd);
                break;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                c56229Ryd = new C56229Ryd(this, 86);
                str = "MCAMailboxRecentMessages";
                str2 = "GetLastMessageContentTypeTam";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 0, str, str2, c56229Ryd);
                break;
            case 10:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, "MCAMailboxRtcCallEvents", "RtcCallEventBatchedWrite", C56229Ryd.A00(this, 89));
                break;
            case 11:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullable2 = new MailboxNullable(null);
                PrivacyContext privacyContext = (PrivacyContext) this.A02;
                C56229Ryd c56229Ryd2 = new C56229Ryd(this, 126);
                L7B l7b = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, mailboxNullable2, 0, 0, null, privacyContext, "MCAMailboxStatus", "RichStatusForAllUsers", c56229Ryd2);
                break;
            case 12:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullable3 = new MailboxNullable(null);
                PrivacyContext privacyContext2 = (PrivacyContext) this.A02;
                C56229Ryd c56229Ryd3 = new C56229Ryd(this, StringTreeSet.OFFSET_BASE_ENCODING);
                L7B l7b2 = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullable3, 0, 0, null, privacyContext2, "MCAMailboxStatus", "RichStatusForAllUsersOptimized", c56229Ryd3);
                break;
            default:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullable4 = new MailboxNullable(null);
                PrivacyContext privacyContext3 = (PrivacyContext) this.A02;
                C56229Ryd c56229Ryd4 = new C56229Ryd(this, 134);
                L7B l7b3 = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, mailboxNullable4, 0, 0, null, privacyContext3, "MCAMailboxStatus", "NoteMentionsAll", c56229Ryd4);
                break;
        }
    }

    @NeverInline
    public C56235Ryj(int i, Object obj, Object obj2, Object obj3) {
        this.f3258$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }
}
