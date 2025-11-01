package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.memmediautils.mca.MailboxMEMMediaUtilsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public final class S0X implements MailboxCallback {

    /* renamed from: $t */
    public final int f3293$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    @NeverInline
    public S0X(Object obj, Object obj2, String str, int i) {
        this.f3293$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i3;
        boolean z;
        C56229Ryd c56229RydA00;
        String str3;
        String str4;
        switch (this.f3293$t) {
            case 0:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C1XD.A00, 2);
                notificationScopeA00 = C56233Ryh.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 2);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                i = 10;
                MailboxAdvancedCryptoTransportJNI.dispatchVOOO(i, accountSession, this.A02, notificationScopeA00);
                break;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C1XD.A00, 10);
                notificationScopeA00 = C56233Ryh.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G2, 4);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                i = 12;
                MailboxAdvancedCryptoTransportJNI.dispatchVOOO(i, accountSession, this.A02, notificationScopeA00);
                break;
            case 2:
                accountSession = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C1XD.A00, 6);
                notificationScopeA00 = C56233Ryh.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G3, 6);
                ECF.A1U(notificationScopeA00, this.A01, strA1G3);
                i = 23;
                MailboxAdvancedCryptoTransportJNI.dispatchVOOO(i, accountSession, this.A02, notificationScopeA00);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 15);
                str = "MCAMailboxAttachments";
                str2 = "MediaAttachmentInfo";
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 4:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C22C.A00, 78);
                NotificationScope notificationScopeA002 = C56243Rys.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G4, 27);
                ECF.A1U(notificationScopeA002, this.A01, strA1G4);
                MailboxEncryptedBackupsJNI.dispatchVOOO(30, accountSession2, this.A02, notificationScopeA002);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 12);
                str = "MCAMailboxMediaReceiverFetch";
                str2 = "MediaReceiverFetchTransportFetchMapping";
                i2 = 0;
                L7B l7b = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 6:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                i3 = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 16);
                str3 = "MCAMailboxMediaReceiverFetch";
                str4 = "MediaReceiverFetchTransportDeleteStatus";
                L7B l7b2 = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i3, 1, str3, str4, c56229RydA00);
                break;
            case 7:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                i3 = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 18);
                str3 = "MCAMailboxMediaReceiverFetch";
                str4 = "MediaReceiverFetchTransportInsertPendingDownload";
                L7B l7b22 = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i3, 1, str3, str4, c56229RydA00);
                break;
            case 8:
                AccountSession accountSession3 = (AccountSession) obj;
                String strA1G5 = ECF.A1G(C56579SIt.A00, 1);
                NotificationScope notificationScopeA01 = ((C41651s1) accountSession3.getNotificationCenterCallbackManager()).A01(new C56243Rys(strA1G5, this, 40), strA1G5, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G5);
                MailboxMEMMediaUtilsJNI.dispatchVOOO(2, accountSession3, this.A02, notificationScopeA01);
                break;
            case 9:
                ((Executor) this.A01).execute(new RunnableC59664Tuu((MailboxNullable) obj, this));
                break;
            default:
                ((SlimMailbox) obj).getNotificationCenterCallbackManager().DGq((NotificationScope) this.A01, this.A02);
                break;
        }
    }
}
