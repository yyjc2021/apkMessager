package p000X;

import android.animation.Animator;
import com.facebook.orca.R;
import java.util.AbstractMap;

/* renamed from: X.Hg3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36953Hg3 implements Animator.AnimatorListener {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ C36530HXh A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public C36953Hg3(C118825ig c118825ig, C36530HXh c36530HXh, String str, boolean z) {
        this.A03 = z;
        this.A00 = c118825ig;
        this.A02 = str;
        this.A01 = c36530HXh;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.A03) {
            C118825ig c118825ig = this.A00;
            ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0234)).remove(this.A02);
        }
        C36530HXh c36530HXh = this.A01;
        if (c36530HXh != null) {
            c36530HXh.A00(this.A00, this.A02);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.A03) {
            C118825ig c118825ig = this.A00;
            ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0234)).remove(this.A02);
        }
        C36530HXh c36530HXh = this.A01;
        if (c36530HXh != null) {
            c36530HXh.A00(this.A00, this.A02);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
