package com.facebook.gif;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC90794Lp;
import p000X.C0ID;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C39076Ifn;
import p000X.ECH;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC76143eZ;
import p000X.K5I;

/* loaded from: classes8.dex */
public class AnimatedImagePlayButtonView extends CustomFrameLayout {
    public Animator A00;
    public Animator A01;
    public ImageView A02;
    public ImageView A03;
    public ImageView A04;
    public AbstractC90794Lp A05;
    public InterfaceC76143eZ A06;
    public C0M4 A07;
    public Integer A08;
    public InterfaceC17960lN A09;
    public Integer A0A;

    public AnimatedImagePlayButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A01();
    }

    private ObjectAnimator A00() {
        ImageView imageView = this.A03;
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 360.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", fArrA1Y);
        objectAnimatorOfFloat.setDuration(2500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        AbstractC36437HSs.A1B(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    private void A01() {
        this.A07 = C271818c.A00(114840);
        this.A09 = ECH.A09();
        this.A05 = (AbstractC90794Lp) C272118f.A01(98397);
        A0T(C01932._name_removed__res_0x7f1e0270);
        this.A04 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b0962);
        this.A03 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b0961);
        this.A02 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b0960);
        ObjectAnimator objectAnimatorA00 = A00();
        this.A01 = objectAnimatorA00;
        objectAnimatorA00.addListener(new C39076Ifn(this, 1));
        if (this.A05.A0U()) {
            InterfaceC76143eZ k5i = this.A06;
            if (k5i == null) {
                k5i = new K5I(this, 0);
                this.A06 = k5i;
            }
            this.A05.A0K(k5i);
        }
    }

    public void A0U(Integer num) {
        Animator animator;
        if (num != this.A0A) {
            if (this.A05.A0R()) {
                this.A08 = num;
                setVisibility(8);
                return;
            }
            this.A0A = num;
            setVisibility(num != C0RG.A0N ? 0 : 8);
            this.A01.cancel();
            Animator animator2 = this.A00;
            if (animator2 != null) {
                animator2.cancel();
                this.A00 = null;
            }
            ImageView imageView = this.A03;
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
            imageView.setAlpha(1.0f);
            ImageView imageView2 = this.A04;
            imageView2.setScaleX(1.0f);
            imageView2.setScaleY(1.0f);
            imageView2.setAlpha(1.0f);
            ImageView imageView3 = this.A02;
            imageView3.setScaleX(1.0f);
            imageView3.setScaleY(1.0f);
            imageView3.setAlpha(1.0f);
            this.A03.setRotation(0.0f);
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                animator = this.A01;
            } else {
                if (iIntValue != 2) {
                    return;
                }
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                animatorSetA0Q.playTogether(ObjectAnimator.ofFloat(this.A02, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.A03, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.A04, "alpha", 1.0f, 0.0f));
                AbstractC36437HSs.A1B(animatorSetA0Q);
                AnimatorSet animatorSetA0Q2 = AbstractC36435HSq.A0Q();
                animatorSetA0Q2.playTogether(ObjectAnimator.ofFloat(this.A02, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.A02, "scaleY", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.A03, "scaleX", 1.1f, 0.0f), ObjectAnimator.ofFloat(this.A03, "scaleY", 1.1f, 0.0f), ObjectAnimator.ofFloat(this.A04, "scaleX", 1.5f, 0.0f), ObjectAnimator.ofFloat(this.A04, "scaleY", 1.5f, 0.0f));
                AbstractC36437HSs.A19(animatorSetA0Q2);
                AnimatorSet animatorSetA0Q3 = AbstractC36435HSq.A0Q();
                animatorSetA0Q3.setDuration(600L);
                animatorSetA0Q3.playTogether(animatorSetA0Q, animatorSetA0Q2, A00());
                animatorSetA0Q3.addListener(new C39076Ifn(this, 2));
                this.A00 = animatorSetA0Q3;
                animator = animatorSetA0Q3;
            }
            C0ID.A00(animator);
        }
    }

    public AnimatedImagePlayButtonView(Context context) {
        super(context);
        A01();
    }

    public AnimatedImagePlayButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A01();
    }
}
