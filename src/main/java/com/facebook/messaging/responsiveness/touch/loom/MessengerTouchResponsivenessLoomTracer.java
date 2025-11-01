package com.facebook.messaging.responsiveness.touch.loom;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C102134pn;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1GO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.HandlerC102154pp;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class MessengerTouchResponsivenessLoomTracer {
    public static final C102134pn A05 = new C102134pn();
    public HandlerC102154pp A00;
    public final C273418w A04 = C273318u.A00(65552);
    public final C273418w A03 = C273518x.A00(16494);
    public final C273418w A02 = AbstractC93734aB.A0b();
    public final C273418w A01 = AbstractC93734aB.A0Y();

    /* JADX WARN: Type inference failed for: r4v0, types: [X.4pp, android.os.Handler] */
    public final void A00(final String str, final String str2) {
        C0M4 c0m4 = this.A02.A00;
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36317345807544674L)) {
            FbUserSession fbUserSession = C19p.A07;
            final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A04.A00.get());
            long jAxI = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).AxI(36598820783854265L);
            if (jAxI >= 0) {
                final QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A03.A00.get();
                final C1GO c1go = (C1GO) this.A01.A00.get();
                ?? r4 = new Handler(fbUserSessionA06, c1go, quickPerformanceLogger, str, str2) { // from class: X.4pp
                    public final long A00;
                    public final C1GO A01;
                    public final QuickPerformanceLogger A02;
                    public final String A03;
                    public final String A04;
                    public final FbUserSession A05;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(Looper.getMainLooper());
                        C24750yX.A0G(fbUserSessionA06, 1);
                        C24750yX.A0G(quickPerformanceLogger, 2);
                        C24750yX.A0G(c1go, 6);
                        this.A05 = fbUserSessionA06;
                        this.A02 = quickPerformanceLogger;
                        this.A00 = 10000L;
                        this.A04 = str;
                        this.A03 = str2;
                        this.A01 = c1go;
                    }

                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        C24750yX.A0G(message, 0);
                        removeMessages(0);
                        removeMessages(1);
                        int i = message.what;
                        if (i != 0) {
                            if (i == 1) {
                                this.A02.markerEnd(895756640, (short) 2);
                                return;
                            }
                            return;
                        }
                        Object obj = message.obj;
                        C24750yX.A0K(obj, AbstractC44809L6o.A00(0));
                        long jA07 = AnonymousClass001.A07(obj);
                        C272118f.A01(67424);
                        QuickPerformanceLogger quickPerformanceLogger2 = this.A02;
                        quickPerformanceLogger2.markerStart(895756640);
                        quickPerformanceLogger2.markerAnnotate(895756640, "marker_start", "start");
                        String str3 = this.A04;
                        C24750yX.A0G(str3, 1);
                        quickPerformanceLogger2.markerAnnotate(895756640, "surface", str3);
                        String strA00 = C18M.A00(2138);
                        String str4 = this.A03;
                        C24750yX.A0G(str4, 1);
                        quickPerformanceLogger2.markerAnnotate(895756640, strA00, str4);
                        quickPerformanceLogger2.markerAnnotate(895756640, "time_since_foreground_millis", jA07);
                        quickPerformanceLogger2.markerAnnotate(895756640, "is_dolphin", true);
                        quickPerformanceLogger2.markerAnnotate(895756640, "is_app_in_background", this.A01.A0I());
                        sendEmptyMessageDelayed(1, this.A00);
                    }
                };
                this.A00 = r4;
                r4.sendMessageDelayed(r4.obtainMessage(0, Long.valueOf(jAxI)), jAxI);
            }
        }
    }
}
