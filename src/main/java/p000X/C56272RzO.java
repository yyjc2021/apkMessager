package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.RzO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56272RzO implements MailboxCallback {

    /* renamed from: $t */
    public final int f3283$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public C56272RzO(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f3283$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f3283$t != 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxPresence", "PresenceStateForAllUsers", C56229Ryd.A00(this, 60));
            return;
        }
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C22C.A00, 67);
        NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 32);
        ECF.A1U(notificationScopeA00, this.A02, strA1G);
        MailboxEncryptedBackupsJNI.dispatchVOOOZ(43, accountSession, this.A01, notificationScopeA00, this.A03);
    }
}
