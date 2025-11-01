package p000X;

import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes6.dex */
public final class DT7 implements MailboxCallback {
    public final /* synthetic */ C99364kY A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;

    public DT7(C99364kY c99364kY, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4) {
        this.A00 = c99364kY;
        this.A01 = mailboxFutureImpl;
        this.A05 = number;
        this.A03 = number2;
        this.A04 = number3;
        this.A02 = number4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C99364kY.A00.A00(51);
        NotificationScope notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(str, this, 1), str);
        this.A01.setNotification(str, notificationScopeA00);
        MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOOO(7, accountSession, this.A05, this.A03, this.A04, this.A02, notificationScopeA00);
    }
}
