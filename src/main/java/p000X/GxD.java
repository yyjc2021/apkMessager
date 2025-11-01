package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.memberrequests.mca.MailboxMemberRequestsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes7.dex */
public final class GxD implements MailboxCallback {

    /* renamed from: $t */
    public final int f1974$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    public GxD(int i, long j, Object obj, Object obj2, Object obj3, boolean z) {
        this.f1974$t = i;
        this.A03 = obj3;
        this.A00 = j;
        this.A04 = z;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f1974$t == 0) {
            Mailbox mailbox = (Mailbox) obj;
            String strA1G = ECF.A1G(C140206hE.A00, 2);
            NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new ECO(strA1G, this, 6), strA1G, 1);
            ECF.A1U(notificationScopeA01, this.A03, strA1G);
            MailboxMemberRequestsJNI.dispatchVJOOOZ(1, this.A00, mailbox, this.A02, notificationScopeA01, this.A04);
            return;
        }
        int i = ((C5RU) obj).A00;
        C82J c82j = (C82J) this.A03;
        boolean zA03 = C82J.A03(c82j);
        if (i != 0) {
            if (zA03) {
                C82J.A02(c82j);
                FbUserSession fbUserSession = c82j.A00;
                long j = this.A00;
                C24750yX.A0G(fbUserSession, 0);
                ECI.A1A(j, 110);
            }
            C82J.A00((Activity) this.A01, (Context) this.A02, null, C82J.A03(c82j) ? 2132030511 : 2132025327, C82J.A03(c82j) ? 2132030510 : 2132025326);
            return;
        }
        if (zA03) {
            C82J.A02(c82j);
            FbUserSession fbUserSession2 = c82j.A00;
            long j2 = this.A00;
            C24750yX.A0G(fbUserSession2, 0);
            C22369AkV.A07(Long.valueOf(j2), 149, 110, 19);
        }
        if (this.A04) {
            return;
        }
        ((Activity) this.A01).finish();
    }
}
