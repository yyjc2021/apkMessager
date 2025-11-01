package com.facebook.screencast;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.IBinder;
import com.facebook.screencast.p107ui.ScreencastActivity;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C1518078k;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C48060Msu;
import p000X.LHS;
import p000X.N0M;

/* loaded from: classes9.dex */
public final class ScreencastService extends Service {
    public static List A00 = AnonymousClass001.A0t();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() throws IllegalStateException {
        int iA00 = AbstractC07770Ce.A00(this, -1624777679);
        int iA04 = C0DX.A04(1410077543);
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 29) {
            NotificationChannel notificationChannel = new NotificationChannel("SCREEN_CAST_NOTIFICATION_CHANNEL_ID", "Screencast background service", 0);
            notificationChannel.setLockscreenVisibility(0);
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            Notification notificationA06 = new C1518078k(this, "SCREEN_CAST_NOTIFICATION_CHANNEL_ID").A06();
            C24750yX.A0C(notificationA06);
            startForeground(20029, notificationA06);
            AbstractC058102y.A01(this);
            List list = A00;
            Iterator itA0z = C18N.A0z(AnonymousClass001.A0v(list));
            while (itA0z.hasNext()) {
                C48060Msu c48060Msu = (C48060Msu) itA0z.next();
                MediaProjection mediaProjection = c48060Msu.A01.getMediaProjection(-1, c48060Msu.A00);
                if (mediaProjection == null) {
                    throw AnonymousClass001.A0O();
                }
                mediaProjection.registerCallback(new LHS(mediaProjection), null);
                ScreencastActivity screencastActivity = c48060Msu.A02;
                N0M n0m = (N0M) C273418w.A0D(screencastActivity.A03);
                n0m.A02 = true;
                n0m.A00 = mediaProjection;
                if (n0m.A01) {
                    n0m.A03.A05(mediaProjection);
                    n0m.A01 = false;
                    n0m.A02 = false;
                    n0m.A00 = null;
                }
                list.remove(c48060Msu);
                screencastActivity.finish();
            }
        }
        C0DX.A0A(1185778275, iA04);
        AbstractC07770Ce.A02(46248310, iA00);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, -1285232295);
        C0DX.A0A(-2144710768, C0DX.A04(-429752882));
        AbstractC07770Ce.A03(783965387, iA01);
        return 0;
    }
}
