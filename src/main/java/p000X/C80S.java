package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.80S */
/* loaded from: classes5.dex */
public final class C80S implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C877146l A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C80S(C1070751e c1070751e, C877146l c877146l, String str, int i, boolean z) {
        this.A02 = c877146l;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A03 = str;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String str = (String) C877146l.A00.A00(28);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C187808sb(str, this, 4), str, 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxSDKJNI.dispatchVOOOZ(86, mailbox, this.A03, notificationScopeA01, this.A04);
    }
}
