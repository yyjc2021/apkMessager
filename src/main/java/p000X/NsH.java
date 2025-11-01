package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import java.util.List;

/* loaded from: classes9.dex */
public final class NsH implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C877146l A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ List A05;

    public NsH(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, C877146l c877146l, String str, List list, int i) {
        this.A03 = c877146l;
        this.A00 = i;
        this.A01 = mailboxFutureImpl;
        this.A02 = c1070751e;
        this.A04 = str;
        this.A05 = list;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        L7B l7bA0O = AbstractC44810L6p.A0O(this.A00);
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7bA0O, this.A01, mailbox);
        String strA1G = ECF.A1G(l7bA0O, 1);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C44816L6x(strA1G, this, 33), strA1G, 1);
        this.A02.setNotification(strA1G, notificationScopeA01);
        MailboxSDKJNI.dispatchVOOOOO(30, mailbox, this.A04, this.A05, notificationScopeA01, notificationScopeListenForTaskCompletion);
    }
}
