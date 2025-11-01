package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.litho.LithoView;

/* renamed from: X.AvL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23007AvL extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f1035$t;
    public final Object A00;

    public C23007AvL(C30229EEa c30229EEa, int i) {
        this.f1035$t = i;
        this.A00 = c30229EEa;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i;
        int i2 = this.f1035$t;
        LithoView lithoView = ((C30229EEa) this.A00).A07;
        if (i2 != 0) {
            if (lithoView == null) {
                return;
            } else {
                i = 0;
            }
        } else if (lithoView == null) {
            return;
        } else {
            i = 8;
        }
        lithoView.setVisibility(i);
    }
}
