package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* loaded from: classes9.dex */
public final class NsN implements MailboxCallback {

    /* renamed from: $t */
    public final int f2925$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public NsN(Object obj, Object obj2, String str, String str2, int i, int i2, long j) {
        this.f2925$t = i2;
        this.A02 = obj2;
        this.A03 = obj;
        this.A00 = i;
        this.A01 = j;
        this.A05 = str;
        this.A04 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object c47984MrZ;
        L7S l7sA00;
        String strA00;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f2925$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                c47984MrZ = false;
                l7sA00 = L7S.A00(this, 41);
                strA00 = AbstractC22351AkC.A00(336);
                str = "OpenAttachmentUpdateInterventionType";
                i2 = 1;
                break;
            case 1:
                String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 21);
                NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 45);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                MailboxSDKJNI.dispatchVJOOOO(56, this.A01, mailbox, this.A04, this.A05, notificationScopeA00);
                return;
            default:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                c47984MrZ = new C47984MrZ();
                l7sA00 = L7S.A00(this, 76);
                strA00 = "MCAMailboxTam";
                str = "TamClientXmaDataclassUpdateRFXmaDataclass";
                i = 0;
                i2 = 1;
                L7B l7b = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c47984MrZ, i, i2, strA00, str, l7sA00);
    }
}
