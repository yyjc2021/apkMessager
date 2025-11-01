package com.facebook.p116ui.edittext;

import android.R;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.widget.text.BetterEditTextView;
import java.util.List;
import p000X.AbstractC36437HSs;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C36458HTw;
import p000X.C36896Hf6;
import p000X.C42119Jvm;
import p000X.C42131JyC;
import p000X.C43511vg;
import p000X.K0K;

/* loaded from: classes8.dex */
public final class AnimatedHintsTextLayout extends FrameLayout {
    public static int A0E;
    public float A00;
    public float A01;
    public int A02;
    public long A03;
    public ValueAnimator A04;
    public ValueAnimator A05;
    public ValueAnimator A06;
    public TextView A07;
    public TextView A08;
    public BetterEditTextView A09;
    public boolean A0A;
    public final AnimatorListenerAdapter A0B;
    public final Handler A0C;
    public final List A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedHintsTextLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A03 = 3000L;
        this.A0D = AnonymousClass001.A0t();
        this.A0A = true;
        this.A0C = new Handler(Looper.getMainLooper(), new C42119Jvm(this, 2));
        this.A0B = new C36896Hf6((Object) this, 27);
        A01(context);
    }

    public static final BetterEditTextView A00(AnimatedHintsTextLayout animatedHintsTextLayout) {
        BetterEditTextView betterEditTextView = animatedHintsTextLayout.A09;
        if (betterEditTextView != null) {
            return betterEditTextView;
        }
        C24750yX.A0O("editText");
        throw C0RU.createAndThrow();
    }

    private final void A01(Context context) {
        String str;
        TextView textView = new TextView(context);
        this.A07 = textView;
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        this.A08 = textView2;
        textView2.setGravity(17);
        TextView textView3 = this.A07;
        if (textView3 == null) {
            str = "currentHintTextView";
        } else {
            textView3.setVisibility(8);
            TextView textView4 = this.A08;
            if (textView4 != null) {
                textView4.setVisibility(8);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                C36458HTw.A03(valueAnimatorOfFloat, this, 44);
                valueAnimatorOfFloat.addListener(this.A0B);
                valueAnimatorOfFloat.setDuration(300L);
                AbstractC36437HSs.A19(valueAnimatorOfFloat);
                this.A06 = valueAnimatorOfFloat;
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                C36458HTw.A03(valueAnimatorOfFloat2, this, 45);
                valueAnimatorOfFloat2.setDuration(300L);
                valueAnimatorOfFloat2.setInterpolator(new C43511vg());
                this.A04 = valueAnimatorOfFloat2;
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                C36458HTw.A03(valueAnimatorOfFloat3, this, 46);
                valueAnimatorOfFloat3.setDuration(300L);
                valueAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
                this.A05 = valueAnimatorOfFloat3;
                return;
            }
            str = "nextHintTextView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(TextView textView, AnimatedHintsTextLayout animatedHintsTextLayout) {
        textView.setBackgroundResource(R.color.transparent);
        textView.setHintTextColor(A00(animatedHintsTextLayout).getHintTextColors());
        textView.setTextSize(0, A00(animatedHintsTextLayout).getTextSize());
        textView.setCompoundDrawablesRelative(null, null, null, null);
        textView.setPaddingRelative(A00(animatedHintsTextLayout).getCompoundPaddingLeft(), A00(animatedHintsTextLayout).getCompoundPaddingTop(), A00(animatedHintsTextLayout).getCompoundPaddingRight(), A00(animatedHintsTextLayout).getCompoundPaddingBottom());
        textView.setCompoundDrawablePadding(A00(animatedHintsTextLayout).getCompoundDrawablePadding());
        textView.setSingleLine();
        textView.setGravity(A00(animatedHintsTextLayout).getGravity());
        textView.setLineSpacing(A00(animatedHintsTextLayout).getLineSpacingExtra(), A00(animatedHintsTextLayout).getLineSpacingMultiplier());
        textView.setGravity(A00(animatedHintsTextLayout).getGravity());
        textView.setIncludeFontPadding(A00(animatedHintsTextLayout).getIncludeFontPadding());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(AnimatedHintsTextLayout animatedHintsTextLayout) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        animatedHintsTextLayout.A0C.removeMessages(2);
        ValueAnimator valueAnimator3 = animatedHintsTextLayout.A06;
        String str = "translationAnimator";
        if (valueAnimator3 != null) {
            if (valueAnimator3.isRunning()) {
                ValueAnimator valueAnimator4 = animatedHintsTextLayout.A06;
                if (valueAnimator4 != null) {
                    valueAnimator4.end();
                    valueAnimator = animatedHintsTextLayout.A04;
                    str = "fadeInAnimator";
                    if (valueAnimator != null) {
                    }
                }
            } else {
                valueAnimator = animatedHintsTextLayout.A04;
                str = "fadeInAnimator";
                if (valueAnimator != null) {
                    if (valueAnimator.isRunning()) {
                        ValueAnimator valueAnimator5 = animatedHintsTextLayout.A04;
                        if (valueAnimator5 != null) {
                            valueAnimator5.end();
                            valueAnimator2 = animatedHintsTextLayout.A05;
                            str = "fadeOutAnimator";
                            if (valueAnimator2 != null) {
                            }
                        }
                    } else {
                        valueAnimator2 = animatedHintsTextLayout.A05;
                        str = "fadeOutAnimator";
                        if (valueAnimator2 != null) {
                            if (valueAnimator2.isRunning()) {
                                ValueAnimator valueAnimator6 = animatedHintsTextLayout.A05;
                                if (valueAnimator6 != null) {
                                    valueAnimator6.end();
                                }
                            }
                            A0E = animatedHintsTextLayout.A02;
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(AnimatedHintsTextLayout animatedHintsTextLayout) {
        String str;
        int height = A00(animatedHintsTextLayout).getHeight() / 2;
        TextView textView = animatedHintsTextLayout.A07;
        if (textView == null) {
            str = "currentHintTextView";
        } else {
            float f = height;
            textView.setTranslationY(animatedHintsTextLayout.A00 * f);
            TextView textView2 = animatedHintsTextLayout.A08;
            if (textView2 != null) {
                textView2.setTranslationY(animatedHintsTextLayout.A01 * f);
                return;
            }
            str = "nextHintTextView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A05() {
        A03(this);
        this.A00 = 0.0f;
        this.A01 = -1.0f;
        A04(this);
    }

    public final void A06(List list) {
        C24750yX.A0G(list, 0);
        List list2 = this.A0D;
        list2.clear();
        list2.addAll(list);
        this.A02 = A0E;
        Handler handler = this.A0C;
        handler.sendEmptyMessage(1);
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        String str;
        C24750yX.A0H(view, 0, layoutParams);
        if (!(view instanceof BetterEditTextView)) {
            throw AnonymousClass001.A0L("Only accepting BetterEditTextView");
        }
        BetterEditTextView betterEditTextView = (BetterEditTextView) view;
        if (this.A09 != null) {
            throw AnonymousClass001.A0L("We already have an EditText, can only have one");
        }
        C24750yX.A0G(betterEditTextView, 0);
        this.A09 = betterEditTextView;
        C42131JyC.A00(betterEditTextView, this, 15);
        K0K.A00(betterEditTextView, this, 11);
        if (this.A0D.isEmpty()) {
            CharSequence hint = betterEditTextView.getHint();
            if (hint != null) {
                A06(C24750yX.A07(hint));
            }
            betterEditTextView.setHint((CharSequence) null);
        }
        super.addView(view, 0, layoutParams);
        TextView textView = this.A07;
        if (textView == null) {
            str = "currentHintTextView";
        } else {
            super.addView(textView, -1, layoutParams);
            TextView textView2 = this.A08;
            if (textView2 != null) {
                super.addView(textView2, -1, layoutParams);
                return;
            }
            str = "nextHintTextView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedHintsTextLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A03 = 3000L;
        this.A0D = AnonymousClass001.A0t();
        this.A0A = true;
        this.A0C = new Handler(Looper.getMainLooper(), new C42119Jvm(this, 2));
        this.A0B = new C36896Hf6((Object) this, 27);
        A01(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedHintsTextLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A03 = 3000L;
        this.A0D = AnonymousClass001.A0t();
        this.A0A = true;
        this.A0C = new Handler(Looper.getMainLooper(), new C42119Jvm(this, 2));
        this.A0B = new C36896Hf6((Object) this, 27);
        A01(context);
    }
}
