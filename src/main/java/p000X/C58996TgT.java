package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.TgT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58996TgT implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C22C A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ boolean A03;

    public C58996TgT(C22C c22c, MailboxFutureImpl mailboxFutureImpl, long j, boolean z) {
        this.A01 = c22c;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C22C.A00, 25);
        NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C56243Rys(strA1G, this, 16), strA1G, AbstractC56224RyX.A05());
        this.A02.setNotification(strA1G, notificationScopeA01);
        MailboxEncryptedBackupsJNI.dispatchVIJOOZ(8, 0, this.A00, accountSession, notificationScopeA01, this.A03);
    }
}
