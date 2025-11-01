package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.8ye */
/* loaded from: classes5.dex */
public final class C190828ye implements MailboxCallback {

    /* renamed from: $t */
    public final int f589$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public C190828ye(C186298pl c186298pl, C7rN c7rN, String str, String str2, int i) {
        this.f589$t = 2;
        this.A02 = c7rN;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = c186298pl;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f589$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String str = (String) C877146l.A00.A00(40);
                NotificationScope notificationScopeA00 = mailbox.getSessionedNotificationCenterCallbackManager().A00(new C44816L6x(str, this, 46), str);
                ((MailboxFutureImpl) this.A02).setNotification(str, notificationScopeA00);
                MailboxSDKJNI.dispatchVOOOO(58, mailbox, this.A04, this.A03, notificationScopeA00);
                break;
            case 1:
                Mailbox mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String str2 = (String) C877146l.A00.A00(24);
                NotificationScope notificationScopeA002 = mailbox2.getSessionedNotificationCenterCallbackManager().A00(new C44816L6x(str2, this, 48), str2);
                ((MailboxFutureImpl) this.A02).setNotification(str2, notificationScopeA002);
                MailboxSDKJNI.dispatchVOOOOOZ(60, mailbox2, this.A04, this.A03, null, notificationScopeA002, false);
                break;
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    ((C7s6) C273418w.A0D(((C7rN) this.A02).A02)).A03((C186298pl) this.A01, "Failed to mark safety intervention as seen", this.A03, this.A04, this.A00);
                    break;
                }
                break;
        }
    }

    public C190828ye(C1070751e c1070751e, C877146l c877146l, String str, String str2, int i, int i2) {
        this.f589$t = i2;
        this.A01 = c877146l;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A04 = str;
        this.A03 = str2;
    }
}
