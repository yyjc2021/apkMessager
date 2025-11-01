package p000X;

import android.animation.Animator;
import android.widget.LinearLayout;

/* renamed from: X.OxS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51674OxS extends AbstractC54101Qp5 {
    public final /* synthetic */ QZf A00;
    public final /* synthetic */ C53458QIe A01;

    public C51674OxS(QZf qZf, C53458QIe c53458QIe) {
        this.A00 = qZf;
        this.A01 = c53458QIe;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.A01 != null) {
            QZf qZf = this.A00;
            LinearLayout.LayoutParams layoutParams = QZf.A05;
            InterfaceC56157Rww interfaceC56157Rww = qZf.A03;
            ((P35) interfaceC56157Rww).A00.postDelayed(new RunnableC54739RLj(this), 200L);
        }
    }
}
