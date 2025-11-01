package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.secureauthplatformpake.mca.MailboxSecureAuthPlatformPakeJNI;

/* loaded from: classes6.dex */
public final class DTB implements MailboxCallback {

    /* renamed from: $t */
    public final int f1336$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public DTB(MailboxFutureImpl mailboxFutureImpl, C5LI c5li, Number number, String str, String str2, int i) {
        this.f1336$t = i;
        this.A00 = c5li;
        this.A02 = mailboxFutureImpl;
        if (i != 0) {
            this.A04 = str;
            this.A01 = number;
            this.A03 = str2;
        } else {
            this.A01 = number;
            this.A03 = str;
            this.A04 = str2;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        NotificationScope notificationScopeA00;
        Object obj2;
        Object obj3;
        String str;
        int i2 = this.f1336$t;
        AccountSession accountSession = (AccountSession) obj;
        L7B l7b = C5LI.A00;
        if (i2 != 0) {
            String str2 = (String) l7b.A00(1);
            notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C56243Rys(str2, this, 44), str2, 1);
            ((MailboxFutureImpl) this.A02).setNotification(str2, notificationScopeA00);
            obj2 = this.A04;
            obj3 = this.A01;
            str = this.A03;
            i = 5;
        } else {
            i = 3;
            String str3 = (String) l7b.A00(3);
            notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28290DTk(this, 7), str3);
            ((MailboxFutureImpl) this.A02).setNotification(str3, notificationScopeA00);
            obj2 = this.A01;
            obj3 = this.A03;
            str = this.A04;
        }
        MailboxSecureAuthPlatformPakeJNI.dispatchVOOOOO(i, accountSession, obj2, obj3, str, notificationScopeA00);
    }
}
