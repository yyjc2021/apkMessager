package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.view.ViewTreeObserver;
import redex.C$StoreFenceHelper;

/* renamed from: X.4gn */
/* loaded from: classes4.dex */
public final class ViewTreeObserverOnPreDrawListenerC97174gn implements ViewTreeObserver.OnPreDrawListener {
    public final Handler A01 = AnonymousClass001.A09();
    public final Runnable A02 = new Runnable() { // from class: X.4go
        public static final String __redex_internal_original_name = "DrawTimerOnPreDrawListener$1";

        @Override // java.lang.Runnable
        public void run() {
            long j;
            ViewTreeObserverOnPreDrawListenerC97174gn viewTreeObserverOnPreDrawListenerC97174gn = this.A00;
            int i = viewTreeObserverOnPreDrawListenerC97174gn.A00;
            if (i != -1) {
                C157897ao c157897ao = C157897ao.A09;
                synchronized (c157897ao) {
                    C0OO.A01(c157897ao.A07, "mOngoingCalls is always non-null when mEnabled");
                    if (Thread.currentThread() != c157897ao.A03 || i != c157897ao.A00 - 1 || i < 0 || i >= c157897ao.A07.length) {
                        c157897ao.A06 = true;
                    }
                    if (!c157897ao.A06) {
                        C157157Yo[] c157157YoArr = c157897ao.A07;
                        C157157Yo c157157Yo = c157157YoArr[i];
                        int i2 = c157897ao.A00 - 1;
                        c157897ao.A00 = i2;
                        C7Rg[] c7RgArr = c157897ao.A08;
                        if (c7RgArr != null) {
                            int i3 = c157897ao.A01;
                            C7Rg c7Rg = c7RgArr[i3];
                            C157157Yo c157157Yo2 = i2 > 0 ? c157157YoArr[0] : null;
                            if (c7Rg == null || c157157Yo2 != c7Rg.A03) {
                                long jUptimeMillis = SystemClock.uptimeMillis() - c157157Yo.A01;
                                if (jUptimeMillis >= c157897ao.A02) {
                                    if (c7Rg == null || c157157Yo != c7Rg.A03) {
                                        if (c157157Yo2 == null) {
                                            c157157Yo2 = c157157Yo;
                                            j = jUptimeMillis;
                                        } else {
                                            j = -1;
                                        }
                                        c157897ao.A01 = (i3 + 1) % c7RgArr.length;
                                        Throwable th = c157897ao.A04 ? new Throwable() : null;
                                        c157157Yo.A02 = true;
                                        c157157Yo2.A02 = true;
                                        C7Rg[] c7RgArr2 = c157897ao.A08;
                                        int i4 = c157897ao.A01;
                                        C7Rg c7Rg2 = new C7Rg();
                                        c7Rg2.A02 = c157157Yo;
                                        c7Rg2.A00 = jUptimeMillis;
                                        c7Rg2.A03 = c157157Yo2;
                                        c7Rg2.A01 = j;
                                        c7Rg2.A04 = th;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c7RgArr2[i4] = c7Rg2;
                                    } else {
                                        c7Rg.A01 = jUptimeMillis;
                                    }
                                }
                            }
                        }
                    }
                }
                viewTreeObserverOnPreDrawListenerC97174gn.A00 = -1;
            }
        }
    };
    public int A00 = -1;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int i;
        if (this.A00 == -1) {
            C157897ao c157897ao = C157897ao.A09;
            if (c157897ao.A05 && Thread.currentThread() == c157897ao.A03) {
                C0OO.A01(c157897ao.A07, "mOngoingCalls is always non-null when mEnabled");
                synchronized (c157897ao) {
                    if (!c157897ao.A06) {
                        i = c157897ao.A00;
                        C157157Yo[] c157157YoArr = c157897ao.A07;
                        if (i < c157157YoArr.length - 1) {
                            C157157Yo c157157Yo = c157157YoArr[i];
                            if (c157157Yo.A02) {
                                c157157Yo = new C157157Yo();
                                c157157YoArr[i] = c157157Yo;
                            }
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            if (c157157Yo.A02) {
                                throw new IllegalStateException();
                            }
                            c157157Yo.A00 = -1910639307;
                            c157157Yo.A01 = jUptimeMillis;
                            c157897ao.A00 = i + 1;
                        }
                    }
                    i = -1;
                }
                this.A00 = i;
                this.A01.postAtFrontOfQueue(this.A02);
            } else {
                i = -1;
                this.A00 = i;
                this.A01.postAtFrontOfQueue(this.A02);
            }
        }
        return true;
    }
}
