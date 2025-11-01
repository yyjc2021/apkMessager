package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.L9p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44875L9p implements MailboxCallback {

    /* renamed from: $t */
    public final int f2669$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C44875L9p(int i, int i2, Object obj, Object obj2) {
        this.f2669$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        L7S l7sA00;
        String str;
        String str2;
        int i;
        int i2;
        switch (this.f2669$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C2S9.A00, 32);
                NotificationScope notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 4);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxCoreJNI.dispatchVIOO(29, this.A00, accountSession, notificationScopeA00);
                return;
            case 1:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 70);
                str = "MCAMailboxTam";
                str2 = "TamClientPendingThreadCount";
                i = 0;
                L7B l7b = C37781kC.A00;
                i2 = 0;
                break;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 74);
                str = "MCAMailboxTam";
                str2 = "TamClientThreadBannerMigrateToMessageRequestExplicitAccept";
                i2 = 1;
                L7B l7b2 = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
    }
}
