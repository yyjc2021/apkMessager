package p000X;

import android.animation.Animator;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.SLr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56616SLr extends AbstractC36501HVv {
    public final /* synthetic */ C1513272e A00;
    public final /* synthetic */ Function0 A01;

    @NeverInline
    public C56616SLr(C1513272e c1513272e, Function0 function0) {
        this.A00 = c1513272e;
        this.A01 = function0;
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.A01.invoke();
        InterfaceC60152UAw interfaceC60152UAw = this.A00.A07;
        if (interfaceC60152UAw != null) {
            interfaceC60152UAw.Bw4();
        }
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        InterfaceC60152UAw interfaceC60152UAw = this.A00.A07;
        if (interfaceC60152UAw != null) {
            interfaceC60152UAw.CLj(false);
        }
    }
}
