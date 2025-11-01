package p000X;

import com.facebook.advancedcryptotransportmedia.mca.MailboxAdvancedCryptoTransportMedia$MetadataRetrievedCallback;
import com.facebook.advancedcryptotransportmedia.mca.MailboxAdvancedCryptoTransportMediaJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.66l */
/* loaded from: classes4.dex */
public final class C1291166l implements MailboxCallback {
    public final /* synthetic */ MailboxAdvancedCryptoTransportMedia$MetadataRetrievedCallback A00;
    public final /* synthetic */ C1290766h A01;
    public final /* synthetic */ MailboxCallback A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;

    public C1291166l(MailboxAdvancedCryptoTransportMedia$MetadataRetrievedCallback mailboxAdvancedCryptoTransportMedia$MetadataRetrievedCallback, C1290766h c1290766h, MailboxCallback mailboxCallback, MailboxFutureImpl mailboxFutureImpl, Number number, String str) {
        this.A01 = c1290766h;
        this.A03 = mailboxFutureImpl;
        this.A04 = number;
        this.A05 = str;
        this.A00 = mailboxAdvancedCryptoTransportMedia$MetadataRetrievedCallback;
        this.A02 = mailboxCallback;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C1290766h.A00.A00(0);
        NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C56269RzL(this, 0), str, 1);
        this.A03.setNotification(str, notificationScopeA01);
        MailboxAdvancedCryptoTransportMediaJNI.dispatchVOOOOOOZ(3, accountSession, this.A04, this.A05, this.A00, this.A02, notificationScopeA01, false);
    }
}
