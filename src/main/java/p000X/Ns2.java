package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class Ns2 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2912$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public Ns2(C1070751e c1070751e, C877146l c877146l, int i, int i2, long j) {
        this.f2912$t = i2;
        this.A02 = c877146l;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A01 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA00;
        int i;
        int i2 = this.f2912$t;
        Mailbox mailbox = (Mailbox) obj;
        L7B l7bA0O = AbstractC44810L6p.A0O(this.A00);
        switch (i2) {
            case 0:
                String strA1G = ECF.A1G(l7bA0O, 2);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 50);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                i = 71;
                break;
            case 1:
                String strA1G2 = ECF.A1G(l7bA0O, 7);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 52);
                ECF.A1U(notificationScopeA00, this.A03, strA1G2);
                i = 73;
                break;
            case 2:
                String strA1G3 = ECF.A1G(l7bA0O, 18);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 56);
                ECF.A1U(notificationScopeA00, this.A03, strA1G3);
                i = 80;
                break;
            default:
                String strA1G4 = ECF.A1G(l7bA0O, 34);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G4, 60);
                ECF.A1U(notificationScopeA00, this.A03, strA1G4);
                i = 87;
                break;
        }
        MailboxSDKJNI.dispatchVJOO(i, this.A01, mailbox, notificationScopeA00);
    }
}
