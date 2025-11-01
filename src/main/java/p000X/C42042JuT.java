package p000X;

import android.animation.Animator;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragmentContainer;

/* renamed from: X.JuT */
/* loaded from: classes8.dex */
public final class C42042JuT implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ ExpandableBottomSheetDialogFragmentContainer A01;

    public C42042JuT(ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer, int i) {
        this.A00 = i;
        this.A01 = expandableBottomSheetDialogFragmentContainer;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.A00 == 0) {
            C40615JLg c40615JLg = this.A01.A05;
            if (c40615JLg == null) {
                C24750yX.A0O("delegate");
                throw C0RU.createAndThrow();
            }
            c40615JLg.A00.A0z();
        }
        this.A01.A07 = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
