package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.5VG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VG {
    public final C273418w A00 = C273518x.A00(68773);
    public final C273418w A01 = C273518x.A00(66069);
    public final C273418w A02 = C273518x.A00(68117);

    @NeverInline
    public C5VG() {
    }

    public final void A00(Notification notification, String str) {
        if (notification == null || ((C40351pV) this.A02.A00.get()).A01.A00.get() != C02P.A0Q) {
            return;
        }
        String channelId = notification.getChannelId();
        if (channelId == null || channelId.length() == 0) {
            C18960nH.A0O("MessengerNotificationChannelErrorReporter", "ReportForegroundServiceWithInvalidNotifChannel: %s", str);
            C273418w.A0G(this.A00);
            C0M4 c0m4 = this.A01.A00;
            C40341pU c40341pU = (C40341pU) c0m4.get();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            FbUserSession fbUserSession = C19p.A07;
            Iterator it = c40341pU.A0I(C273418w.A04(c40341pU.A08)).iterator();
            while (it.hasNext()) {
                String id = ((NotificationChannel) it.next()).getId();
                C24750yX.A0C(id);
                arrayListA0t.add(id);
            }
            C114735aR.A02(str, arrayListA0t, C40341pU.A04((C40341pU) c0m4.get()).A02);
        }
    }
}
