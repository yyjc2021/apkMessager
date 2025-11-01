package p000X;

import android.view.View;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QOU {
    public View A00;
    public PeY A01;
    public InterfaceC55788Rpe A02;
    public InterfaceC55789Rpf A03;
    public C52765Pt0 A04;
    public C174378Ce A05;
    public Float A06;
    public boolean A07;

    static {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(Exception exc) {
        InterfaceC55788Rpe interfaceC55788Rpe;
        InterfaceC55788Rpe interfaceC55788Rpe2;
        C52765Pt0 c52765Pt0 = this.A04;
        if (c52765Pt0.A02 && (interfaceC55788Rpe2 = this.A02) != null) {
            interfaceC55788Rpe2.C3S(exc);
        }
        if (!c52765Pt0.A01 || (interfaceC55788Rpe = this.A02) == null) {
            return;
        }
        interfaceC55788Rpe.C3S(exc);
    }
}
