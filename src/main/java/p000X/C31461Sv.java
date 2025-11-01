package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Sv */
/* loaded from: classes2.dex */
public final class C31461Sv {
    public TimerTask A00;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final InterfaceC90154In A0I;
    public final C4M4 A0J;
    public final Context A0K;
    public final C273418w A0L;
    public final Timer A0M;
    public final C273418w A0C = C273518x.A00(65824);
    public AtomicReference A01 = new AtomicReference(null);

    public C31461Sv() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0K = contextA00;
        this.A0B = C27791Ba.A00(contextA00, 65619);
        this.A0G = C273518x.A00(67424);
        this.A0H = C273318u.A00(67523);
        this.A0L = C273518x.A00(16494);
        this.A0A = C273518x.A00(65725);
        this.A0D = C273518x.A00(68543);
        this.A0F = C273518x.A00(67803);
        this.A0E = C273518x.A00(67806);
        this.A0M = new Timer();
        this.A0I = new C63232tZ(this, 2);
        this.A0J = new C4M4() { // from class: X.1Sw
            public C31471Sw() {
            }

            @Override // p000X.C4M4
            public synchronized void BnA(long j, long j2, long j3, long j4) {
                C31461Sv c31461Sv = this.A00;
                if (c31461Sv.A05) {
                    C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_act_preview_notification");
                    C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "preview_total_count", j);
                    C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "preview_message_count", j2);
                    C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "preview_receipt_count", j3);
                    C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "preview_notification_count", j4);
                }
            }

            @Override // p000X.C4M4
            public synchronized void BnB() {
                C31461Sv c31461Sv = this.A00;
                if (c31461Sv.A05) {
                    QuickPerformanceLogger quickPerformanceLoggerA00 = C31461Sv.A00(c31461Sv);
                    C31451Su c31451Su = (C31451Su) c31461Sv.A0F.A00.get();
                    quickPerformanceLoggerA00.markerAnnotate(729359638, "time_since_last_secure_noti_recv_ms", c31451Su.A01 == 0 ? -1L : C273418w.A01(c31451Su.A02) - c31451Su.A01);
                    C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_act_sync_completed");
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                    FbUserSession fbUserSession = C19p.A07;
                    C1BN.A06(interfaceC90234Iy);
                    if (c31461Sv.A05) {
                        C31461Sv.A00(c31461Sv).markerEnd(729359638, (short) 2);
                        TimerTask timerTask = c31461Sv.A00;
                        if (timerTask != null) {
                            timerTask.cancel();
                        }
                        c31461Sv.A00 = null;
                        c31461Sv.A05 = false;
                    }
                }
            }

            @Override // p000X.C4M4
            public void CDe(int i, int i2) {
            }

            @Override // p000X.C4M4
            public void CDf(boolean z, int i) {
            }

            @Override // p000X.C4M4
            public void CHj(int i) {
            }
        };
    }

    public static final QuickPerformanceLogger A00(C31461Sv c31461Sv) {
        return (QuickPerformanceLogger) c31461Sv.A0L.A00.get();
    }

    public static final void A01(FbUserSession fbUserSession, C31461Sv c31461Sv, String str) {
        String str2;
        if (c31461Sv.A05) {
            A00(c31461Sv).markerAnnotate(729359638, "overlap_reason", str);
            A00(c31461Sv).markerPoint(729359638, AbstractC10760Rg.A0Z("on_overlap_", str));
            return;
        }
        A00(c31461Sv).markerStartWithCancelPolicy(729359638, false, 0, -1L, TimeUnit.NANOSECONDS);
        A00(c31461Sv).markerAnnotate(729359638, "start_reason", str);
        A00(c31461Sv).markerAnnotate(729359638, "is_dolphin", c31461Sv.A09);
        A00(c31461Sv).markerAnnotate(729359638, "is_armadillo", c31461Sv.A07);
        A00(c31461Sv).markerAnnotate(729359638, "start_network_state", c31461Sv.A03);
        A00(c31461Sv).markerAnnotate(729359638, "start_chatd_state", c31461Sv.A08);
        A00(c31461Sv).markerAnnotate(729359638, "is_armadillo_cutover_enabled", c31461Sv.A06);
        A00(c31461Sv).markerAnnotate(729359638, "bsd_cold_start_mode", BackgroundStartupDetector._coldStartMode);
        A00(c31461Sv).markerAnnotate(729359638, "bsd_is_background", BackgroundStartupDetector.Companion.A07());
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(c31461Sv);
        C0M4 c0m4 = c31461Sv.A0A.A00;
        quickPerformanceLoggerA00.markerAnnotate(729359638, "is_background", ((C1GO) c0m4.get()).A0I());
        c0m4.get();
        if (C1GO.A04()) {
            str2 = "run_on_install";
        } else {
            c0m4.get();
            str2 = C1GO.A05() ? "run_on_upgrade" : "run_on_normal";
        }
        A00(c31461Sv).markerAnnotate(729359638, "app_run_state", str2);
        C56902gk.A00(fbUserSession, A00(c31461Sv), 729359638, 0);
        C57002gu c57002gu = new TimerTask() { // from class: X.2gu
            public static final String __redex_internal_original_name = "MPLDataFreshnessTracker$startMarker$1";
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C31461Sv A01;

            public C57002gu(FbUserSession fbUserSession2, C31461Sv c31461Sv2) {
                c31461Sv = c31461Sv2;
                fbUserSession = fbUserSession2;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C31461Sv c31461Sv2 = c31461Sv;
                synchronized (c31461Sv2) {
                    if (c31461Sv2.A05) {
                        C31461Sv.A00(c31461Sv2).markerAnnotate(729359638, "end_reason", "timeout");
                        C31461Sv.A00(c31461Sv2).markerEnd(729359638, (short) 113);
                        TimerTask timerTask = c31461Sv2.A00;
                        if (timerTask != null) {
                            timerTask.cancel();
                        }
                        c31461Sv2.A00 = null;
                        c31461Sv2.A05 = false;
                    }
                }
            }
        };
        c31461Sv2.A00 = c57002gu;
        c31461Sv2.A0M.schedule(c57002gu, 180000L);
        c31461Sv2.A05 = true;
    }

    public static final void A02(C31461Sv c31461Sv, String str) {
        if (c31461Sv.A05) {
            A00(c31461Sv).markerAnnotate(729359638, "end_reason", str);
            A00(c31461Sv).markerEnd(729359638, (short) 4);
            TimerTask timerTask = c31461Sv.A00;
            if (timerTask != null) {
                timerTask.cancel();
            }
            c31461Sv.A00 = null;
            c31461Sv.A05 = false;
        }
    }

    public final synchronized String A03() {
        return this.A08 ? "CONNECTED" : "DISCONNECTED";
    }
}
