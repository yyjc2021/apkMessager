package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* renamed from: X.HWt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36516HWt extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f2146$t;
    public final int A00;
    public final Object A01;

    public C36516HWt(int i, int i2, Object obj) {
        this.f2146$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Drawable drawableA01;
        switch (this.f2146$t) {
            case 0:
                drawableA01 = ((J4A) this.A01).A02.A01();
                if (drawableA01 == null) {
                    return;
                }
                break;
            case 1:
                ((View) this.A01).setElevation(this.A00);
                return;
            case 2:
                drawableA01 = (Drawable) this.A01;
                break;
            case 3:
                ((View) this.A01).setVisibility(this.A00);
                return;
            case 4:
            case 5:
            default:
                ((AbstractC41920Jrl) this.A01).A08(this.A00);
                return;
            case 6:
                ((C37328Hnn) this.A01).A01 = this.A00;
                return;
        }
        drawableA01.setAlpha(this.A00);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2146$t) {
            case 5:
                AbstractC41920Jrl abstractC41920Jrl = (AbstractC41920Jrl) this.A01;
                Handler handler = AbstractC41920Jrl.A0H;
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) abstractC41920Jrl.A0D;
                snackbarContentLayout.A01.setAlpha(1.0f);
                snackbarContentLayout.A01.animate().alpha(0.0f).setDuration(180L).setStartDelay(0L).start();
                if (snackbarContentLayout.A00.getVisibility() == 0) {
                    snackbarContentLayout.A00.setAlpha(1.0f);
                    snackbarContentLayout.A00.animate().alpha(0.0f).setDuration(180L).setStartDelay(0L).start();
                    break;
                }
                break;
            case 6:
                ((C37328Hnn) this.A01).A01 = this.A00;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C36516HWt(View view, int i, int i2) {
        this.f2146$t = i2;
        this.A01 = view;
        this.A00 = i;
    }
}
