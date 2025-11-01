package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.L9e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44866L9e implements MailboxCallback {

    /* renamed from: $t */
    public final int f2665$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public C44866L9e(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, String str, int i, boolean z) {
        this.f2665$t = i;
        this.A00 = c2s9;
        this.A01 = mailboxFutureImpl;
        this.A02 = str;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA00;
        String str;
        boolean z;
        int i;
        int i2 = this.f2665$t;
        AccountSession accountSession = (AccountSession) obj;
        L7B l7b = C2S9.A00;
        if (i2 != 0) {
            String strA1G = ECF.A1G(l7b, 4);
            notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 11);
            ECF.A1U(notificationScopeA00, this.A01, strA1G);
            str = this.A02;
            z = this.A03;
            i = 54;
        } else {
            String strA1G2 = ECF.A1G(l7b, 7);
            notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 9);
            ECF.A1U(notificationScopeA00, this.A01, strA1G2);
            str = this.A02;
            z = this.A03;
            i = 50;
        }
        MailboxCoreJNI.dispatchVOOOZ(i, accountSession, str, notificationScopeA00, z);
    }
}
