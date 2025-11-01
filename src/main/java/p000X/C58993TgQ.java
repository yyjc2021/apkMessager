package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.TgQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58993TgQ implements MailboxCallback {
    public final /* synthetic */ C1XD A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C58993TgQ(C1XD c1xd, MailboxFutureImpl mailboxFutureImpl, String str, String str2) {
        this.A00 = c1xd;
        this.A01 = mailboxFutureImpl;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C1XD.A00, 23);
        NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 1);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxAdvancedCryptoTransportJNI.dispatchVOOOO(14, accountSession, this.A03, this.A02, notificationScopeA00);
    }
}
