package p000X;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.messaging.media.mediasendmonitor.service.MediaSendForegroundService;

/* loaded from: classes9.dex */
public final class NLS {
    public int A00;
    public int A01;
    public int A02;
    public final C273418w A03 = C273518x.A00(132726);
    public final C19p A05 = AbstractC165627oS.A0L();
    public final N2W A04 = (N2W) C272118f.A01(132725);

    public static final EnumC55002cn A00(int i) {
        return i != 2 ? i != 4 ? EnumC55002cn.NONE : EnumC55002cn.VIDEO : EnumC55002cn.IMAGE;
    }

    public static final void A01(Context context, NLS nls, String str, String str2, int i, int i2, long j) {
        Intent intentA0E = C18N.A0E(context, MediaSendForegroundService.class);
        intentA0E.putExtra("session_id", j);
        intentA0E.putExtra("request_type", i);
        intentA0E.putExtra("progress", i2);
        intentA0E.putExtra("notification_title", str);
        intentA0E.putExtra(AbstractC76793hO.A00(195), str2);
        if (i != 1) {
            C18O.A0M().A0E(context, intentA0E);
            return;
        }
        try {
            C18O.A0M().A0H(context, intentA0E);
        } catch (IllegalStateException e) {
            N2W n2w = nls.A04;
            if (C273418w.A0C(n2w.A07).isMarkerOn(922164096, 1)) {
                C273418w.A0C(n2w.A07).markerAnnotate(922164096, 1, "start_service_exception", e.getMessage());
            }
            if (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException)) {
                throw e;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00f7 A[Catch: all -> 0x0104, TRY_LEAVE, TryCatch #0 {, blocks: (B:45:0x0005, B:47:0x0013, B:49:0x0017, B:54:0x0023, B:56:0x003b, B:58:0x003f, B:59:0x0075, B:61:0x007d, B:62:0x008a, B:63:0x0090, B:65:0x009e, B:67:0x00cc, B:72:0x00dd, B:74:0x00f7), top: B:80:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A02(Context context, String str, int i, int i2, int i3, long j) {
        boolean z;
        N2W n2w;
        String strA03 = str;
        synchronized (this) {
            C24750yX.A0G(strA03, 5);
            int i4 = this.A00;
            if (i4 != i2 || this.A01 != i || this.A02 != i3) {
                if (i2 != i4) {
                    N2W n2w2 = this.A04;
                    n2w2.A04++;
                    if (C273418w.A0C(n2w2.A07).isMarkerOn(922164096, 1) && n2w2.A04 <= 5) {
                        C273418w.A0C(n2w2.A07).markerPoint(922164096, 1, AbstractC10760Rg.A0V("update_media_attempt_", n2w2.A04));
                        C273418w.A0C(n2w2.A07).markerAnnotate(922164096, 1, AbstractC10760Rg.A0V("update_media_type_", n2w2.A04), i);
                        C273418w.A0C(n2w2.A07).markerAnnotate(922164096, 1, AbstractC10760Rg.A0V("update_media_count_", n2w2.A04), i2);
                    }
                    this.A00 = i2;
                    if (strA03.length() == 0) {
                        C273418w.A0G(this.A03);
                        strA03 = GSm.A03(context, A00(i), i2);
                    }
                    A01(context, this, strA03, "", 7, i3, j);
                }
                this.A01 = i;
                this.A02 = i3;
                if (GSm.A02.get() == j) {
                    C0M4 c0m4 = this.A03.A00;
                    GSm gSm = (GSm) c0m4.get();
                    Context contextA0D = C18N.A0D();
                    c0m4.get();
                    Notification notificationA05 = gSm.A05(contextA0D, GSm.A03(context, A00(i), i2), i3);
                    C55322dd c55322dd = new C55322dd(context);
                    boolean zAreNotificationsEnabled = c55322dd.A00.areNotificationsEnabled();
                    if (Build.VERSION.SDK_INT >= 33) {
                        z = false;
                        if (AbstractC08530Ft.A00(context, AnonymousClass000.A00(6)) == 0) {
                        }
                        if (zAreNotificationsEnabled && z) {
                            c55322dd.A01(null, 20043, notificationA05);
                            n2w = this.A04;
                            int i5 = this.A02;
                            if (C273418w.A0C(n2w.A07).isMarkerOn(922164096, 1)) {
                                C273418w.A0C(n2w.A07).markerAnnotate(922164096, 1, "progress_notification", i5);
                            }
                        }
                    }
                    z = true;
                    if (zAreNotificationsEnabled) {
                        c55322dd.A01(null, 20043, notificationA05);
                        n2w = this.A04;
                        int i52 = this.A02;
                        if (C273418w.A0C(n2w.A07).isMarkerOn(922164096, 1)) {
                        }
                    }
                }
            }
        }
    }
}
