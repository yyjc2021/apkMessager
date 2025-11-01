package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.ThI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59043ThI implements MailboxCallback {
    public final /* synthetic */ C22C A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C59043ThI(C22C c22c, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, String str, String str2, String str3) {
        this.A00 = c22c;
        this.A01 = mailboxFutureImpl;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = number;
        this.A02 = number2;
        this.A06 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C22C.A00, 46);
        NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 20);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxEncryptedBackupsJNI.dispatchVOOOOOOO(19, accountSession, this.A05, this.A04, this.A03, this.A02, this.A06, notificationScopeA00);
    }
}
