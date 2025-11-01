package com.facebook.advancedcryptotransport.api.impl.service;

import android.app.Application;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.meta.common.appcontext.AppContext;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC36436HSr;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47000MZw;
import p000X.AbstractC76793hO;
import p000X.AbstractC76803hP;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C072409y;
import p000X.C0DX;
import p000X.C14280dL;
import p000X.C1518078k;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1T1;
import p000X.C22430AlU;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C78773lK;
import p000X.O72;

/* loaded from: classes9.dex */
public final class AdvancedCryptoTransportNotificationService extends Service {
    public boolean A00;
    public ResultReceiver A01;
    public final Handler A02 = AnonymousClass001.A09();
    public final Runnable A05 = new O72(this);
    public final C273418w A04 = C273518x.A00(67802);
    public final C273418w A03 = C273518x.A00(81983);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-936335602);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("reason", this.A00 ? "timeout" : "offline_marker");
        ResultReceiver resultReceiver = this.A01;
        if (resultReceiver != null) {
            resultReceiver.send(1, bundleA0G);
        }
        this.A02.removeCallbacks(this.A05);
        super.onDestroy();
        C0DX.A0A(2043673068, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws Resources.NotFoundException {
        String stringExtra;
        boolean z;
        int iA01 = AbstractC07770Ce.A01(this, 1669484103);
        int iA04 = C0DX.A04(-1365185724);
        if (intent == null || intent.getExtras() == null) {
            stringExtra = null;
        } else {
            this.A01 = (ResultReceiver) intent.getParcelableExtra(AsyncBroadcastReceiverObserver.RECEIVER);
            stringExtra = intent.getStringExtra(AbstractC76793hO.A00(399));
        }
        Context applicationContext = AppContext.A01().getApplicationContext();
        Application applicationA00 = C14280dL.A00();
        String strA0k = AbstractC93744aC.A0k(applicationContext.getResources(), 2132032736);
        String strA0k2 = AbstractC93744aC.A0k(applicationContext.getResources(), 2132032735);
        int iA012 = ((C78773lK) C273418w.A0D(this.A03)).A01();
        String strA00 = AbstractC76793hO.A00(61);
        String packageName = applicationA00.getPackageName();
        Intent intentA03 = AbstractC76803hP.A03();
        AbstractC44811L6q.A0u(intentA03, packageName, strA00);
        intentA03.setFlags(67174400);
        AbstractC36436HSr.A12(intentA03, AbstractC93724aA.A00(80));
        C072409y c072409y = new C072409y();
        c072409y.A0C(intentA03);
        PendingIntent pendingIntentA01 = c072409y.A01(applicationA00, (int) System.currentTimeMillis(), 134217728);
        C1518078k c1518078k = new C1518078k(applicationA00, (String) null);
        c1518078k.A03 = -1;
        c1518078k.A0K(strA0k);
        c1518078k.A0J(strA0k2);
        c1518078k.A08(iA012);
        c1518078k.A0R = "service";
        c1518078k.A0e = true;
        c1518078k.A09(0L);
        if (stringExtra != null) {
            c1518078k.A0S = stringExtra;
        }
        if (pendingIntentA01 != null) {
            c1518078k.A0A(pendingIntentA01);
        }
        Notification notificationA06 = c1518078k.A06();
        C24750yX.A0C(notificationA06);
        try {
            z = true;
            AbstractC47000MZw.A00(notificationA06, this, 20030, 1);
        } catch (IllegalStateException e) {
            C18960nH.A0Q("AdvancedCryptoTransportNotificationService", e, (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException)) ? "Failed to startForeground on onStartCommand(). Other Exception. No fallback." : "Failed to startForeground on onStartCommand(). No fallback.");
            z = false;
        }
        C18P.A0v();
        C1T1 c1t1 = (C1T1) C273418w.A0D(this.A04);
        C1T1.A04(c1t1, new C22430AlU(7, c1t1, z), 1);
        Handler handler = this.A02;
        Runnable runnable = this.A05;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, LocationComponentOptions.STALE_STATE_DELAY_MS);
        C18960nH.A0F("AdvancedCryptoTransportNotificationService", "Notification service started.");
        C0DX.A0A(-53151223, iA04);
        AbstractC07770Ce.A03(611424794, iA01);
        return 2;
    }

    public void onTimeout(int i, int i2) {
        C18960nH.A0N("AdvancedCryptoTransportNotificationService", "onTimeout: timeoutReason: %d, timeoutId: %d", AbstractC44813L6s.A1b(i, i2));
        stopSelf();
    }
}
