package p000X;

import android.content.Intent;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.1rk */
/* loaded from: classes2.dex */
public final class C41481rk implements C4H4 {
    public final AbstractC56277RzT A06;
    public final AbstractC56277RzT A07;
    public final C0M4 A00 = new C271918d(16396);
    public final C0M4 A05 = new C271818c(114689);
    public final C0M4 A01 = new C271818c(131128);
    public final Runnable A02 = new Runnable() { // from class: X.1rl
        public static final String __redex_internal_original_name = "FirstFrameTracker$1";

        public RunnableC41491rl() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C41481rk.A01(this.A00, 44826634);
        }
    };
    public final Runnable A03 = new Runnable() { // from class: X.1rm
        public static final String __redex_internal_original_name = "FirstFrameTracker$3";

        public RunnableC41501rm() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C41481rk.A01(this.A00, 44826636);
        }
    };
    public final Runnable A04 = new Runnable() { // from class: X.1rn
        public static final String __redex_internal_original_name = "FirstFrameTracker$5";

        public RunnableC41511rn() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C41481rk.A01(this.A00, 44826635);
        }
    };

    public C41481rk() {
        final int i = 0;
        this.A06 = new AbstractC56277RzT(this, i) { // from class: X.2sT

            /* renamed from: $t */
            public final int f179$t;
            public final Object A00;

            {
                this.f179$t = i;
                this.A00 = this;
            }

            @Override // p000X.AbstractC56277RzT
            public void A04(long j) {
                Handler handler;
                Runnable runnable;
                int i2 = this.f179$t;
                Object obj = this.A00;
                if (i2 != 0) {
                    C41481rk c41481rk = (C41481rk) obj;
                    handler = (Handler) c41481rk.A00.get();
                    runnable = c41481rk.A04;
                } else {
                    C41481rk c41481rk2 = (C41481rk) obj;
                    handler = (Handler) c41481rk2.A00.get();
                    runnable = c41481rk2.A03;
                }
                handler.postAtFrontOfQueue(runnable);
            }
        };
        final int i2 = 1;
        this.A07 = new AbstractC56277RzT(this, i2) { // from class: X.2sT

            /* renamed from: $t */
            public final int f179$t;
            public final Object A00;

            {
                this.f179$t = i2;
                this.A00 = this;
            }

            @Override // p000X.AbstractC56277RzT
            public void A04(long j) {
                Handler handler;
                Runnable runnable;
                int i22 = this.f179$t;
                Object obj = this.A00;
                if (i22 != 0) {
                    C41481rk c41481rk = (C41481rk) obj;
                    handler = (Handler) c41481rk.A00.get();
                    runnable = c41481rk.A04;
                } else {
                    C41481rk c41481rk2 = (C41481rk) obj;
                    handler = (Handler) c41481rk2.A00.get();
                    runnable = c41481rk2.A03;
                }
                handler.postAtFrontOfQueue(runnable);
            }
        };
    }

    public static void A00(View view, C41481rk c41481rk, Runnable runnable) {
        C02M.A05("FirstFrameTracker.setLayoutListener", 172338208);
        try {
            View rootView = view.getRootView();
            rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1ro
                public final /* synthetic */ View A00;
                public final /* synthetic */ C41481rk A01;
                public final /* synthetic */ Runnable A02;

                public ViewTreeObserverOnGlobalLayoutListenerC41521ro(View rootView2, C41481rk c41481rk2, Runnable runnable2) {
                    c41481rk = c41481rk2;
                    view = rootView2;
                    runnable = runnable2;
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    ((Handler) c41481rk.A00.get()).postAtFrontOfQueue(runnable);
                }
            });
            C02M.A00(-541398266);
        } catch (Throwable th) {
            C02M.A00(-1820079950);
            throw th;
        }
    }

    public static void A01(C41481rk c41481rk, int i) {
        C0M4 c0m4 = c41481rk.A01;
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(i, "endpoint", C19510oB.A01());
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(i, (short) 2);
    }

    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
    }

    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) {
        View view;
        C0M4 c0m4 = this.A01;
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(44826636);
        if (((LightweightQuickPerformanceLogger) c0m4.get()).isMarkerOn(44826636, true)) {
            if (abstractC48312Ay == null || (view = abstractC48312Ay.mView) == null) {
                ((UAL) this.A05.get()).Chx(this.A06);
            } else {
                A00(view, this, this.A03);
            }
        }
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
