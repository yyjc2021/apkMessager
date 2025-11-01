package p000X;

import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.analyticslogging.mca.MailboxAnalyticsLoggingJNI;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.encryptedbackupsonmaindb_for_internal_use_only.mca.MailboxEncryptedBackupsOnMainDb_FOR_INTERNAL_USE_ONLYJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Rz9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56257Rz9 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3275$t;
    public final Object A00;
    public final Object A01;

    public C56257Rz9(Object obj, Object obj2, int i) {
        this.f3275$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object c58352TBe;
        C56231Ryf c56231RyfA00;
        String str;
        String str2;
        int i;
        int i2;
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i3;
        AccountSession accountSession2;
        NotificationScope notificationScopeA01;
        int i4;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str3;
        String str4;
        switch (this.f3275$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                c58352TBe = new C58352TBe();
                c56231RyfA00 = C56231Ryf.A00(this, 8);
                str = "MCAMailboxAdvancedCryptoTransport";
                str2 = "ACTFetchEncryptedBackupStateMetadata";
                i = 0;
                i2 = 1;
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c58352TBe, i, i2, str, str2, c56231RyfA00);
                break;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C99364kY.A00, 16);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 4);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                i3 = 10;
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOO(i3, accountSession, notificationScopeA00);
                break;
            case 2:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C99364kY.A00, 20);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G2, 7);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                i3 = 13;
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOO(i3, accountSession, notificationScopeA00);
                break;
            case 3:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C56231Ryf c56231RyfA002 = C56231Ryf.A00(this, 10);
                L7B l7b2 = C99364kY.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0R, 0, 0, "MCAMailboxAdvancedCryptoTransportDiskManager", "ActFetchMediaBankSize", c56231RyfA002);
                break;
            case 4:
                Mailbox mailbox3 = (Mailbox) obj;
                String strA1G3 = ECF.A1G(C50G.A00, 0);
                NotificationScope notificationScopeA002 = C56243Rys.A00(mailbox3.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 13);
                ECF.A1U(notificationScopeA002, this.A01, strA1G3);
                MailboxAnalyticsLoggingJNI.dispatchVOO(0, mailbox3, notificationScopeA002);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                c58352TBe = AbstractC165617oR.A0R();
                c56231RyfA00 = C56231Ryf.A00(this, 40);
                str = "MCAMailboxClientNotifications";
                str2 = "RemoveClientNotifications";
                i = 0;
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c58352TBe, i, i2, str, str2, c56231RyfA00);
                break;
            case 6:
                accountSession2 = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C22C.A00, 21);
                notificationScopeA01 = C56233Ryh.A01((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G4, 12, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA01, this.A01, strA1G4);
                i4 = 11;
                MailboxEncryptedBackupsJNI.dispatchVOO(i4, accountSession2, notificationScopeA01);
                break;
            case 7:
                accountSession2 = (AccountSession) obj;
                String strA1G5 = ECF.A1G(C22C.A00, 9);
                notificationScopeA01 = C56233Ryh.A01((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G5, 21, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA01, this.A01, strA1G5);
                i4 = 3;
                MailboxEncryptedBackupsJNI.dispatchVOO(i4, accountSession2, notificationScopeA01);
                break;
            case 8:
                AccountSession accountSession3 = (AccountSession) obj;
                String strA1G6 = ECF.A1G(C22D.A00, 0);
                NotificationScope notificationScopeA012 = C56233Ryh.A01((C41651s1) accountSession3.getNotificationCenterCallbackManager(), this, strA1G6, 23, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA012, this.A01, strA1G6);
                MailboxEncryptedBackupsOnMainDb_FOR_INTERNAL_USE_ONLYJNI.dispatchVIOO(0, 21, accountSession3, notificationScopeA012);
                break;
            case 9:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 168);
                str3 = "MCAMailboxLocationSharing";
                str4 = "GetAllLiveLocationSessions";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, 0, 0, str3, str4, dbConnectionResolutionCallbackA00);
                break;
            default:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                objA0R = new C58369TBv();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 33);
                str3 = "MCAMailboxMessengerSafeBrowsing";
                str4 = "GetNumberOfAllowAndDenyURLs";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, 0, 0, str3, str4, dbConnectionResolutionCallbackA00);
                break;
        }
    }
}
