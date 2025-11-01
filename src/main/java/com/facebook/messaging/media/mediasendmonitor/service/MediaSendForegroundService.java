package com.facebook.messaging.media.mediasendmonitor.service;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONException;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC08530Ft;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47000MZw;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C1518078k;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C52572Vr;
import p000X.C55322dd;
import p000X.ECE;
import p000X.GSm;
import p000X.N2W;
import p000X.O8J;

/* loaded from: classes9.dex */
public final class MediaSendForegroundService extends Service {
    public long A00;
    public final Handler A01 = AnonymousClass001.A09();
    public final C273418w A04 = C273518x.A00(132726);
    public final C273418w A02 = C273518x.A00(132724);
    public final C273418w A03 = C273518x.A00(132725);
    public final Runnable A05 = new O8J(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1885589640);
        int iA04 = C0DX.A04(19634963);
        super.onCreate();
        C0DX.A0A(854732353, iA04);
        AbstractC07770Ce.A02(-1128626076, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(156587308);
        this.A01.removeCallbacks(this.A05);
        GSm.A02.set(0L);
        super.onDestroy();
        C0DX.A0A(677639750, iA04);
        AbstractC058102y.A00(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0160  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int onStartCommand(Intent intent, int i, int i2) throws JSONException, NumberFormatException {
        int i3;
        Bundle extras;
        int iA01 = AbstractC07770Ce.A01(this, 1431007);
        int iA04 = C0DX.A04(953172077);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C0M4 c0m4 = this.A02.A00;
        if (!((C52572Vr) c0m4.get()).A00(fbUserSessionA0K)) {
            C18960nH.A0E("MediaSendForegroundService", "Stopping service. Feature not enabled");
            stopSelf();
            ((N2W) C273418w.A0D(this.A03)).A00(ECE.A00(517));
            C0DX.A0A(1054137201, iA04);
            i3 = 1168585094;
        } else if (intent == null || (extras = intent.getExtras()) == null) {
            C18960nH.A0E("MediaSendForegroundService", "Stopping Service. Null or invalid intent received");
            stopSelf();
            ((N2W) C273418w.A0D(this.A03)).A00("invalid_params");
            C0DX.A0A(-845363380, iA04);
            i3 = 48359862;
        } else {
            int i4 = extras.getInt("request_type", 2);
            int i5 = extras.getInt("progress", 0);
            String string = extras.getString("notification_title", "");
            if (string == null) {
                string = "";
            }
            String string2 = extras.getString(AbstractC76793hO.A00(195), "");
            String str = string2 != null ? string2 : "";
            this.A00 = extras.getLong("session_id", 0L);
            if (i4 == 1) {
                try {
                    AbstractC47000MZw.A00(((GSm) C273418w.A0D(this.A04)).A05(C18N.A0D(), string, i5), this, 20043, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                    GSm.A02.set(this.A00);
                    N2W n2w = (N2W) C273418w.A0D(this.A03);
                    n2w.A02++;
                    if (C273418w.A0C(n2w.A07).isMarkerOn(922164096, 1) && n2w.A02 <= 5) {
                        C273418w.A0C(n2w.A07).markerPoint(922164096, 1, AbstractC10760Rg.A0V("start_foreground_success_", n2w.A02));
                        C273418w.A0C(n2w.A07).markerAnnotate(922164096, 1, AbstractC10760Rg.A0V("start_foreground_success_request_", n2w.A02), i4);
                    }
                } catch (IllegalStateException e) {
                    C18960nH.A0Q("MediaSendForegroundService", e, (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException)) ? "Failed to startForeground on onStartCommand(). Other Exception. No fallback." : "Failed to startForeground on onStartCommand(). No fallback.");
                    N2W n2w2 = (N2W) C273418w.A0D(this.A03);
                    n2w2.A01++;
                    if (C273418w.A0C(n2w2.A07).isMarkerOn(922164096, 1) && n2w2.A01 <= 5) {
                        C273418w.A0C(n2w2.A07).markerPoint(922164096, 1, AbstractC10760Rg.A0V("start_foreground_fail_", n2w2.A01));
                        C273418w.A0C(n2w2.A07).markerAnnotate(922164096, 1, AbstractC10760Rg.A0V("start_foreground_fail_exception_", n2w2.A01), e.toString());
                        C273418w.A0C(n2w2.A07).markerAnnotate(922164096, 1, AbstractC10760Rg.A0V("start_foreground_fail_request_", n2w2.A02), i4);
                    }
                }
                Handler handler = this.A01;
                Runnable runnable = this.A05;
                handler.removeCallbacks(runnable);
                c0m4.get();
                handler.postDelayed(runnable, C18N.A0B(C1CO.A0B(fbUserSessionA0K, 0), 36607981948903749L));
                C0DX.A0A(-415442179, iA04);
                i3 = -573823717;
            } else if (i4 != 7) {
                Context contextA0D = C18N.A0D();
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    C0M4 c0m42 = this.A04.A00;
                    C1518078k c1518078kA01 = GSm.A01(contextA0D, (GSm) c0m42.get());
                    c1518078kA01.A0K(string);
                    c1518078kA01.A0J(str);
                    Notification notificationA06 = c1518078kA01.A06();
                    C24750yX.A0C(notificationA06);
                    C55322dd c55322dd = new C55322dd(contextA0D);
                    boolean zAreNotificationsEnabled = c55322dd.A00.areNotificationsEnabled();
                    if (Build.VERSION.SDK_INT >= 33) {
                        boolean z = AbstractC08530Ft.A00(contextA0D, AnonymousClass000.A00(6)) == 0;
                        if (zAreNotificationsEnabled && z) {
                            c0m42.get();
                            c55322dd.A01(null, 10250, notificationA06);
                            N2W n2w3 = (N2W) C273418w.A0D(this.A03);
                            if (C273418w.A0C(n2w3.A07).isMarkerOn(922164096, 1)) {
                                C273418w.A0C(n2w3.A07).markerAnnotate(922164096, 1, "result_notification", i4);
                            }
                        }
                    }
                }
                N2W n2w4 = (N2W) C273418w.A0D(this.A03);
                String strValueOf = String.valueOf(i4);
                if (C273418w.A0C(n2w4.A07).isMarkerOn(922164096, 1)) {
                    C273418w.A0C(n2w4.A07).markerPoint(922164096, 1, "stop_service");
                    C273418w.A0C(n2w4.A07).markerAnnotate(922164096, 1, "stop_reason", strValueOf);
                    C273418w.A0C(n2w4.A07).markerEnd(922164096, 1, (short) 2);
                }
                GSm.A02.set(0L);
                stopSelf();
                C0DX.A0A(-415442179, iA04);
                i3 = -573823717;
            } else {
                c0m4.get();
                if (C18N.A1X(C1CO.A0B(fbUserSessionA0K, 0), 36326506972339338L)) {
                }
                Handler handler2 = this.A01;
                Runnable runnable2 = this.A05;
                handler2.removeCallbacks(runnable2);
                c0m4.get();
                handler2.postDelayed(runnable2, C18N.A0B(C1CO.A0B(fbUserSessionA0K, 0), 36607981948903749L));
                C0DX.A0A(-415442179, iA04);
                i3 = -573823717;
            }
        }
        AbstractC07770Ce.A03(i3, iA01);
        return 2;
    }

    public void onTimeout(int i, int i2) {
        C18960nH.A0N("MediaSendForegroundService", "onTimeout: sessionId: %d, timeoutReason: %d, timeoutId: %d", AbstractC44815L6u.A1Z(Long.valueOf(this.A00), i, i2));
        GSm.A02.set(0L);
        stopSelf();
        ((N2W) C273418w.A0D(this.A03)).A00("service_timeout");
    }
}
