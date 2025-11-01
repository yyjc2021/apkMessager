package p000X;

import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.View;

/* renamed from: X.OxH */
/* loaded from: classes10.dex */
public final class C51664OxH extends R5S implements InterfaceC56150Rwp {
    public GestureDetector A00;
    public ScaleGestureDetector A01;
    public View.OnTouchListener A02;
    public View A03;
    public C52637Pqj A04;
    public QEH A05;
    public QEI A06;
    public boolean A07;
    public final View.OnTouchListener A08;
    public final GestureDetector.SimpleOnGestureListener A09;
    public final ScaleGestureDetector.OnScaleGestureListener A0A;

    public C51664OxH(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        C37216HkY c37216HkY = new C37216HkY(this, 1);
        this.A09 = c37216HkY;
        C51378Ory c51378Ory = new C51378Ory(this);
        this.A0A = c51378Ory;
        this.A08 = new ViewOnTouchListenerC54173Qxf(this, 0);
        Q6E q6e = InterfaceC56157Rww.A00;
        InterfaceC56103Rvt interfaceC56103Rvt2 = super.A00;
        InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt2.AfK(q6e);
        boolean zA09 = R5S.A09(this, InterfaceC56150Rwp.A01, true);
        boolean zA092 = R5S.A09(this, InterfaceC56150Rwp.A02, true);
        this.A07 = R5S.A09(this, InterfaceC56150Rwp.A03, true);
        if (zA09) {
            GestureDetector gestureDetector = new GestureDetector(interfaceC56103Rvt2.getContext(), c37216HkY, ((P35) interfaceC56157Rww).A00);
            this.A00 = gestureDetector;
            gestureDetector.setOnDoubleTapListener(c37216HkY);
            this.A00.setIsLongpressEnabled(false);
        }
        if (zA092) {
            this.A01 = new ScaleGestureDetector(interfaceC56103Rvt2.getContext(), c51378Ory, ((P35) interfaceC56157Rww).A00);
        }
    }

    @Override // p000X.InterfaceC56150Rwp
    public void D1v(QEH qeh) {
        this.A05 = qeh;
    }

    @Override // p000X.InterfaceC56150Rwp
    public void D2B(C52637Pqj c52637Pqj) {
        this.A04 = c52637Pqj;
    }

    @Override // p000X.InterfaceC56150Rwp
    public void D2C(QEI qei) {
        this.A06 = qei;
    }

    @Override // p000X.InterfaceC56150Rwp
    public void D3G(View.OnTouchListener onTouchListener) {
        this.A02 = onTouchListener;
    }

    @Override // p000X.InterfaceC56150Rwp
    public void DIp(View view) {
        this.A03 = view;
        view.setOnTouchListener(this.A08);
    }
}
