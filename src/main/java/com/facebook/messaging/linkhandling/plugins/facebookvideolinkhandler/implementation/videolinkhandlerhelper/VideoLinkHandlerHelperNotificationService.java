package com.facebook.messaging.linkhandling.plugins.facebookvideolinkhandler.implementation.videolinkhandlerhelper;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.inject.FbInjector;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC47000MZw;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C1518078k;
import p000X.C18960nH;
import p000X.C21742AZd;
import p000X.C24750yX;
import p000X.D49;
import p000X.O8I;

/* loaded from: classes9.dex */
public final class VideoLinkHandlerHelperNotificationService extends Service {
    public static boolean A02;
    public final Handler A00 = AnonymousClass001.A09();
    public final Runnable A01 = new O8I(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -375590132);
        int iA04 = C0DX.A04(-1807091472);
        super.onCreate();
        C0DX.A0A(-1660478930, iA04);
        AbstractC07770Ce.A02(544263538, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-2053769809);
        this.A00.removeCallbacks(this.A01);
        super.onDestroy();
        A02 = false;
        C0DX.A0A(-893646765, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int i3;
        int i4;
        int iA01 = AbstractC07770Ce.A01(this, -564745021);
        int iA04 = C0DX.A04(-1711281725);
        int i5 = 1;
        A02 = true;
        long j = 10000;
        if (intent != null && intent.getExtras() != null) {
            long longExtra = intent.getLongExtra(AbstractC93724aA.A00(1310), 10000L);
            if (longExtra > 0) {
                j = longExtra;
            }
        }
        Handler handler = this.A00;
        Runnable runnable = this.A01;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, j);
        if (intent == null || intent.getExtras() == null) {
            i3 = 2;
            C18960nH.A0E("VideoLinkHandlerHelperNotificationService", "Null or invalid intent received");
            C0DX.A0A(-1708208127, iA04);
            i4 = 2058349543;
        } else {
            String stringExtra = intent.getStringExtra(AbstractC93724aA.A00(1693));
            String stringExtra2 = intent.getStringExtra("video_uri");
            boolean booleanExtra = intent.getBooleanExtra("is_e2ee", false);
            String stringExtra3 = intent.getStringExtra(AbstractC93724aA.A00(1433));
            String stringExtra4 = intent.getStringExtra("notification_title");
            String stringExtra5 = intent.getStringExtra(AbstractC93724aA.A00(425));
            int intExtra = intent.getIntExtra(AbstractC93724aA.A00(1435), 0);
            if (stringExtra != null && stringExtra2 != null) {
                Context contextA00 = FbInjector.A00();
                C1518078k c1518078k = new C1518078k(contextA00, (String) null);
                c1518078k.A03 = -1;
                c1518078k.A0K(stringExtra4);
                c1518078k.A0J(stringExtra5);
                c1518078k.A08(intExtra);
                c1518078k.A0R = "service";
                c1518078k.A0e = true;
                c1518078k.A09(0L);
                if (stringExtra3 != null) {
                    c1518078k.A0S = stringExtra3;
                }
                Notification notificationA06 = c1518078k.A06();
                C24750yX.A0C(notificationA06);
                try {
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 34) {
                        i5 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    } else if (i6 < 29) {
                        i5 = 0;
                    }
                    AbstractC47000MZw.A00(notificationA06, this, 20040, i5);
                } catch (IllegalStateException e) {
                    C18960nH.A0Q("VideoLinkHandlerHelperNotificationService", e, (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException)) ? "Failed to startForeground on onStartCommand(). Other Exception. No fallback." : "Failed to startForeground on onStartCommand(). No fallback.");
                }
                C24750yX.A0F(contextA00);
                D49.A01.A00(AbstractC93754aD.A0M(contextA00), stringExtra, stringExtra2, new C21742AZd(this, 33), booleanExtra);
                C18960nH.A0F("VideoLinkHandlerHelperNotificationService", "Notification service started.");
                C0DX.A0A(-469637858, iA04);
                AbstractC07770Ce.A03(34522049, iA01);
                return 2;
            }
            i3 = 2;
            C18960nH.A0E("VideoLinkHandlerHelperNotificationService", "Null or invalid intent received");
            C0DX.A0A(-1240354041, iA04);
            i4 = 852715847;
        }
        AbstractC07770Ce.A03(i4, iA01);
        return i3;
    }
}
