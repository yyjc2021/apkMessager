package p000X;

import android.view.Choreographer;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Twg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59745Twg implements Runnable, Choreographer.FrameCallback, U7R, InterfaceC60163UBt, View.OnAttachStateChangeListener {
    public static long A07 = 0;
    public static final String __redex_internal_original_name = "AndroidPrefetchScheduler";
    public Choreographer A00;
    public View A01;
    public TZT A02;
    public PriorityQueue A03;
    public boolean A04;
    public long A05;
    public boolean A06;

    private final boolean A00() {
        TZT tzt = this.A02;
        long jAAh = tzt.AAh();
        AbstractC57431SnA.A00("compose:lazy:prefetch:available_time_nanos", jAAh);
        boolean z = true;
        if (jAAh > 0) {
            PriorityQueue priorityQueue = this.A03;
            Object objPeek = priorityQueue.peek();
            C24750yX.A0F(objPeek);
            if (!((C57120Sen) objPeek).A01.ASZ(tzt)) {
                priorityQueue.poll();
                z = false;
            }
            tzt.A01 = false;
        }
        return z;
    }

    @Override // p000X.U7R
    /* renamed from: Ctz, reason: merged with bridge method [inline-methods] */
    public void Cu2(U7P u7p) {
        PriorityQueue priorityQueue = this.A03;
        C57120Sen c57120Sen = new C57120Sen();
        c57120Sen.A00 = 1;
        c57120Sen.A01 = u7p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        priorityQueue.add(c57120Sen);
        if (this.A04) {
            return;
        }
        this.A04 = true;
        this.A01.post(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.A06) {
            this.A05 = j;
            this.A01.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.A06 = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.A06 = false;
        this.A01.removeCallbacks(this);
        this.A00.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PriorityQueue priorityQueue = this.A03;
        if (!priorityQueue.isEmpty() && this.A04 && this.A06) {
            View view = this.A01;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                TZT tzt = this.A02;
                long jNanoTime = System.nanoTime();
                long j = A07;
                tzt.A01 = C18O.A1T((jNanoTime > ((2 * j) + nanos) ? 1 : (jNanoTime == ((2 * j) + nanos) ? 0 : -1)));
                tzt.A00 = Math.max(this.A05, nanos) + j;
                boolean zA00 = false;
                while (true) {
                    if (!priorityQueue.isEmpty()) {
                        if (zA00) {
                            break;
                        }
                        if (tzt.A01) {
                            C0T6.A01("compose:lazy:prefetch:idle_frame", -1587700851);
                            try {
                                zA00 = A00();
                                C0T6.A00(-2020900708);
                            } catch (Throwable th) {
                                C0T6.A00(-181270354);
                                throw th;
                            }
                        } else {
                            zA00 = A00();
                        }
                    } else if (!zA00) {
                        this.A04 = false;
                    }
                }
                this.A00.postFrameCallback(this);
                AbstractC57431SnA.A00("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.A04 = false;
    }
}
