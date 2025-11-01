package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.secureauthplatformpake.mca.MailboxSecureAuthPlatformPakeJNI;

/* renamed from: X.ThY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59059ThY implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C5LI A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C59059ThY(MailboxFutureImpl mailboxFutureImpl, C5LI c5li, Number number, Number number2, String str, String str2, String str3) {
        this.A01 = c5li;
        this.A00 = mailboxFutureImpl;
        this.A02 = number;
        this.A03 = number2;
        this.A05 = str;
        this.A04 = str2;
        this.A06 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C5LI.A00, 8);
        NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 45);
        this.A00.setNotification(strA1G, notificationScopeA00);
        MailboxSecureAuthPlatformPakeJNI.dispatchVOOOOOOO(6, accountSession, this.A02, this.A03, this.A05, this.A04, this.A06, notificationScopeA00);
    }
}
