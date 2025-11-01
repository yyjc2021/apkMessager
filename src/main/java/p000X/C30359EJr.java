package p000X;

import android.animation.Animator;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollActionBehavior;

/* renamed from: X.EJr */
/* loaded from: classes7.dex */
public final class C30359EJr implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f1671$t;
    public final Object A00;

    public C30359EJr(Object obj, int i) {
        this.f1671$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (2 - this.f1671$t == 0) {
            ((OverScrollActionBehavior) this.A00).A0P = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f1671$t) {
            case 0:
                ((C30313EHt) this.A00).A0D.A03();
                break;
            case 1:
                C30313EHt c30313EHt = (C30313EHt) this.A00;
                MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = c30313EHt.A0B;
                if (montageViewerQuickRepliesOverlay == null || !montageViewerQuickRepliesOverlay.A05) {
                    c30313EHt.A0D.A04();
                    break;
                }
                break;
            default:
                ((OverScrollActionBehavior) this.A00).A06();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (1 - this.f1671$t == 0) {
            C30313EHt c30313EHt = (C30313EHt) this.A00;
            MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = c30313EHt.A0B;
            if (montageViewerQuickRepliesOverlay == null || !montageViewerQuickRepliesOverlay.A05) {
                c30313EHt.A0D.A04();
            }
        }
    }
}
