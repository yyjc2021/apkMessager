package p000X;

import android.animation.Animator;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;

/* renamed from: X.JuY */
/* loaded from: classes8.dex */
public final class C42047JuY implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2275$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C42047JuY(int i, Object obj, Object obj2, boolean z) {
        this.f2275$t = i;
        this.A00 = obj;
        this.A02 = z;
        this.A01 = obj2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f2275$t != 0) {
            J7l j7l = (J7l) this.A01;
            j7l.A0A.A08(!this.A02, j7l.A0D);
            return;
        }
        AbstractC39182Ii6 abstractC39182Ii6 = (AbstractC39182Ii6) this.A01;
        boolean z = this.A02;
        if (z) {
            ExpandableBottomSheetContainer expandableBottomSheetContainer = abstractC39182Ii6.A04;
            if (expandableBottomSheetContainer != null) {
                AbstractC39182Ii6.A03(expandableBottomSheetContainer, abstractC39182Ii6);
            }
        } else {
            InterfaceC44272Ktt interfaceC44272Ktt = (InterfaceC44272Ktt) this.A00;
            if (interfaceC44272Ktt != null) {
                interfaceC44272Ktt.C44();
            }
        }
        abstractC39182Ii6.A0d(z);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.f2275$t != 0) {
            View view = (View) this.A00;
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.media.viewer.views.MediaMessageView");
            KeyEvent.Callback callbackA04 = ((C39238IkA) view).A04();
            if (callbackA04 instanceof InterfaceC44576Kyw) {
                InterfaceC44576Kyw interfaceC44576Kyw = (InterfaceC44576Kyw) callbackA04;
                if (this.A02) {
                    interfaceC44576Kyw.BSK();
                } else {
                    interfaceC44576Kyw.D9a();
                }
            }
        }
    }
}
