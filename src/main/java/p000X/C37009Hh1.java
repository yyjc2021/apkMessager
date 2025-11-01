package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hh1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37009Hh1 extends AnimatorListenerAdapter {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ UserKey A02;

    @NeverInline
    public C37009Hh1(C2JG c2jg, UserKey userKey, float f) {
        this.A01 = c2jg;
        this.A02 = userKey;
        this.A00 = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.A01.A05(new C43771Kkt(this.A02, this.A00, 0));
    }
}
