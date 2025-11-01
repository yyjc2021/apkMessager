package p000X;

import android.content.Intent;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C94144at implements C4H4, C44G {
    public C94184ax A00;
    public final C273418w A04;
    public final Object A06;
    public final C94164av A07;
    public final C94154au A08;
    public final C273418w A05 = C273518x.A00(16494);
    public final C273418w A02 = C273518x.A00(16795);
    public final C273418w A03 = C273318u.A00(16396);
    public final C273418w A01 = C273518x.A00(16567);

    public C94144at() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A04 = c273418wA00;
        this.A06 = new Object();
        C94154au c94154au = new C94154au(this);
        this.A08 = c94154au;
        C94164av c94164av = new C94164av(this);
        this.A07 = c94164av;
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36322323673991997L)) {
            C94184ax c94184ax = new C94184ax((Handler) this.A03.A00.get(), new C94174aw(this), c94164av, c94154au, (QuickPerformanceLogger) this.A05.A00.get());
            this.A00 = c94184ax;
            c94184ax.A01 = true;
        }
    }

    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
    }

    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) {
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        final C94184ax c94184ax = this.A00;
        if (c94184ax == null || !c94184ax.A01) {
            return;
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
            final int i = c94184ax.A00;
            c94184ax.A00 = i + 1;
            QuickPerformanceLogger quickPerformanceLogger = c94184ax.A05;
            long jCurrentMonotonicTimestamp = quickPerformanceLogger.currentMonotonicTimestamp();
            long jUptimeMillis = SystemClock.uptimeMillis() - motionEvent.getEventTime();
            quickPerformanceLogger.markerStart(895749343, i, jCurrentMonotonicTimestamp - jUptimeMillis, TimeUnit.MILLISECONDS);
            if (quickPerformanceLogger.isMarkerOn(895749343, i)) {
                String strA00 = C94184ax.A00(c94184ax);
                if (strA00 != null) {
                    quickPerformanceLogger.markerAnnotate(895749343, i, "endpoint", strA00);
                }
                String str = "";
                int action = motionEvent.getAction();
                if (action == 0) {
                    str = "touch_down";
                } else if (action == 1) {
                    str = "touch_up";
                }
                quickPerformanceLogger.markerPoint(895749343, i, "touch_delivered");
                quickPerformanceLogger.markerAnnotate(895749343, i, "touch_phase", str);
                quickPerformanceLogger.markerAnnotate(895749343, i, "ontouch_delay", jUptimeMillis);
                SystemClock.elapsedRealtime();
                C94144at c94144at = c94184ax.A04.A00;
                if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c94144at.A04.A00.get())).Ac4(36322323674123070L)) {
                    ((C30041Ly) C273418w.A0D(c94144at.A01)).A03(c94144at.A06);
                }
                c94184ax.A02.post(new Runnable() { // from class: X.4ay
                    public static final String __redex_internal_original_name = "ThreadBasedTRLogger$maybeLogQPLEvent$1";

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.4b3] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final C94184ax c94184ax2 = c94184ax;
                        final int i2 = i;
                        new Runnable() { // from class: X.4b3
                            public static final String __redex_internal_original_name = "ThreadBasedTRLogger$maybeLogQPLEvent$1$1";
                            public int A00;
                            public long A01;
                            public Handler A02;

                            {
                                SystemClock.elapsedRealtime();
                            }

                            public final void A00(Handler handler) {
                                this.A02 = handler;
                                this.A01 = SystemClock.elapsedRealtime();
                                int i3 = this.A00 + 1;
                                this.A00 = i3;
                                c94184ax2.A05.markerPoint(895749343, i2, AbstractC10760Rg.A0V("post_ping_", i3));
                                Handler handler2 = this.A02;
                                if (handler2 == null) {
                                    C24750yX.A0F(handler2);
                                }
                                handler2.post(this);
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                if (SystemClock.elapsedRealtime() - this.A01 >= 20 && this.A00 < 10) {
                                    A00(this.A02);
                                    return;
                                }
                                C94184ax c94184ax3 = c94184ax2;
                                String strA002 = C94184ax.A00(c94184ax3);
                                if (strA002 != null) {
                                    c94184ax3.A05.markerAnnotate(895749343, i2, "completion_endpoint", strA002);
                                }
                                C94144at c94144at2 = c94184ax3.A03.A00;
                                if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c94144at2.A04.A00.get())).Ac4(36322323674123070L)) {
                                    ((C30041Ly) c94144at2.A01.A00.get()).A02(c94144at2.A06);
                                }
                                c94184ax3.A05.markerEnd(895749343, i2, (short) 2);
                            }
                        }.A00(c94184ax2.A02);
                    }
                });
            }
        }
    }

    @Override // p000X.C44G
    public void Caf(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        CaY(motionEvent);
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
