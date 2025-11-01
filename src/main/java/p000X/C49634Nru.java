package p000X;

import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Nru */
/* loaded from: classes9.dex */
public final class C49634Nru implements MailboxCallback {

    /* renamed from: $t */
    public final int f2907$t;
    public final Object A00;
    public final Object A01;

    public C49634Nru(Object obj, Object obj2, int i) {
        this.f2907$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        L7S l7sA00;
        String str;
        String str2;
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        switch (this.f2907$t) {
            case 0:
                LvT lvT = (LvT) AbstractC22359AkK.A0z(obj);
                if (lvT == null || C18N.A04(lvT) == 0) {
                    return;
                }
                ((AbstractC62992t9) this.A00).set(((C71Q) this.A01).A04(lvT));
                return;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 31);
                str = "MCAMailboxMessengerPSI";
                str2 = "MessengerPSIDequeueInitialOrPeriodicTask";
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 32);
                str = "MCAMailboxMessengerPSI";
                str2 = "MessengerPSIGetAllMessageIds";
                break;
            case 3:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C101754p6.A00, 17);
                notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28290DTk(this, 5), strA1G);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                i = 13;
                MailboxMessengerPSIJNI.dispatchVOO(i, accountSession, notificationScopeA00);
                return;
            default:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C101754p6.A00, 9);
                notificationScopeA00 = C49662Nsw.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 5);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                i = 16;
                MailboxMessengerPSIJNI.dispatchVOO(i, accountSession, notificationScopeA00);
                return;
        }
        L7B l7b = C101754p6.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str, str2, l7sA00);
    }
}
