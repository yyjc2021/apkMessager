package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;
import java.util.Map;

/* renamed from: X.Gxg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35657Gxg implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C46265LvH A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ Map A07;

    public C35657Gxg(MailboxFutureImpl mailboxFutureImpl, C46265LvH c46265LvH, String str, String str2, String str3, Map map, int i, long j) {
        this.A03 = c46265LvH;
        this.A02 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A07 = map;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C46265LvH.A00, 11);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new ECO(strA1G, this, 11), strA1G, 1);
        this.A02.setNotification(strA1G, notificationScopeA01);
        MailboxReportingSDKJNI.dispatchVIJOOOOOO(1, this.A00, this.A01, mailbox, this.A06, this.A04, this.A05, this.A07, notificationScopeA01);
    }
}
