package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.TextWatcher;
import android.view.View;

/* renamed from: X.Imy */
/* loaded from: classes8.dex */
public final class C39324Imy extends JSG {
    public AnimatorSet A00;
    public ValueAnimator A01;
    public TextWatcher A02;
    public View.OnFocusChangeListener A03;
    public InterfaceC44366KvU A04;
    public InterfaceC44367KvV A05;

    public static void A00(C39324Imy c39324Imy, boolean z) {
        Animator animator;
        boolean zA0f = ((JSG) c39324Imy).A02.A0f();
        boolean zA1P = AnonymousClass001.A1P(zA0f ? 1 : 0, z ? 1 : 0);
        AnimatorSet animatorSet = c39324Imy.A00;
        if (!z) {
            animatorSet.cancel();
            C0ID.A00(c39324Imy.A01);
            if (!zA1P) {
                return;
            } else {
                animator = c39324Imy.A01;
            }
        } else {
            if (animatorSet.isRunning()) {
                return;
            }
            c39324Imy.A01.cancel();
            C0ID.A00(c39324Imy.A00);
            if (!zA1P) {
                return;
            } else {
                animator = c39324Imy.A00;
            }
        }
        animator.end();
    }
}
