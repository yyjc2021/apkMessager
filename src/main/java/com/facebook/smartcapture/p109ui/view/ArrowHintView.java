package com.facebook.smartcapture.p109ui.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import java.util.Arrays;
import p000X.AbstractC165627oS;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41984JtF;
import p000X.C0ID;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C40780JRz;
import p000X.EnumC39886IwV;

/* loaded from: classes8.dex */
public final class ArrowHintView extends FrameLayout {
    public static final Interpolator A07 = new AccelerateDecelerateInterpolator();
    public Paint A00;
    public ImageView A01;
    public ImageView A02;
    public C40780JRz A03;
    public final Paint A04;
    public final Paint A05;
    public final Paint A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrowHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A04 = paintA0V;
        this.A05 = AbstractC36435HSq.A0V(1);
        this.A00 = paintA0V;
        this.A06 = AbstractC36435HSq.A0V(1);
        A00(context);
    }

    private final void A00(Context context) {
        setWillNotDraw(false);
        setClipToPadding(false);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0075, (ViewGroup) this, true);
        this.A01 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bf3);
        ImageView imageViewA0Q = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bfd);
        this.A02 = imageViewA0Q;
        String str = "checkView";
        if (imageViewA0Q != null) {
            imageViewA0Q.setVisibility(8);
            ImageView imageView = this.A01;
            if (imageView == null) {
                str = "arrow";
            } else {
                imageView.setColorFilter(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040bdd));
                ImageView imageView2 = this.A02;
                if (imageView2 != null) {
                    imageView2.setColorFilter(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040bde));
                    Paint paint = this.A06;
                    AbstractC36435HSq.A1R(paint);
                    this.A04.setColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040bdb));
                    this.A05.setColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040bdc));
                    paint.setStrokeWidth(AbstractC41984JtF.A00(context, R.attr._name_removed__res_0x7f040bd4));
                    AbstractC36435HSq.A1Q(paint);
                    paint.setColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040bd5));
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(EnumC39886IwV enumC39886IwV) throws Resources.NotFoundException {
        int i;
        ImageView imageView;
        ImageView imageView2;
        Property property;
        float[] fArr;
        ImageView imageView3 = this.A01;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
            int iOrdinal = enumC39886IwV.ordinal();
            if (iOrdinal == 0) {
                ImageView imageView4 = this.A01;
                if (imageView4 != null) {
                    imageView4.setRotation(0.0f);
                    i = 19;
                    imageView = this.A01;
                    if (imageView != null) {
                    }
                }
            } else if (iOrdinal == 1) {
                ImageView imageView5 = this.A01;
                if (imageView5 != null) {
                    imageView5.setRotation(90.0f);
                    i = 49;
                    imageView = this.A01;
                    if (imageView != null) {
                    }
                }
            } else if (iOrdinal == 2) {
                ImageView imageView6 = this.A01;
                if (imageView6 != null) {
                    imageView6.setRotation(180.0f);
                    i = 21;
                    imageView = this.A01;
                    if (imageView != null) {
                    }
                }
            } else {
                if (iOrdinal != 3) {
                    throw C18N.A16();
                }
                ImageView imageView7 = this.A01;
                if (imageView7 != null) {
                    imageView7.setRotation(270.0f);
                    i = 81;
                    imageView = this.A01;
                    if (imageView != null) {
                        AbstractC165627oS.A0J(imageView).gravity = i;
                        ImageView imageView8 = this.A01;
                        if (imageView8 != null) {
                            imageView8.requestLayout();
                            C40780JRz c40780JRz = this.A03;
                            if (c40780JRz != null) {
                                c40780JRz.A00 = true;
                                c40780JRz.A01.cancel();
                                ImageView imageView9 = this.A01;
                                if (imageView9 != null) {
                                    imageView9.setRotationX(0.0f);
                                    imageView9.setRotationY(0.0f);
                                    imageView9.setTranslationX(0.0f);
                                    imageView9.setTranslationY(0.0f);
                                    this.A03 = null;
                                    imageView2 = this.A01;
                                    if (imageView2 != null) {
                                        float dimension = AbstractC36437HSs.A0S(imageView2).getDimension(C01882._name_removed__res_0x7f190004);
                                        C40780JRz c40780JRz2 = new C40780JRz();
                                        AnimatorSet animatorSet = c40780JRz2.A01;
                                        animatorSet.setStartDelay(300L);
                                        animatorSet.setDuration(1200L);
                                        animatorSet.setInterpolator(A07);
                                        ImageView imageView10 = this.A01;
                                        if (imageView10 != null) {
                                            if (iOrdinal == 0) {
                                                property = View.TRANSLATION_X;
                                            } else {
                                                if (iOrdinal != 1) {
                                                    property = iOrdinal != 2 ? View.TRANSLATION_Y : View.TRANSLATION_X;
                                                    fArr = new float[]{0.0f, 0.0f, 0.0f};
                                                    fArr[1] = dimension;
                                                    fArr[2] = 0.0f;
                                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView10, (Property<ImageView, Float>) property, fArr);
                                                    C24750yX.A0F(objectAnimatorOfFloat);
                                                    animatorSet.playTogether((Animator[]) Arrays.copyOf(new Animator[]{objectAnimatorOfFloat}, 1));
                                                    this.A03 = c40780JRz2;
                                                    C0ID.A00(animatorSet);
                                                    return;
                                                }
                                                property = View.TRANSLATION_Y;
                                            }
                                            fArr = new float[]{0.0f, 0.0f, 0.0f};
                                            dimension = -dimension;
                                            fArr[1] = dimension;
                                            fArr[2] = 0.0f;
                                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView10, (Property<ImageView, Float>) property, fArr);
                                            C24750yX.A0F(objectAnimatorOfFloat2);
                                            animatorSet.playTogether((Animator[]) Arrays.copyOf(new Animator[]{objectAnimatorOfFloat2}, 1));
                                            this.A03 = c40780JRz2;
                                            C0ID.A00(animatorSet);
                                            return;
                                        }
                                    }
                                }
                            } else {
                                this.A03 = null;
                                imageView2 = this.A01;
                                if (imageView2 != null) {
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O("arrow");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fA04 = AbstractC36435HSq.A04(this) / 2.0f;
        float fA02 = AbstractC36436HSr.A02(this);
        float fA0C = AbstractC36438HSt.A0C(this) / 2.0f;
        Paint paint = this.A06;
        canvas.drawCircle(fA04, fA02, fA0C - (paint.getStrokeWidth() / 2.0f), this.A00);
        canvas.drawCircle(fA04, fA02, fA0C - (paint.getStrokeWidth() / 2.0f), paint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrowHintView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A04 = paintA0V;
        this.A05 = AbstractC36435HSq.A0V(1);
        this.A00 = paintA0V;
        this.A06 = AbstractC36435HSq.A0V(1);
        A00(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrowHintView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C24750yX.A0G(context, 1);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A04 = paintA0V;
        this.A05 = AbstractC36435HSq.A0V(1);
        this.A00 = paintA0V;
        this.A06 = AbstractC36435HSq.A0V(1);
        A00(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrowHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A04 = paintA0V;
        this.A05 = AbstractC36435HSq.A0V(1);
        this.A00 = paintA0V;
        this.A06 = AbstractC36435HSq.A0V(1);
        A00(context);
    }
}
