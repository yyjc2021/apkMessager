package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import java.util.Map;

/* loaded from: classes7.dex */
public final class Gx0 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ LoggingOption A02;
    public final /* synthetic */ C877146l A03;
    public final /* synthetic */ Map A04;

    public Gx0(C1070751e c1070751e, LoggingOption loggingOption, C877146l c877146l, Map map, int i) {
        this.A03 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A04 = map;
        this.A02 = loggingOption;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C877146l.A00, 8);
        NotificationScope notificationScopeA00 = mailbox.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(strA1G, this, 8), strA1G);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOO(75, mailbox, this.A04, this.A02, notificationScopeA00);
    }
}
