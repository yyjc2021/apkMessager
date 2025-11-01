package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.advancedcryptotransportcorecrypto.mca.MailboxAdvancedCryptoTransportCoreCryptoJNI;
import com.facebook.advancedcryptotransportmedia.mca.MailboxAdvancedCryptoTransportMediaJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.TiR */
/* loaded from: classes11.dex */
public final class C59114TiR implements MailboxCallback {

    /* renamed from: $t */
    public final int f3403$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C59114TiR(C56585SIz c56585SIz, MailboxFutureImpl mailboxFutureImpl, String str, String str2, int i) {
        this.f3403$t = i;
        this.A00 = c56585SIz;
        this.A01 = mailboxFutureImpl;
        if (1 - i != 0) {
            this.A02 = str;
            this.A03 = str2;
        } else {
            this.A03 = str;
            this.A02 = str2;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i;
        switch (this.f3403$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C1XD.A00, 9);
                NotificationScope notificationScopeA00 = C56233Ryh.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 3);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxAdvancedCryptoTransportJNI.dispatchVOOOO(11, accountSession, this.A02, this.A03, notificationScopeA00);
                return;
            case 1:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C56585SIz.A00, 5);
                NotificationScope notificationScopeA01 = ((C41651s1) accountSession2.getNotificationCenterCallbackManager()).A01(new C56233Ryh(this, 8), strA1G2, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G2);
                MailboxAdvancedCryptoTransportCoreCryptoJNI.dispatchVOOOO(1, accountSession2, this.A03, this.A02, notificationScopeA01);
                return;
            case 2:
                AccountSession accountSession3 = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C56585SIz.A00, 4);
                NotificationScope notificationScopeA002 = C56233Ryh.A00((C41651s1) accountSession3.getNotificationCenterCallbackManager(), this, strA1G3, 9);
                ECF.A1U(notificationScopeA002, this.A01, strA1G3);
                MailboxAdvancedCryptoTransportCoreCryptoJNI.dispatchVOOOO(2, accountSession3, this.A02, this.A03, notificationScopeA002);
                return;
            case 3:
                AccountSession accountSession4 = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C1290766h.A00, 3);
                NotificationScope notificationScopeA012 = ((C41651s1) accountSession4.getNotificationCenterCallbackManager()).A01(new C56243Rys(strA1G4, this, 11), strA1G4, 1);
                ECF.A1U(notificationScopeA012, this.A01, strA1G4);
                MailboxAdvancedCryptoTransportMediaJNI.dispatchVOOOO(1, accountSession4, this.A02, this.A03, notificationScopeA012);
                return;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 17);
                str = "MCAMailboxAvatarArtifacto";
                str2 = "AvatarArtifactsGreetings";
                i = 0;
                L7B l7b = LAD.A00;
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 76);
                str = "MCAMailboxPushNotifications";
                str2 = "IsActMessagePresent";
                i = 0;
                break;
            default:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 81);
                L7B l7b2 = C479629e.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, "MCAMailboxQP", "ChatEntityOptimisticAcknowledgeUserControl", c56229RydA00);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, dbConnectionResolutionCallbackA00);
    }

    public C59114TiR(Object obj, Object obj2, String str, String str2, int i) {
        this.f3403$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
        this.A03 = str2;
    }
}
