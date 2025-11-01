package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes11.dex */
public final class S2K extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f3311$t;
    public final Object A00;
    public final Object A01;

    public S2K(Object obj, Object obj2, int i) {
        this.f3311$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f3311$t == 0) {
            ((C0SJ) this.A01).remove(animator);
            ((AbstractC59561TsQ) this.A00).A0G.remove(animator);
            return;
        }
        C56359S3c c56359S3c = (C56359S3c) this.A01;
        C57222Sj8 c57222Sj8 = (C57222Sj8) this.A00;
        TC7 tc7 = c57222Sj8.A0D;
        if (tc7 == null || c56359S3c.A01.hasMessages(1, c57222Sj8)) {
            return;
        }
        C56359S3c.A04(c57222Sj8, c56359S3c, tc7);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.f3311$t != 0) {
            ((C57222Sj8) this.A00).A0E = false;
        } else {
            ((AbstractC59561TsQ) this.A00).A0G.add(animator);
        }
    }
}
