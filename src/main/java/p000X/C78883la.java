package p000X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.advancedcryptotransport.api.impl.service.AdvancedCryptoTransportNotificationService;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.3la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78883la {
    public long A00;
    public Context A01;
    public boolean A02;
    public final NotificationChannel A03;
    public final NotificationManager A04;
    public final Handler A05;
    public final C78873lZ A06;
    public final RealtimeSinceBootClock A07;
    public final C273418w A08;
    public final C2L6 A09;
    public final Runnable A0A;
    public volatile long A0B;

    public C78883la(NotificationChannel notificationChannel, NotificationManager notificationManager, C78873lZ c78873lZ) {
        C24750yX.A0G(c78873lZ, 3);
        this.A04 = notificationManager;
        this.A03 = notificationChannel;
        this.A06 = c78873lZ;
        this.A00 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        this.A09 = new C2L6(C38941mF.A00);
        this.A05 = new Handler(Looper.getMainLooper());
        this.A0A = new Runnable() { // from class: X.3lb
            public static final String __redex_internal_original_name = "AdvancedCryptoTransportDefaultNotificationServiceLauncher$runnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                Context context = this.A00.A01;
                C18O.A0M().A0J(context, C18N.A0E(context, AdvancedCryptoTransportNotificationService.class));
            }
        };
        this.A0B = -1L;
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A07 = realtimeSinceBootClock;
        this.A08 = C273518x.A00(67802);
    }
}
