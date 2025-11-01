package com.facebook.contacts.picker;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ProgressBar;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterButton;
import p000X.AbstractC07540Bh;
import p000X.AbstractC34804Gfb;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.C0DE;
import p000X.C0ID;
import p000X.C0RG;
import p000X.C39076Ifn;
import p000X.EYA;
import p000X.EYC;
import p000X.K09;
import p000X.K19;
import p000X.RunnableC42908KQm;

/* loaded from: classes8.dex */
public class ContactPickerSingleTapActionButton extends CustomFrameLayout {
    public int A00;
    public AnimatorSet A01;
    public ProgressBar A02;
    public GlyphView A03;
    public BetterButton A04;
    public Integer A05;
    public AbstractC34804Gfb A06;

    public ContactPickerSingleTapActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A01();
    }

    public static SingleTapActionConfig A00(ContactPickerSingleTapActionButton contactPickerSingleTapActionButton) {
        AbstractC34804Gfb abstractC34804Gfb = contactPickerSingleTapActionButton.A06;
        if (abstractC34804Gfb == null) {
            return null;
        }
        if (abstractC34804Gfb instanceof EYC) {
            return ((EYC) abstractC34804Gfb).A04;
        }
        if (abstractC34804Gfb instanceof EYA) {
            return ((EYA) abstractC34804Gfb).A01;
        }
        return null;
    }

    private void A01() {
        A0T(C01932._name_removed__res_0x7f1e057c);
        this.A02 = (ProgressBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b17c7);
        this.A03 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b17c8);
        this.A04 = (BetterButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b14a6);
        A03(this, C0RG.A00, false);
        K09 k09A00 = K09.A00(this, 11);
        this.A04.setOnClickListener(k09A00);
        setOnClickListener(k09A00);
        this.A00 = C0DE.A01(getContext(), R.attr._name_removed__res_0x7f040c48, 0);
    }

    private void A02(View view, int i, boolean z) {
        float f = z ? 0.0f : 1.0f;
        view.setVisibility(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, 1.0f - f);
        alphaAnimation.setAnimationListener(new K19(view, this, i, z));
        alphaAnimation.setDuration(300L);
        view.startAnimation(alphaAnimation);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(ContactPickerSingleTapActionButton contactPickerSingleTapActionButton, Integer num, boolean z) {
        String string;
        boolean z2;
        String string2;
        if (num == contactPickerSingleTapActionButton.A05) {
            return;
        }
        contactPickerSingleTapActionButton.A05 = num;
        if (contactPickerSingleTapActionButton.A01 == null) {
            ProgressBar progressBar = contactPickerSingleTapActionButton.A02;
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            // fill-array-data instruction
            fArrA1Y[0] = 0.0f;
            fArrA1Y[1] = 720.0f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(progressBar, "rotation", fArrA1Y);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(contactPickerSingleTapActionButton.A02, "progress", 100, 0);
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            contactPickerSingleTapActionButton.A01 = animatorSetA0Q;
            AbstractC36437HSs.A19(animatorSetA0Q);
            contactPickerSingleTapActionButton.A01.addListener(new C39076Ifn(contactPickerSingleTapActionButton, 0));
            AbstractC36436HSr.A0v(objectAnimatorOfInt, objectAnimatorOfFloat, contactPickerSingleTapActionButton.A01);
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    SingleTapActionConfig singleTapActionConfigA00 = A00(contactPickerSingleTapActionButton);
                    if (singleTapActionConfigA00 == null || (string2 = singleTapActionConfigA00.A00) == null) {
                        string2 = contactPickerSingleTapActionButton.getContext().getString(2132029783);
                    }
                    contactPickerSingleTapActionButton.A04.setText(string2);
                    contactPickerSingleTapActionButton.A04.setEnabled(false);
                    contactPickerSingleTapActionButton.A04.setVisibility(0);
                }
            } else if (z) {
                contactPickerSingleTapActionButton.A02(contactPickerSingleTapActionButton.A04, 4, false);
            }
            contactPickerSingleTapActionButton.A04.setVisibility(4);
        } else {
            if (z) {
                contactPickerSingleTapActionButton.A02(contactPickerSingleTapActionButton.A04, 8, true);
            }
            SingleTapActionConfig singleTapActionConfigA002 = A00(contactPickerSingleTapActionButton);
            if (singleTapActionConfigA002 == null || (string = singleTapActionConfigA002.A01) == null) {
                string = contactPickerSingleTapActionButton.getContext().getString(2132020540);
            }
            contactPickerSingleTapActionButton.A04.setText(string);
            contactPickerSingleTapActionButton.A04.setEnabled(true);
            contactPickerSingleTapActionButton.A04.setVisibility(0);
        }
        if (iIntValue != 0) {
            z2 = true;
            if (iIntValue == 1) {
                int i = contactPickerSingleTapActionButton.A00;
                contactPickerSingleTapActionButton.A03.setImageResource(C01903.fb_ic_cross_20);
                contactPickerSingleTapActionButton.A03.A00(i);
                contactPickerSingleTapActionButton.A03.setVisibility(0);
                ProgressBar progressBar2 = contactPickerSingleTapActionButton.A02;
                if (z) {
                    contactPickerSingleTapActionButton.A02(progressBar2, 8, true);
                    contactPickerSingleTapActionButton.A02(contactPickerSingleTapActionButton.A03, 8, z2);
                    if (iIntValue == 0) {
                        if (contactPickerSingleTapActionButton.A01.isRunning()) {
                            contactPickerSingleTapActionButton.A01.cancel();
                            return;
                        }
                        return;
                    }
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            return;
                        }
                        contactPickerSingleTapActionButton.A01 = null;
                        contactPickerSingleTapActionButton.postDelayed(new RunnableC42908KQm(contactPickerSingleTapActionButton), 500L);
                        return;
                    }
                    if (contactPickerSingleTapActionButton.A01.isRunning()) {
                        contactPickerSingleTapActionButton.A01.setDuration(2000L);
                        C0ID.A00(contactPickerSingleTapActionButton.A01);
                        return;
                    }
                    return;
                }
                progressBar2.setVisibility(0);
                contactPickerSingleTapActionButton.A03.setVisibility(0);
                if (contactPickerSingleTapActionButton.A01.isRunning()) {
                }
            } else if (iIntValue == 2) {
                int color = contactPickerSingleTapActionButton.getContext().getColor(C01872._name_removed__res_0x7f1800da);
                contactPickerSingleTapActionButton.A03.setImageResource(C01903.fb_ic_checkmark_16);
                contactPickerSingleTapActionButton.A03.A00(color);
                contactPickerSingleTapActionButton.A03.setVisibility(0);
                contactPickerSingleTapActionButton.A03.setVisibility(0);
                contactPickerSingleTapActionButton.A02.setVisibility(8);
                contactPickerSingleTapActionButton.A01 = null;
                contactPickerSingleTapActionButton.postDelayed(new RunnableC42908KQm(contactPickerSingleTapActionButton), 500L);
                return;
            }
        }
        ProgressBar progressBar3 = contactPickerSingleTapActionButton.A02;
        if (z) {
            z2 = false;
            contactPickerSingleTapActionButton.A02(progressBar3, 8, false);
            contactPickerSingleTapActionButton.A02(contactPickerSingleTapActionButton.A03, 8, z2);
            if (iIntValue == 0) {
            }
        } else {
            progressBar3.setVisibility(8);
            contactPickerSingleTapActionButton.A03.setVisibility(8);
            if (iIntValue == 0) {
            }
        }
    }

    public void A0U(AbstractC34804Gfb abstractC34804Gfb) {
        this.A06 = abstractC34804Gfb;
        if (abstractC34804Gfb.A02()) {
            A03(this, C0RG.A0N, false);
        } else {
            RealtimeSinceBootClock.A00.now();
            A03(this, C0RG.A00, false);
        }
    }

    public ContactPickerSingleTapActionButton(Context context) {
        super(context);
        A01();
    }

    public ContactPickerSingleTapActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A01();
    }
}
