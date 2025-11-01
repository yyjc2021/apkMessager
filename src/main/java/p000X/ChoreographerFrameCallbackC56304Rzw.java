package p000X;

import android.os.Handler;
import android.view.Choreographer;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Rzw */
/* loaded from: classes11.dex */
public final class ChoreographerFrameCallbackC56304Rzw implements Choreographer.FrameCallback {

    /* renamed from: $t */
    public final int f3286$t;
    public final Object A00;

    @NeverInline
    public ChoreographerFrameCallbackC56304Rzw(Object obj, int i) {
        this.f3286$t = i;
        this.A00 = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Choreographer choreographer;
        Choreographer choreographer2;
        int[] iArr;
        int i;
        switch (this.f3286$t) {
            case 0:
                ((Runnable) this.A00).run();
                return;
            case 1:
                C58796Tco c58796Tco = ((C58525TKw) this.A00).A01;
                if (c58796Tco.A07) {
                    TM5 tm5 = c58796Tco.A04;
                    C58525TKw c58525TKw = c58796Tco.A05;
                    Choreographer.FrameCallback choreographerFrameCallbackC56304Rzw = c58525TKw.A00;
                    if (choreographerFrameCallbackC56304Rzw == null) {
                        choreographerFrameCallbackC56304Rzw = new ChoreographerFrameCallbackC56304Rzw(c58525TKw, 1);
                        c58525TKw.A00 = choreographerFrameCallbackC56304Rzw;
                    }
                    tm5.A00.removeFrameCallback(choreographerFrameCallbackC56304Rzw);
                    c58796Tco.A01 = null;
                    c58796Tco.A07 = false;
                    return;
                }
                if (c58796Tco.A01 != null) {
                    if ((c58796Tco.A02 != null && c58796Tco.A00 > j) || !c58796Tco.A06) {
                        c58796Tco.A04.A00(c58796Tco.A05);
                        return;
                    }
                    Long l = c58796Tco.A02;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        c58796Tco.A00 = jLongValue * ((j / jLongValue) + 1);
                    }
                    C8DP c8dp = c58796Tco.A01;
                    System.nanoTime();
                    if (Thread.currentThread() == c8dp.A01) {
                        c8dp.A03.A0I(c58796Tco);
                        return;
                    } else {
                        C8DP.A00(c8dp, c58796Tco, 3);
                        return;
                    }
                }
                return;
            case 2:
                C58894Tea c58894Tea = (C58894Tea) this.A00;
                if (c58894Tea.A05) {
                    long j2 = j / 1000000;
                    if (c58894Tea.A00 == -1) {
                        c58894Tea.A00 = j2;
                        c58894Tea.A01 = j2;
                    } else {
                        long j3 = j2 - c58894Tea.A01;
                        c58894Tea.A01 = j2;
                        int i2 = (int) j3;
                        U83 u83 = c58894Tea.A04.A02;
                        if (u83 == null) {
                            C24750yX.A0F(u83);
                        }
                        u83.C6y(i2);
                    }
                    Choreographer choreographer3 = c58894Tea.A03;
                    Choreographer.FrameCallback frameCallback = c58894Tea.A02;
                    if (frameCallback != null) {
                        choreographer3.postFrameCallback(frameCallback);
                        return;
                    }
                } else {
                    Choreographer choreographer4 = c58894Tea.A03;
                    Choreographer.FrameCallback frameCallback2 = c58894Tea.A02;
                    if (frameCallback2 != null) {
                        choreographer4.removeFrameCallback(frameCallback2);
                        return;
                    }
                }
                C24750yX.A0O("frameCallback");
                throw C0RU.createAndThrow();
            case 3:
                S25 s25 = (S25) this.A00;
                if (!s25.A02) {
                    choreographer2 = s25.A03;
                    choreographer2.removeFrameCallback(this);
                    return;
                }
                if (s25.A00 == -1) {
                    s25.A00 = j;
                    s25.A01 = j;
                } else {
                    long j4 = j - s25.A01;
                    s25.A01 = j;
                    s25.A04.C6z(j4);
                }
                choreographer = s25.A03;
                choreographer.postFrameCallback(this);
                return;
            case 4:
                C58896Tec c58896Tec = (C58896Tec) this.A00;
                if (!c58896Tec.A02) {
                    choreographer2 = c58896Tec.A03;
                    choreographer2.removeFrameCallback(this);
                    return;
                }
                if (c58896Tec.A00 == -1) {
                    c58896Tec.A00 = j;
                    c58896Tec.A01 = j;
                } else {
                    long j5 = j - c58896Tec.A01;
                    c58896Tec.A01 = j;
                    c58896Tec.A04.C6z(j5);
                }
                choreographer = c58896Tec.A03;
                choreographer.postFrameCallback(this);
                return;
            case 5:
                C59140Tj4 c59140Tj4 = (C59140Tj4) this.A00;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (0 < timeUnit.toNanos(1L)) {
                    iArr = c59140Tj4.A01;
                    i = 0;
                } else {
                    if (0 < timeUnit.toNanos(3L)) {
                        AbstractC56224RyX.A1N(c59140Tj4.A01, 1);
                        return;
                    }
                    if (0 < timeUnit.toNanos(6L)) {
                        iArr = c59140Tj4.A01;
                        i = 2;
                    } else {
                        long nanos = timeUnit.toNanos(16L);
                        iArr = c59140Tj4.A01;
                        i = 4;
                        if (0 < nanos) {
                            i = 3;
                        }
                    }
                }
                AbstractC56224RyX.A1N(iArr, i);
                return;
            default:
                HYI hyi = (HYI) this.A00;
                ((Handler) hyi.A05.getValue()).postAtFrontOfQueue(hyi.A03);
                return;
        }
    }
}
