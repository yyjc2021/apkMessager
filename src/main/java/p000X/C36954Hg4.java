package p000X;

import android.animation.Animator;

/* renamed from: X.Hg4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36954Hg4 implements Animator.AnimatorPauseListener {
    public final /* synthetic */ C36530HXh A00;
    public final /* synthetic */ String A01;

    public C36954Hg4(C36530HXh c36530HXh, String str) {
        this.A00 = c36530HXh;
        this.A01 = str;
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        C36530HXh c36530HXh = this.A00;
        if (c36530HXh != null) {
            C36955Hg5 c36955Hg5 = (C36955Hg5) c36530HXh.A00.get(this.A01);
            if (c36955Hg5 != null) {
                c36955Hg5.A01 = -1;
                c36955Hg5.A06 = false;
            }
        }
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        C36530HXh c36530HXh = this.A00;
        if (c36530HXh != null) {
            C36955Hg5 c36955Hg5 = (C36955Hg5) c36530HXh.A00.get(this.A01);
            if (c36955Hg5 != null) {
                c36955Hg5.A06 = true;
            }
        }
    }
}
