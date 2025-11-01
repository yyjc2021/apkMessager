package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.util.Property;
import android.view.View;
import com.facebook.orca.R;

/* loaded from: classes11.dex */
public final class S2I extends AnimatorListenerAdapter {
    public Matrix A00;
    public Matrix A01;
    public View A02;
    public TDB A03;
    public C57326SlP A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.A07 = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.A07) {
            if (this.A05 && this.A06) {
                Matrix matrix = this.A00;
                Matrix matrix2 = this.A01;
                matrix2.set(matrix);
                View view = this.A02;
                view.setTag(R.id._name_removed__res_0x7f0b1786, matrix2);
                this.A04.A00(view);
            } else {
                View view2 = this.A02;
                view2.setTag(R.id._name_removed__res_0x7f0b1786, null);
                view2.setTag(R.id._name_removed__res_0x7f0b1096, null);
            }
        }
        View view3 = this.A02;
        T9E.A02.A01(null, view3);
        this.A04.A00(view3);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        Matrix matrix = this.A03.A02;
        Matrix matrix2 = this.A01;
        matrix2.set(matrix);
        View view = this.A02;
        view.setTag(R.id._name_removed__res_0x7f0b1786, matrix2);
        this.A04.A00(view);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        View view = this.A02;
        Property property = S8n.A01;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setTranslationZ(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setRotation(0.0f);
    }
}
