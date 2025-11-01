package p000X;

import android.app.Notification;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47699Mmj {
    public final C48172MvF A00;

    public C47699Mmj(Notification notification, FbUserSession fbUserSession, MessagingNotification messagingNotification, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C48172MvF c48172MvF = new C48172MvF();
        c48172MvF.A02 = C1Y9.A02;
        c48172MvF.A05 = C1YE.A01;
        c48172MvF.A01 = fbUserSession;
        c48172MvF.A03 = messagingNotification;
        c48172MvF.A00 = notification;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c48172MvF;
    }
}
