package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.widget.ImageView;
import redex.C$StoreFenceHelper;

/* renamed from: X.HnQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37320HnQ extends ImageView {
    public Rect A00;
    public InterfaceC44428KwW A01;
    public InterfaceC60151UAv A02;
    public C53F A03;
    public InterfaceC162197iL A04;
    public Object A05;
    public boolean A06;

    public static final void A00(C37320HnQ c37320HnQ) {
        C1075753k c1075753kA03 = null;
        InterfaceC162197iL interfaceC162197iL = c37320HnQ.A04;
        if (interfaceC162197iL != null) {
            Rect rect = c37320HnQ.A00;
            if (rect != null) {
                C53F c53fA0G = c37320HnQ.A03;
                if (c53fA0G == null) {
                    c53fA0G = null;
                } else if ((((HTG) c53fA0G).A0E && ((HTG) c53fA0G).A0D) || c53fA0G.A0M) {
                    C53G c53g = new C53G(c53fA0G);
                    ((HTF) c53g).A07 = C8AF.A01(rect.width(), rect.height());
                    c53fA0G = AbstractC22352AkD.A0G(c53g);
                }
                c1075753kA03 = C1075053c.A03().A03(AbstractC165607oQ.A08(c37320HnQ), rect, null, null, c53fA0G, interfaceC162197iL, null, false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
            Object drawable = c37320HnQ.getDrawable();
            C24750yX.A0K(drawable, AbstractC22351AkC.A00(4));
            Object obj = c37320HnQ.A05;
            interfaceC164557mNA01.ATM(rect, null, c37320HnQ.A01, (C7n7) drawable, c1075753kA03, null, c37320HnQ.A02, obj);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(357778360);
        super.onAttachedToWindow();
        if (!this.A06) {
            A00(this);
        }
        Object drawable = getDrawable();
        String strA00 = AbstractC22351AkC.A00(4);
        C24750yX.A0K(drawable, strA00);
        InterfaceC164987n6 interfaceC164987n6AsU = ((C7n7) drawable).AsU();
        Object drawable2 = getDrawable();
        C24750yX.A0K(drawable2, strA00);
        interfaceC164987n6AsU.C8l((C7n7) drawable2);
        C0DX.A0C(-1951583753, iA06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        Animatable animatable;
        int iA06 = C0DX.A06(-1087528758);
        super.onDetachedFromWindow();
        C53F c53f = this.A03;
        boolean z = c53f != null ? c53f.A0K : true;
        String strA00 = AbstractC22351AkC.A00(4);
        if (z) {
            Object drawable = getDrawable();
            C24750yX.A0K(drawable, strA00);
            Object objAXc = ((C7n7) drawable).AXc();
            if ((objAXc instanceof Animatable) && (animatable = (Animatable) objAXc) != null) {
                animatable.stop();
            }
        }
        Object drawable2 = getDrawable();
        C24750yX.A0K(drawable2, strA00);
        InterfaceC164987n6 interfaceC164987n6AsU = ((C7n7) drawable2).AsU();
        Object drawable3 = getDrawable();
        C24750yX.A0K(drawable3, strA00);
        interfaceC164987n6AsU.C8y((C7n7) drawable3);
        C0DX.A0C(816161132, iA06);
    }
}
