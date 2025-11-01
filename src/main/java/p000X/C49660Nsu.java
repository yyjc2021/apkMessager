package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* renamed from: X.Nsu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49660Nsu implements MailboxCallback {

    /* renamed from: $t */
    public final int f2931$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public C49660Nsu(C1070751e c1070751e, C877146l c877146l, Number number, String str, String str2, int i, int i2) {
        this.f2931$t = i2;
        this.A01 = c877146l;
        this.A00 = i;
        if (i2 != 0) {
            this.A02 = c1070751e;
            this.A05 = str;
            this.A03 = number;
            this.A04 = str2;
        } else {
            this.A03 = c1070751e;
            this.A05 = str;
            this.A04 = str2;
            this.A02 = number;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA00;
        String str;
        Object obj2;
        Object obj3;
        int i;
        int i2 = this.f2931$t;
        Mailbox mailbox = (Mailbox) obj;
        L7B l7bA0O = AbstractC44810L6p.A0O(this.A00);
        switch (i2) {
            case 0:
                String strA1G = ECF.A1G(l7bA0O, 41);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 28);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                str = this.A05;
                obj2 = this.A04;
                obj3 = this.A02;
                i = 92;
                break;
            case 1:
                String strA1G2 = ECF.A1G(l7bA0O, 46);
                notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 38);
                ECF.A1U(notificationScopeA00, this.A02, strA1G2);
                str = this.A05;
                obj2 = this.A03;
                obj3 = this.A04;
                i = 40;
                break;
            default:
                NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(l7bA0O, (MailboxFutureImpl) this.A03, mailbox);
                String strA1G3 = ECF.A1G(l7bA0O, 6);
                NotificationScope notificationScopeA002 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 40);
                ECF.A1U(notificationScopeA002, this.A02, strA1G3);
                MailboxSDKJNI.dispatchVOOOOO(48, mailbox, this.A05, this.A04, notificationScopeA002, notificationScopeListenForTaskCompletion);
                return;
        }
        MailboxSDKJNI.dispatchVOOOOO(i, mailbox, str, obj2, obj3, notificationScopeA00);
    }

    public C49660Nsu(MailboxFutureImpl mailboxFutureImpl, C1070751e c1070751e, C877146l c877146l, String str, String str2, int i) {
        this.f2931$t = 2;
        this.A01 = c877146l;
        this.A00 = i;
        this.A03 = mailboxFutureImpl;
        this.A02 = c1070751e;
        this.A05 = str;
        this.A04 = str2;
    }
}
