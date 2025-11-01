package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class NsE implements MailboxCallback {

    /* renamed from: $t */
    public final int f2920$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public NsE(C1070751e c1070751e, C877146l c877146l, String str, int i, int i2, long j) {
        this.f2920$t = i2;
        this.A02 = c877146l;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A01 = j;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA00;
        long j;
        String str;
        int i;
        int i2 = this.f2920$t;
        Mailbox mailbox = (Mailbox) obj;
        L7B l7bA0O = AbstractC44810L6p.A0O(this.A00);
        switch (i2) {
            case 0:
                String strA1G = ECF.A1G(l7bA0O, 41);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 27);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                j = this.A01;
                str = this.A04;
                i = 91;
                break;
            case 1:
                String strA1G2 = ECF.A1G(l7bA0O, 43);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 29);
                ECF.A1U(notificationScopeA00, this.A03, strA1G2);
                j = this.A01;
                str = this.A04;
                i = 93;
                break;
            default:
                String strA1G3 = ECF.A1G(l7bA0O, 6);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 39);
                ECF.A1U(notificationScopeA00, this.A03, strA1G3);
                j = this.A01;
                str = this.A04;
                i = 47;
                break;
        }
        MailboxSDKJNI.dispatchVJOOO(i, j, mailbox, str, notificationScopeA00);
    }
}
