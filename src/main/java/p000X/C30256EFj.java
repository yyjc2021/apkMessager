package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.minospushnotification.mca.MailboxMinosPushNotificationJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.securemessage.mca.MailboxSecureMessageJNI;

/* renamed from: X.EFj */
/* loaded from: classes7.dex */
public final class C30256EFj implements MailboxCallback {

    /* renamed from: $t */
    public final int f1636$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C30256EFj(Object obj, Object obj2, String str, String str2, int i) {
        this.f1636$t = i;
        this.A00 = obj;
        this.A03 = str;
        this.A01 = obj2;
        this.A02 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f1636$t) {
            case 0:
                Number number = (Number) AbstractC22359AkK.A0z(obj);
                if (number != null) {
                    long jLongValue = number.longValue();
                    C56332fO c56332fO = (C56332fO) this.A00;
                    c56332fO.A0C("event_type", AbstractC93724aA.A00(1636));
                    c56332fO.A0C("thread_id", String.valueOf(jLongValue));
                    c56332fO.A0C(TraceFieldType.TransportType, this.A03);
                    c56332fO.A0E(null);
                    c56332fO.A0C("thread_type", ((ThreadKey) this.A01).A06.toString());
                    c56332fO.A0C("entry_point", this.A02);
                    c56332fO.Beo();
                    break;
                }
                break;
            case 1:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C46263LvF.A00, 3);
                NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C187408rj(this, 3), strA1G, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G);
                MailboxMinosPushNotificationJNI.dispatchVOOOOZ(1, accountSession, this.A02, this.A03, notificationScopeA01, true);
                break;
            case 2:
                Mailbox mailbox = (Mailbox) obj;
                String strA1G2 = ECF.A1G(F85.A00, 15);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 41);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                MailboxSecureMessageJNI.dispatchVOOOO(12, mailbox, this.A03, this.A02, notificationScopeA00);
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxUserPrefsString", "OptimisticDeleteThenInsertUserPrefString", new C187168rJ(this, 24));
                break;
        }
    }
}
