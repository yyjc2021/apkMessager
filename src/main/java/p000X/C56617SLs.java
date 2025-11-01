package p000X;

import android.animation.Animator;

/* renamed from: X.SLs */
/* loaded from: classes11.dex */
public final class C56617SLs extends AbstractC36501HVv {
    public final /* synthetic */ C1513272e A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public C56617SLs(C1513272e c1513272e, boolean z, boolean z2) {
        this.A01 = z;
        this.A00 = c1513272e;
        this.A02 = z2;
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        boolean z = this.A02;
        C1513272e c1513272e = this.A00;
        if (!z) {
            c1513272e.A08 = false;
            c1513272e.A0U().A08 = c1513272e.A08;
            InterfaceC60152UAw interfaceC60152UAw = c1513272e.A07;
            if (interfaceC60152UAw != null) {
                interfaceC60152UAw.C44();
                return;
            }
            return;
        }
        c1513272e.A08 = true;
        c1513272e.A0U().A08 = c1513272e.A08;
        InterfaceC60152UAw interfaceC60152UAw2 = c1513272e.A07;
        if (interfaceC60152UAw2 != null) {
            interfaceC60152UAw2.BwB();
        }
        InterfaceC60152UAw interfaceC60152UAw3 = c1513272e.A07;
        if (interfaceC60152UAw3 != null) {
            interfaceC60152UAw3.CIV(c1513272e.A00);
        }
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        InterfaceC60152UAw interfaceC60152UAw;
        if (!this.A01 || (interfaceC60152UAw = this.A00.A07) == null) {
            return;
        }
        interfaceC60152UAw.CLj(true);
    }
}
