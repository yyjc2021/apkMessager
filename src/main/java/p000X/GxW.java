package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDK$OpenThreadCreationOptions;
import com.facebook.sdk.mca.MailboxSDK$TamThreadCreationOptions;
import com.facebook.sdk.mca.MailboxSDKJNI;
import java.util.List;

/* loaded from: classes7.dex */
public final class GxW implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ MailboxSDK$OpenThreadCreationOptions A02;
    public final /* synthetic */ MailboxSDK$TamThreadCreationOptions A03;
    public final /* synthetic */ C877146l A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;

    public GxW(C1070751e c1070751e, MailboxSDK$OpenThreadCreationOptions mailboxSDK$OpenThreadCreationOptions, MailboxSDK$TamThreadCreationOptions mailboxSDK$TamThreadCreationOptions, C877146l c877146l, String str, List list, int i) {
        this.A04 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A06 = list;
        this.A05 = str;
        this.A02 = mailboxSDK$OpenThreadCreationOptions;
        this.A03 = mailboxSDK$TamThreadCreationOptions;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C877146l.A00, 5);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 15);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSDKJNI.dispatchVOOOOOOO(102, mailbox, this.A06, this.A05, null, this.A02, this.A03, notificationScopeA00);
    }
}
