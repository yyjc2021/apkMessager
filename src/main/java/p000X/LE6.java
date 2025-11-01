package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.Interpolator;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollIndicator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public final class LE6 extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f2693$t;
    public final Object A00;

    public LE6(Object obj, int i) {
        this.f2693$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        C47779Mo3 c47779Mo3;
        switch (this.f2693$t) {
            case 1:
                InterfaceC50442OSv interfaceC50442OSv = ((LJS) this.A00).A0A;
                if (interfaceC50442OSv != null) {
                    interfaceC50442OSv.CUL();
                    break;
                }
                break;
            case 2:
                InterfaceC50441OSu interfaceC50441OSu = ((LJS) this.A00).A09;
                if (interfaceC50441OSu != null) {
                    interfaceC50441OSu.C18();
                    break;
                }
                break;
            case 3:
                C46253Lv3 c46253Lv3 = (C46253Lv3) this.A00;
                c46253Lv3.A01 = true;
                C47778Mo2 c47778Mo2 = c46253Lv3.A00;
                if (c47778Mo2 != null && (c47779Mo3 = c47778Mo2.A00.A00) != null) {
                    c47779Mo3.A00.A02();
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C47778Mo2 c47778Mo2;
        C47779Mo3 c47779Mo3;
        MigColorScheme migColorScheme;
        switch (this.f2693$t) {
            case 0:
                C24750yX.A0G(animator, 0);
                C44939LDj c44939LDj = (C44939LDj) this.A00;
                if (c44939LDj.getChildCount() > 0) {
                    Interpolator interpolator = C44939LDj.A08;
                    if (animator == c44939LDj.A04 && c44939LDj.A03.isStarted()) {
                        return;
                    }
                    View childAt = c44939LDj.getChildAt(0);
                    if (childAt != null) {
                        C44939LDj.A02(childAt, c44939LDj);
                        return;
                    } else {
                        C24750yX.A08();
                        break;
                    }
                } else {
                    return;
                }
            case 1:
                InterfaceC50442OSv interfaceC50442OSv = ((LJS) this.A00).A0A;
                if (interfaceC50442OSv != null) {
                    interfaceC50442OSv.CUL();
                    return;
                }
                return;
            case 2:
                InterfaceC50441OSu interfaceC50441OSu = ((LJS) this.A00).A09;
                if (interfaceC50441OSu != null) {
                    interfaceC50441OSu.C18();
                    return;
                }
                return;
            default:
                C46253Lv3 c46253Lv3 = (C46253Lv3) this.A00;
                if (c46253Lv3.A01 || (c47778Mo2 = c46253Lv3.A00) == null || (c47779Mo3 = c47778Mo2.A00.A00) == null) {
                    return;
                }
                OverScrollIndicator overScrollIndicator = c47779Mo3.A00;
                Integer numValueOf = overScrollIndicator.A03;
                if (numValueOf == null && ((migColorScheme = overScrollIndicator.A01) == null || (numValueOf = Integer.valueOf(migColorScheme.AjM())) == null)) {
                    return;
                }
                int iIntValue = numValueOf.intValue();
                N0G n0g = overScrollIndicator.A00;
                if (n0g != null) {
                    n0g.A00(iIntValue);
                    return;
                } else {
                    C24750yX.A0O("indicatorDrawable");
                    break;
                }
        }
        throw C0RU.createAndThrow();
    }
}
