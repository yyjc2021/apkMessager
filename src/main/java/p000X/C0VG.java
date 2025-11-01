package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: X.0VG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0VG {
    public final WeakReference A00;

    public static View A00(C0VG c0vg) {
        return (View) c0vg.A00.get();
    }

    public C0VG(View view) {
        this.A00 = new WeakReference(view);
    }

    public void A01() {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().cancel();
        }
    }

    public void A02() {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().start();
        }
    }

    public void A03(float f) {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().alpha(f);
        }
    }

    public void A04(float f) {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().translationY(f);
        }
    }

    public void A05(long j) {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().setDuration(j);
        }
    }

    public void A06(long j) {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().setStartDelay(j);
        }
    }

    public void A07(Interpolator interpolator) {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().setInterpolator(interpolator);
        }
    }

    public void A08(C0VH c0vh) {
        View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().setListener(c0vh != null ? new C17M(0, viewA00, this, c0vh) : null);
        }
    }

    public void A09(final C0VJ c0vj) {
        final View viewA00 = A00(this);
        if (viewA00 != null) {
            viewA00.animate().setUpdateListener(c0vj != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: X.0VF
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c0vj.BpF();
                }
            } : null);
        }
    }
}
