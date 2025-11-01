package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.ImageView;
import com.facebook.orca.R$drawable.C01903;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AvK */
/* loaded from: classes6.dex */
public final class C23006AvK extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f1034$t;
    public final Object A00;

    public C23006AvK(Object obj, int i) {
        this.f1034$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f1034$t) {
            case 0:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                Boolean boolA0K = AnonymousClass001.A0K();
                if (c41681s6.A02 != null) {
                    AbstractC22364AkP.A10(c41681s6, boolA0K);
                    break;
                }
                break;
            case 1:
                View view = (View) this.A00;
                view.setScaleX(0.8f);
                view.setScaleY(0.8f);
                view.setVisibility(0);
                break;
            case 2:
                C24750yX.A0G(animator, 0);
                C25190Brv c25190Brv = (C25190Brv) this.A00;
                c25190Brv.A07.invoke(c25190Brv.A06);
                animator.removeListener(this);
                break;
            case 3:
                ((ImageView) this.A00).setImageResource(C01903.lock_unlocked_gold);
                break;
            default:
                Function0 function0 = ((C25183Bro) this.A00).A06;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }
}
