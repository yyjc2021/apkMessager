package p000X;

import com.facebook.loadgeneratorproxy.mca.MailboxLoadGeneratorProxyJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes9.dex */
public final class NsX implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C46262LvE A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public NsX(C46262LvE c46262LvE, MailboxFutureImpl mailboxFutureImpl, String str, String str2, int i, int i2, int i3, boolean z, boolean z2) {
        this.A03 = c46262LvE;
        this.A04 = mailboxFutureImpl;
        this.A01 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = z;
        this.A08 = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C46262LvE.A00, 4);
        NotificationScope notificationScopeA00 = C49662Nsw.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 1);
        this.A04.setNotification(strA1G, notificationScopeA00);
        MailboxLoadGeneratorProxyJNI.dispatchVIIIIOOOOOZZZ(2, this.A01, 0, this.A02, this.A00, accountSession, this.A05, this.A06, null, notificationScopeA00, this.A07, false, this.A08);
    }
}
