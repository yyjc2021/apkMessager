package p000X;

import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.litho.LithoView;

/* renamed from: X.2Rl, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Rl extends LithoView {
    public C51842Rk A00;
    public int A01;
    public final C51832Rj A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2Rl(C51832Rj c51832Rj, C41681s6 c41681s6) {
        super(c41681s6, (AttributeSet) null);
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c51832Rj, 2);
        this.A02 = c51832Rj;
    }

    @Override // com.facebook.litho.ComponentHost, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1090699340);
        C24750yX.A0G(motionEvent, 0);
        this.A01++;
        try {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            this.A01--;
            C0DX.A0B(1147859051, iA05);
            return zOnTouchEvent;
        } catch (Throwable th) {
            this.A01--;
            C0DX.A0B(-818557579, iA05);
            throw th;
        }
    }

    @Override // android.view.View
    public boolean post(final Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        if (this.A01 > 0) {
            final C51832Rj c51832Rj = this.A02;
            if (c51832Rj.A00 != null && C24750yX.areEqual(AnonymousClass001.A0Y(runnable), "android.view.View$PerformClick")) {
                return super.post(new Runnable(c51832Rj, this, runnable) { // from class: X.3Zc
                    public static final String __redex_internal_original_name = "TouchLoggingLithoView$AsyncContinuityRunnableWrapper";
                    public final C51842Rk A00;
                    public final C51832Rj A01;
                    public final Runnable A02;
                    public final /* synthetic */ C2Rl A03;

                    {
                        this.A03 = this;
                        this.A01 = c51832Rj;
                        this.A02 = runnable;
                        C51842Rk c51842Rk = this.A00;
                        c51842Rk = c51842Rk == null ? new C51842Rk() : c51842Rk;
                        C51842Rk c51842Rk2 = c51832Rj.A03;
                        c51842Rk.A00 = c51842Rk2.A00;
                        c51842Rk.A01 = c51842Rk2.A01;
                        c51842Rk.A03 = c51842Rk2.A03;
                        c51842Rk.A02 = c51842Rk2.A02;
                        C51842Rk c51842Rk3 = c51842Rk.A04;
                        c51842Rk3 = c51842Rk3 == null ? new C51842Rk() : c51842Rk3;
                        c51842Rk.A04 = c51842Rk3;
                        C51842Rk c51842Rk4 = c51842Rk2.A04;
                        c51842Rk3.A00 = c51842Rk4.A00;
                        c51842Rk3.A01 = c51842Rk4.A01;
                        c51842Rk3.A03 = c51842Rk4.A03;
                        c51842Rk3.A02 = c51842Rk4.A02;
                        this.A00 = c51842Rk;
                        this.A00 = null;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C51832Rj c51832Rj2 = this.A01;
                        C51842Rk c51842Rk = this.A00;
                        c51832Rj2.A01 = c51842Rk;
                        try {
                            this.A02.run();
                        } finally {
                            c51832Rj2.A01 = null;
                            this.A03.A00 = c51842Rk;
                        }
                    }
                });
            }
        }
        return super.post(runnable);
    }
}
