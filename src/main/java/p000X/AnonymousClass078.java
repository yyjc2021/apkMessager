package p000X;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.ComponentActivity;

/* renamed from: X.078, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass078 implements Runnable, C0ML, ViewTreeObserver.OnDrawListener {
    public static final String __redex_internal_original_name = "ComponentActivity$ReportFullyDrawnExecutorImpl";
    public Runnable A00;
    public boolean A01;
    public final long A02 = SystemClock.uptimeMillis() + 10000;
    public final /* synthetic */ ComponentActivity A03;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        this.A00 = runnable;
        View decorView = this.A03.getWindow().getDecorView();
        C24750yX.A0C(decorView);
        if (!this.A01) {
            decorView.postOnAnimation(new Runnable() { // from class: X.0RK
                public static final String __redex_internal_original_name = "ComponentActivity$ReportFullyDrawnExecutorImpl$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass078 anonymousClass078 = this.A00;
                    Runnable runnable2 = anonymousClass078.A00;
                    if (runnable2 != null) {
                        runnable2.run();
                        anonymousClass078.A00 = null;
                    }
                }
            });
        } else if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    public AnonymousClass078(ComponentActivity componentActivity) {
        this.A03 = componentActivity;
    }

    @Override // p000X.C0ML
    public void A3y() {
        ComponentActivity componentActivity = this.A03;
        componentActivity.getWindow().getDecorView().removeCallbacks(this);
        componentActivity.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }

    @Override // p000X.C0ML
    public void DKO(View view) {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        ComponentActivity componentActivity;
        Runnable runnable = this.A00;
        if (runnable != null) {
            runnable.run();
            this.A00 = null;
            componentActivity = this.A03;
            if (!componentActivity.A0B().A01()) {
                return;
            } else {
                this.A01 = false;
            }
        } else {
            if (SystemClock.uptimeMillis() <= this.A02) {
                return;
            }
            this.A01 = false;
            componentActivity = this.A03;
        }
        componentActivity.getWindow().getDecorView().post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A03.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
