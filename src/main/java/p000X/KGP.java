package p000X;

import android.graphics.Canvas;
import com.facebook.rendercore.text.RCTextView;

/* loaded from: classes8.dex */
public final class KGP implements InterfaceC44334Kuu {
    public final /* synthetic */ InterfaceC44334Kuu A00;
    public final /* synthetic */ InterfaceC44133Krd A01;
    public final /* synthetic */ RCTextView A02;

    public KGP(InterfaceC44334Kuu interfaceC44334Kuu, InterfaceC44133Krd interfaceC44133Krd, RCTextView rCTextView) {
        this.A02 = rCTextView;
        this.A01 = interfaceC44133Krd;
        this.A00 = interfaceC44334Kuu;
    }

    @Override // p000X.InterfaceC44334Kuu
    public void APO(Canvas canvas) {
        InterfaceC44133Krd interfaceC44133Krd = this.A01;
        InterfaceC44334Kuu interfaceC44334Kuu = this.A00;
        KGQ kgq = (KGQ) interfaceC44133Krd;
        C24750yX.A0G(canvas, 0);
        C40231J5u c40231J5u = kgq.A02;
        if (c40231J5u != null) {
            KGQ.A00(canvas, kgq.A00, c40231J5u);
        }
        interfaceC44334Kuu.APO(canvas);
        C40231J5u c40231J5u2 = kgq.A03;
        if (c40231J5u2 != null) {
            KGQ.A00(canvas, kgq.A01, c40231J5u2);
        }
    }
}
