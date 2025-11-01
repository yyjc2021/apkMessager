package com.facebook.smartcapture.p109ui.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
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
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41984JtF;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C36896Hf6;
import p000X.C40780JRz;
import p000X.EnumC39886IwV;
import p000X.RunnableC42970KSw;

/* loaded from: classes8.dex */
public final class FaceDirectionHintView extends FrameLayout {
    public static final Interpolator A08 = new AccelerateDecelerateInterpolator();
    public ImageView A00;
    public ImageView A01;
    public ImageView A02;
    public ImageView A03;
    public C40780JRz A04;
    public int A05;
    public int A06;
    public final Handler A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceDirectionHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A07 = AnonymousClass001.A09();
        A00(context, attributeSet);
    }

    private final void A00(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A0p);
            this.A06 = typedArrayA0H.getColor(1, AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b96));
            this.A05 = typedArrayA0H.getColor(0, AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b7f));
            typedArrayA0H.recycle();
        } else {
            this.A06 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b96);
            this.A05 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b7f);
        }
        setClipToPadding(false);
        int iA0J = AbstractC36435HSq.A0J(AbstractC36437HSs.A0S(this), 2132344837);
        setPadding(iA0J, iA0J, iA0J, iA0J);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e01e9, (ViewGroup) this, true);
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b0bf7);
        this.A00 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bf3);
        this.A02 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bfe);
        this.A03 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bff);
        ImageView imageViewA0Q = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bfd);
        this.A01 = imageViewA0Q;
        String str = "checkView";
        if (imageViewA0Q != null) {
            imageViewA0Q.setVisibility(8);
            int i = this.A05;
            GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
            gradientDrawableA09.setColor(i);
            imageView.setBackground(gradientDrawableA09);
            ImageView imageView2 = this.A00;
            if (imageView2 == null) {
                str = "arrow";
            } else {
                imageView2.setColorFilter(this.A06);
                imageView.setColorFilter(this.A06);
                ImageView imageView3 = this.A02;
                if (imageView3 == null) {
                    str = "faceEyesView";
                } else {
                    imageView3.setColorFilter(this.A06);
                    ImageView imageView4 = this.A03;
                    if (imageView4 == null) {
                        str = "faceNoseView";
                    } else {
                        imageView4.setColorFilter(this.A06);
                        ImageView imageView5 = this.A01;
                        if (imageView5 != null) {
                            imageView5.setColorFilter(this.A06);
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(View view, List list) {
        AbstractC36440HSv.A0w(View.SCALE_X, view, list, new float[]{0.3f, 1.0f});
        AbstractC36440HSv.A0w(View.SCALE_Y, view, list, new float[]{0.3f, 1.0f});
        AbstractC36440HSv.A0w(View.ALPHA, view, list, new float[]{0.0f, 1.0f});
    }

    public static final void A02(View view, List list) {
        AbstractC36440HSv.A0w(View.SCALE_X, view, list, new float[]{1.0f, 0.3f});
        AbstractC36440HSv.A0w(View.SCALE_Y, view, list, new float[]{1.0f, 0.3f});
        AbstractC36440HSv.A0w(View.ALPHA, view, list, new float[]{1.0f, 0.0f});
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(EnumC39886IwV enumC39886IwV, FaceDirectionHintView faceDirectionHintView) throws Resources.NotFoundException {
        int i;
        ImageView imageView;
        ImageView imageView2;
        String str;
        String str2 = "arrow";
        ImageView imageView3 = faceDirectionHintView.A00;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
            int iOrdinal = enumC39886IwV.ordinal();
            ImageView imageView4 = faceDirectionHintView.A00;
            if (iOrdinal != 0) {
                if (imageView4 != null) {
                    imageView4.setRotation(180.0f);
                    i = 21;
                    imageView = faceDirectionHintView.A00;
                    if (imageView == null) {
                        AbstractC165627oS.A0J(imageView).gravity = i;
                        ImageView imageView5 = faceDirectionHintView.A00;
                        if (imageView5 != null) {
                            imageView5.requestLayout();
                            C40780JRz c40780JRz = faceDirectionHintView.A04;
                            if (c40780JRz != null) {
                                c40780JRz.A00 = true;
                                c40780JRz.A01.cancel();
                                ImageView imageView6 = faceDirectionHintView.A00;
                                if (imageView6 != null) {
                                    imageView6.setRotationX(0.0f);
                                    imageView6.setRotationY(0.0f);
                                    imageView6.setTranslationX(0.0f);
                                    imageView6.setTranslationY(0.0f);
                                    ImageView imageView7 = faceDirectionHintView.A02;
                                    if (imageView7 == null) {
                                        str2 = "faceEyesView";
                                    } else {
                                        imageView7.setRotationX(0.0f);
                                        imageView7.setRotationY(0.0f);
                                        imageView7.setTranslationX(0.0f);
                                        imageView7.setTranslationY(0.0f);
                                        ImageView imageView8 = faceDirectionHintView.A03;
                                        if (imageView8 == null) {
                                            str2 = "faceNoseView";
                                        } else {
                                            imageView8.setRotationX(0.0f);
                                            imageView8.setRotationY(0.0f);
                                            imageView8.setTranslationX(0.0f);
                                            imageView8.setTranslationY(0.0f);
                                            faceDirectionHintView.A04 = null;
                                            imageView2 = faceDirectionHintView.A00;
                                            if (imageView2 == null) {
                                                float dimension = AbstractC36437HSs.A0S(imageView2).getDimension(2132344837);
                                                ImageView imageView9 = faceDirectionHintView.A00;
                                                if (imageView9 != null) {
                                                    float dimension2 = AbstractC36437HSs.A0S(imageView9).getDimension(2132344911);
                                                    C40780JRz c40780JRz2 = new C40780JRz();
                                                    AnimatorSet animatorSet = c40780JRz2.A01;
                                                    animatorSet.setStartDelay(300L);
                                                    animatorSet.setDuration(1200L);
                                                    animatorSet.setInterpolator(A08);
                                                    ImageView imageView10 = faceDirectionHintView.A02;
                                                    if (imageView10 == null) {
                                                        str = "faceEyesView";
                                                    } else {
                                                        Property property = View.ROTATION_Y;
                                                        float[] fArr = new float[3];
                                                        fArr[0] = 0.0f;
                                                        fArr[1] = iOrdinal == 0 ? -30.0f : 30.0f;
                                                        fArr[2] = 0.0f;
                                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView10, (Property<ImageView, Float>) property, fArr);
                                                        C24750yX.A0C(objectAnimatorOfFloat);
                                                        ImageView imageView11 = faceDirectionHintView.A03;
                                                        str = "faceNoseView";
                                                        if (imageView11 != null) {
                                                            float[] fArr2 = new float[3];
                                                            fArr2[0] = 0.0f;
                                                            fArr2[1] = iOrdinal == 0 ? -35.0f : 35.0f;
                                                            fArr2[2] = 0.0f;
                                                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView11, (Property<ImageView, Float>) property, fArr2);
                                                            C24750yX.A0C(objectAnimatorOfFloat2);
                                                            ImageView imageView12 = faceDirectionHintView.A03;
                                                            if (imageView12 != null) {
                                                                Property property2 = View.TRANSLATION_X;
                                                                float[] fArr3 = new float[3];
                                                                fArr3[0] = 0.0f;
                                                                if (iOrdinal == 0) {
                                                                    dimension2 = -dimension2;
                                                                }
                                                                fArr3[1] = dimension2;
                                                                fArr3[2] = 0.0f;
                                                                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView12, (Property<ImageView, Float>) property2, fArr3);
                                                                C24750yX.A0C(objectAnimatorOfFloat3);
                                                                ImageView imageView13 = faceDirectionHintView.A00;
                                                                if (imageView13 != null) {
                                                                    float[] fArr4 = new float[3];
                                                                    fArr4[0] = 0.0f;
                                                                    if (iOrdinal == 0) {
                                                                        dimension = -dimension;
                                                                    }
                                                                    fArr4[1] = dimension;
                                                                    fArr4[2] = 0.0f;
                                                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView13, (Property<ImageView, Float>) property2, fArr4);
                                                                    C24750yX.A0C(objectAnimatorOfFloat4);
                                                                    animatorSet.playTogether((Animator[]) Arrays.copyOf(new Animator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4}, 4));
                                                                    faceDirectionHintView.A04 = c40780JRz2;
                                                                    C0ID.A00(animatorSet);
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    C24750yX.A0O(str);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                faceDirectionHintView.A04 = null;
                                imageView2 = faceDirectionHintView.A00;
                                if (imageView2 == null) {
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
            } else {
                if (imageView4 != null) {
                    imageView4.setRotation(0.0f);
                    i = 19;
                    imageView = faceDirectionHintView.A00;
                    if (imageView == null) {
                    }
                }
                C24750yX.A0O(str2);
            }
        } else {
            C24750yX.A0O(str2);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00e2 A[PHI: r11
      0x00e2: PHI (r11v1 java.lang.String) = 
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v2 java.lang.String)
      (r11v2 java.lang.String)
      (r11v3 java.lang.String)
      (r11v3 java.lang.String)
      (r11v4 java.lang.String)
      (r11v4 java.lang.String)
     binds: [B:41:0x0006, B:43:0x000d, B:45:0x0019, B:47:0x0020, B:49:0x002a, B:51:0x0031, B:53:0x0048, B:61:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(Runnable runnable) {
        ImageView imageView = this.A02;
        String str = "faceEyesView";
        if (imageView != null) {
            imageView.setVisibility(0);
            ImageView imageView2 = this.A02;
            if (imageView2 != null) {
                imageView2.setAlpha(1.0f);
                ImageView imageView3 = this.A03;
                str = "faceNoseView";
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                    ImageView imageView4 = this.A03;
                    if (imageView4 != null) {
                        imageView4.setAlpha(1.0f);
                        ImageView imageView5 = this.A01;
                        str = "checkView";
                        if (imageView5 != null) {
                            imageView5.setVisibility(0);
                            ImageView imageView6 = this.A01;
                            if (imageView6 != null) {
                                imageView6.setAlpha(0.0f);
                                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                                AbstractC36437HSs.A1A(animatorSetA0Q);
                                animatorSetA0Q.setDuration(250L);
                                ImageView imageView7 = this.A00;
                                str = "arrow";
                                if (imageView7 != null) {
                                    Property property = View.ALPHA;
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView7, (Property<ImageView, Float>) property, 0.0f);
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    ImageView imageView8 = this.A01;
                                    if (imageView8 != null) {
                                        A01(imageView8, arrayListA0t);
                                        ImageView imageView9 = this.A02;
                                        if (imageView9 != null) {
                                            A02(imageView9, arrayListA0t);
                                            ImageView imageView10 = this.A03;
                                            if (imageView10 != null) {
                                                A02(imageView10, arrayListA0t);
                                                AnimatorSet animatorSetA0Q2 = AbstractC36435HSq.A0Q();
                                                animatorSetA0Q2.playTogether(arrayListA0t);
                                                AbstractC36436HSr.A0v(objectAnimatorOfFloat, animatorSetA0Q2, animatorSetA0Q);
                                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                                valueAnimatorOfFloat.setDuration(800L);
                                                C36896Hf6.A00(valueAnimatorOfFloat, runnable, 24);
                                                AnimatorSet animatorSetA0Q3 = AbstractC36435HSq.A0Q();
                                                AbstractC36437HSs.A1A(animatorSetA0Q3);
                                                animatorSetA0Q3.setDuration(250L);
                                                ImageView imageView11 = this.A00;
                                                if (imageView11 != null) {
                                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView11, (Property<ImageView, Float>) property, 1.0f);
                                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                    ImageView imageView12 = this.A01;
                                                    if (imageView12 != null) {
                                                        A02(imageView12, arrayListA0t2);
                                                        ImageView imageView13 = this.A02;
                                                        if (imageView13 != null) {
                                                            A01(imageView13, arrayListA0t2);
                                                            ImageView imageView14 = this.A03;
                                                            if (imageView14 != null) {
                                                                A01(imageView14, arrayListA0t2);
                                                                AnimatorSet animatorSetA0Q4 = AbstractC36435HSq.A0Q();
                                                                animatorSetA0Q4.playTogether(arrayListA0t2);
                                                                AbstractC36436HSr.A0v(objectAnimatorOfFloat2, animatorSetA0Q4, animatorSetA0Q3);
                                                                C36896Hf6.A00(animatorSetA0Q3, this, 25);
                                                                AnimatorSet animatorSetA0Q5 = AbstractC36435HSq.A0Q();
                                                                animatorSetA0Q5.playSequentially(animatorSetA0Q, valueAnimatorOfFloat, animatorSetA0Q3);
                                                                C0ID.A00(animatorSetA0Q5);
                                                                return;
                                                            }
                                                        }
                                                        C24750yX.A0O("faceEyesView");
                                                    }
                                                    C24750yX.A0O("checkView");
                                                }
                                                C24750yX.A0O(str);
                                            }
                                            C24750yX.A0O("faceNoseView");
                                        } else {
                                            C24750yX.A0O("faceEyesView");
                                        }
                                    } else {
                                        C24750yX.A0O("checkView");
                                    }
                                } else {
                                    C24750yX.A0O(str);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException {
        int iA06 = C0DX.A06(-772570368);
        super.onAttachedToWindow();
        Handler handler = this.A07;
        handler.removeCallbacksAndMessages(null);
        A03(EnumC39886IwV.A03, this);
        handler.postDelayed(new RunnableC42970KSw(this), 4500L);
        C0DX.A0C(-308292248, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2096654657);
        this.A07.removeCallbacksAndMessages(null);
        C40780JRz c40780JRz = this.A04;
        if (c40780JRz != null) {
            c40780JRz.A00 = true;
            c40780JRz.A01.cancel();
        }
        this.A04 = null;
        super.onDetachedFromWindow();
        C0DX.A0C(-1091021775, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceDirectionHintView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A07 = AnonymousClass001.A09();
        A00(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceDirectionHintView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C24750yX.A0G(context, 1);
        this.A07 = AnonymousClass001.A09();
        A00(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceDirectionHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A07 = AnonymousClass001.A09();
        A00(context, attributeSet);
    }
}
