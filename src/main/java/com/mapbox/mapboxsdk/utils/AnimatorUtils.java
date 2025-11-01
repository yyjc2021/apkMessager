package com.mapbox.mapboxsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import p000X.AbstractC36436HSr;
import p000X.C0ID;
import p000X.C43511vg;

/* loaded from: classes8.dex */
public class AnimatorUtils {

    public interface OnAnimationEndListener {
        void onAnimationEnd();
    }

    public static void alpha(final View view, float f, final OnAnimationEndListener onAnimationEndListener) {
        view.setLayerType(2, null);
        Property property = View.ALPHA;
        float[] fArr = new float[2];
        AbstractC36436HSr.A1X(fArr, view.getAlpha(), f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.mapboxsdk.utils.AnimatorUtils.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setLayerType(0, null);
                OnAnimationEndListener onAnimationEndListener2 = onAnimationEndListener;
                if (onAnimationEndListener2 != null) {
                    onAnimationEndListener2.onAnimationEnd();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                view.setVisibility(0);
            }
        });
        C0ID.A00(objectAnimatorOfFloat);
    }

    public static void animate(View view, int i, int i2) throws Resources.NotFoundException {
        animate(view, i, i2, null);
    }

    public static void rotate(final View view, float f) {
        view.setLayerType(2, null);
        Property property = View.ROTATION;
        float[] fArr = new float[2];
        AbstractC36436HSr.A1X(fArr, view.getRotation(), f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.mapboxsdk.utils.AnimatorUtils.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setLayerType(0, null);
            }
        });
        C0ID.A00(objectAnimatorOfFloat);
    }

    public static void rotateBy(final View view, float f) {
        view.setLayerType(2, null);
        view.animate().rotationBy(f).setInterpolator(new C43511vg()).setListener(new AnimatorListenerAdapter() { // from class: com.mapbox.mapboxsdk.utils.AnimatorUtils.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setLayerType(0, null);
            }
        });
    }

    public static void alpha(View view, float f) {
        alpha(view, f, null);
    }

    public static void animate(View view, int i) throws Resources.NotFoundException {
        animate(view, i, -1);
    }

    public static void animate(final View view, int i, int i2, final OnAnimationEndListener onAnimationEndListener) throws Resources.NotFoundException {
        if (view != null) {
            view.setLayerType(2, null);
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), i);
            if (i2 != -1) {
                animatorLoadAnimator.setDuration(i2);
            }
            animatorLoadAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.mapboxsdk.utils.AnimatorUtils.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    view.setLayerType(0, null);
                    OnAnimationEndListener onAnimationEndListener2 = onAnimationEndListener;
                    if (onAnimationEndListener2 != null) {
                        onAnimationEndListener2.onAnimationEnd();
                    }
                }
            });
            animatorLoadAnimator.setTarget(view);
            C0ID.A00(animatorLoadAnimator);
        }
    }

    public static void animate(View view, int i, OnAnimationEndListener onAnimationEndListener) throws Resources.NotFoundException {
        animate(view, i, -1, onAnimationEndListener);
    }
}
