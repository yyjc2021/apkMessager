package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class LAA implements MailboxCallback {

    /* renamed from: $t */
    public final int f2676$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public LAA(Object obj, Object obj2, Object obj3, String str, int i, int i2) {
        this.f2676$t = i2;
        this.A01 = obj2;
        this.A00 = i;
        this.A02 = obj;
        this.A04 = str;
        this.A03 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA00;
        String str;
        Object obj2;
        int i;
        int i2 = this.f2676$t;
        Mailbox mailbox = (Mailbox) obj;
        L7B l7bA0O = AbstractC44810L6p.A0O(this.A00);
        switch (i2) {
            case 0:
                String strA1G = ECF.A1G(l7bA0O, 45);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 34);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                str = this.A04;
                obj2 = this.A03;
                i = 32;
                break;
            case 1:
                String strA1G2 = ECF.A1G(l7bA0O, 45);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 36);
                ECF.A1U(notificationScopeA00, this.A02, strA1G2);
                str = this.A04;
                obj2 = this.A03;
                i = 35;
                break;
            case 2:
                String strA1G3 = ECF.A1G(l7bA0O, 20);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 37);
                ECF.A1U(notificationScopeA00, this.A02, strA1G3);
                str = this.A04;
                obj2 = this.A03;
                i = 38;
                break;
            case 3:
                String strA1G4 = ECF.A1G(l7bA0O, 6);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G4, 41);
                ECF.A1U(notificationScopeA00, this.A02, strA1G4);
                str = this.A04;
                obj2 = this.A03;
                i = 49;
                break;
            case 4:
                String strA1G5 = ECF.A1G(l7bA0O, 40);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G5, 47);
                ECF.A1U(notificationScopeA00, this.A02, strA1G5);
                str = this.A04;
                obj2 = this.A03;
                i = 59;
                break;
            default:
                String strA1G6 = ECF.A1G(l7bA0O, 17);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G6, 55);
                ECF.A1U(notificationScopeA00, this.A02, strA1G6);
                str = this.A04;
                obj2 = this.A03;
                i = 79;
                break;
        }
        MailboxSDKJNI.dispatchVOOOO(i, mailbox, str, obj2, notificationScopeA00);
    }
}
