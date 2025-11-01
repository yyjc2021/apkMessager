package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdktransport.mca.MailboxSDKTransportJNI;

/* renamed from: X.Ryc */
/* loaded from: classes11.dex */
public final class C56228Ryc implements MailboxCallback {

    /* renamed from: $t */
    public final int f3251$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C56228Ryc(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f3251$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        String str;
        Object obj2;
        int i;
        switch (this.f3251$t) {
            case 0:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G = ECF.A1G(C2S9.A00, 51);
                NotificationScope notificationScopeA002 = ((C41651s1) accountSession2.getNotificationCenterCallbackManager()).A00(new C44816L6x(strA1G, this, 5), strA1G);
                ECF.A1U(notificationScopeA002, this.A01, strA1G);
                MailboxCoreJNI.dispatchVOOOO(30, accountSession2, this.A02, this.A03, notificationScopeA002);
                return;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C22C.A00, 50);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G2, 25);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                str = this.A03;
                obj2 = this.A02;
                i = 28;
                break;
            case 2:
                accountSession = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C22C.A00, 66);
                notificationScopeA00 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A00(new C28290DTk(this, 4), strA1G3);
                ECF.A1U(notificationScopeA00, this.A01, strA1G3);
                str = this.A03;
                obj2 = this.A02;
                i = 35;
                break;
            case 3:
                MailboxSDKTransportJNI.dispatchVOOO(0, obj, this.A03, this.A01);
                ((MailboxObservableImpl) this.A02).setResult(null);
                return;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxUserPrefsInt", "UserPrefsInt", new C187168rJ(this, 21));
                return;
        }
        MailboxEncryptedBackupsJNI.dispatchVOOOO(i, accountSession, str, obj2, notificationScopeA00);
    }
}
