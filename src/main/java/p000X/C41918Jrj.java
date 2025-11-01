package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R$dimen.C01882;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Jrj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41918Jrj {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Animator A05;
    public Context A06;
    public ColorStateList A07;
    public ColorStateList A08;
    public LinearLayout A09;
    public TextView A0A;
    public TextView A0B;
    public TextInputLayout A0C;
    public CharSequence A0D;
    public CharSequence A0E;
    public CharSequence A0F;
    public boolean A0G;
    public boolean A0H;
    public int A0I;
    public FrameLayout A0J;

    private void A00(TextView textView, List list, int i, int i2, int i3, boolean z) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i3 == i ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(JK0.A03);
            list.add(objectAnimatorOfFloat);
            if (i3 == i) {
                Property property = View.TRANSLATION_Y;
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                fArrA1Y[0] = -this.A00;
                fArrA1Y[1] = 0.0f;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, fArrA1Y);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(JK0.A04);
                list.add(objectAnimatorOfFloat2);
            }
        }
    }

    public static void A01(C41918Jrj c41918Jrj, int i, int i2, boolean z) {
        if (i != i2) {
            if (z) {
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                c41918Jrj.A05 = animatorSetA0Q;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                c41918Jrj.A00(c41918Jrj.A0B, arrayListA0t, 2, i, i2, c41918Jrj.A0H);
                c41918Jrj.A00(c41918Jrj.A0A, arrayListA0t, 1, i, i2, c41918Jrj.A0G);
                int size = arrayListA0t.size();
                long jMax = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    Animator animator = (Animator) arrayListA0t.get(i3);
                    jMax = Math.max(jMax, animator.getStartDelay() + animator.getDuration());
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
                valueAnimatorOfInt.setDuration(jMax);
                arrayListA0t.add(0, valueAnimatorOfInt);
                animatorSetA0Q.playTogether(arrayListA0t);
                animatorSetA0Q.addListener(new C37012Hh7(i != 1 ? i != 2 ? null : c41918Jrj.A0B : c41918Jrj.A0A, i2 != 1 ? i2 != 2 ? null : c41918Jrj.A0B : c41918Jrj.A0A, c41918Jrj, i2, i));
                C0ID.A00(animatorSetA0Q);
            } else {
                if (i2 != 0) {
                    TextView textView = i2 != 1 ? c41918Jrj.A0B : c41918Jrj.A0A;
                    if (textView != null) {
                        textView.setVisibility(0);
                        textView.setAlpha(1.0f);
                    }
                }
                if (i != 0) {
                    TextView textView2 = i != 1 ? c41918Jrj.A0B : c41918Jrj.A0A;
                    if (textView2 != null) {
                        textView2.setVisibility(4);
                        if (i == 1) {
                            textView2.setText((CharSequence) null);
                        }
                    }
                }
                c41918Jrj.A01 = i2;
            }
            TextInputLayout textInputLayout = c41918Jrj.A0C;
            textInputLayout.A0P();
            TextInputLayout.A0K(textInputLayout, z, false);
            textInputLayout.A0Q();
        }
    }

    public static boolean A02(TextView textView, C41918Jrj c41918Jrj, CharSequence charSequence) {
        TextInputLayout textInputLayout = c41918Jrj.A0C;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (c41918Jrj.A02 == c41918Jrj.A01 && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public void A03() {
        EditText editText;
        if (this.A09 == null || (editText = this.A0C.A0V) == null) {
            return;
        }
        Context context = this.A06;
        boolean zA02 = AbstractC41822JoF.A02(context);
        LinearLayout linearLayout = this.A09;
        int paddingStart = editText.getPaddingStart();
        if (zA02) {
            paddingStart = AbstractC36437HSs.A09(this.A06, C01882._name_removed__res_0x7f19001b);
        }
        int iA07 = AbstractC36436HSr.A07(context.getResources());
        if (zA02) {
            iA07 = AbstractC36437HSs.A09(this.A06, 2132344837);
        }
        int paddingEnd = editText.getPaddingEnd();
        if (zA02) {
            paddingEnd = AbstractC36437HSs.A09(this.A06, C01882._name_removed__res_0x7f19001b);
        }
        linearLayout.setPaddingRelative(paddingStart, iA07, paddingEnd, 0);
    }

    public void A04() {
        this.A0D = null;
        Animator animator = this.A05;
        if (animator != null) {
            animator.cancel();
        }
        if (this.A01 == 1) {
            if (!this.A0H || TextUtils.isEmpty(this.A0F)) {
                this.A02 = 0;
            } else {
                this.A02 = 2;
            }
        }
        A01(this, this.A01, this.A02, A02(this.A0A, this, null));
    }

    public void A05(TextView textView, int i) {
        if (this.A09 == null && this.A0J == null) {
            Context context = this.A06;
            LinearLayout linearLayout = new LinearLayout(context);
            this.A09 = linearLayout;
            linearLayout.setOrientation(0);
            TextInputLayout textInputLayout = this.A0C;
            textInputLayout.addView(this.A09, -1, -2);
            this.A0J = AbstractC22352AkD.A08(context);
            this.A09.addView(this.A0J, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.A0V != null) {
                A03();
            }
        }
        if (i == 0 || i == 1) {
            this.A0J.setVisibility(0);
            this.A0J.addView(textView);
        } else {
            this.A09.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.A09.setVisibility(0);
        this.A0I++;
    }

    public void A06(TextView textView, int i) {
        ViewGroup viewGroup;
        LinearLayout linearLayout = this.A09;
        if (linearLayout != null) {
            if ((i != 0 && i != 1) || (viewGroup = this.A0J) == null) {
                viewGroup = linearLayout;
            }
            viewGroup.removeView(textView);
            int i2 = this.A0I - 1;
            this.A0I = i2;
            LinearLayout linearLayout2 = this.A09;
            if (i2 == 0) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    public boolean A07() {
        return (this.A02 != 1 || this.A0A == null || TextUtils.isEmpty(this.A0D)) ? false : true;
    }
}
