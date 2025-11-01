package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LA5 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2675$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public LA5(int i, long j, Object obj, Object obj2) {
        this.f2675$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        L7S l7sA00;
        String str;
        String str2;
        int i2;
        switch (this.f2675$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C2S9.A00, 0);
                NotificationScope notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 0);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxCoreJNI.dispatchVIJOO(8, 22, this.A00, accountSession, notificationScopeA00);
                return;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 23);
                str = "MCAMailboxInThreadBanner";
                str2 = "DeleteExpiredBanners";
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 61);
                str = "MCAMailboxSticker";
                str2 = "IssueFetchStickerForLogging";
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 66);
                str = "MCAMailboxStickerPicker";
                str2 = "FetchSavedSticker";
                i = 0;
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
        }
        i2 = 1;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
    }
}
