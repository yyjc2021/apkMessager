package p000X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* renamed from: X.3fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC76573fZ {
    InterfaceC76573fZ A6E(Animator.AnimatorListener animatorListener);

    InterfaceC76573fZ A7s(ValueAnimator.AnimatorUpdateListener animatorUpdateListener);

    InterfaceC76573fZ A8E(boolean z);

    void A8I(float f);

    void AOU();

    InterfaceC76573fZ AVJ(String str);

    float B7m();

    int B9t();

    boolean BXc();

    void ChI();

    void CoG();

    void Coq(Animator.AnimatorListener animatorListener);

    InterfaceC76573fZ CqB(int i);

    InterfaceC76573fZ CqC();

    InterfaceC76573fZ Cue(float f);

    InterfaceC76573fZ D0E(TimeInterpolator timeInterpolator);

    @Deprecated
    InterfaceC76573fZ DLu(float f, float f2);

    boolean isPlaying();

    void pause();

    void stop();
}
