package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class Ns3 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2913$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public Ns3(C1070751e c1070751e, C877146l c877146l, String str, int i, int i2) {
        this.f2913$t = i2;
        this.A01 = c877146l;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        NotificationScope notificationScopeA00;
        int i;
        switch (this.f2913$t) {
            case 0:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 33);
                ECF.A1U(C49662Nsw.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 8), this.A02, strA1G);
                MailboxSDKJNI.dispatchVOO(21, mailbox2, this.A03);
                return;
            case 1:
                mailbox = (Mailbox) obj;
                String strA1G2 = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 13);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 35);
                ECF.A1U(notificationScopeA00, this.A02, strA1G2);
                i = 34;
                break;
            case 2:
                mailbox = (Mailbox) obj;
                String strA1G3 = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 2);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 51);
                ECF.A1U(notificationScopeA00, this.A02, strA1G3);
                i = 72;
                break;
            case 3:
                mailbox = (Mailbox) obj;
                String strA1G4 = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 7);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G4, 53);
                ECF.A1U(notificationScopeA00, this.A02, strA1G4);
                i = 74;
                break;
            case 4:
                mailbox = (Mailbox) obj;
                String strA1G5 = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 18);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G5, 57);
                ECF.A1U(notificationScopeA00, this.A02, strA1G5);
                i = 81;
                break;
            default:
                mailbox = (Mailbox) obj;
                String strA1G6 = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 34);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G6, 61);
                ECF.A1U(notificationScopeA00, this.A02, strA1G6);
                i = 88;
                break;
        }
        MailboxSDKJNI.dispatchVOOO(i, mailbox, this.A03, notificationScopeA00);
    }
}
