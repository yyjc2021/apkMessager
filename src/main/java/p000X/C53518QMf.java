package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QMf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C53518QMf {
    public InterfaceC116245dM A00 = InterfaceC116245dM.A00;

    public InterfaceC164687mb A00(InterfaceC55965RtN interfaceC55965RtN, List list, int i) {
        RIX rix;
        if (!(this instanceof C154957Lk)) {
            R0R r0r = new R0R(interfaceC55965RtN, list, i);
            return AbstractC116625dy.A02(EnumC116615dx.A1H) ? new C6ON(r0r, interfaceC55965RtN, this.A00) : r0r;
        }
        if (interfaceC55965RtN != null) {
            rix = new RIX();
            rix.A00 = interfaceC55965RtN;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            rix = null;
        }
        R0P r0p = new R0P(new RI4(rix, InterfaceC56086Rvb.A00, list, i | 32));
        return AbstractC116625dy.A02(EnumC116615dx.A1H) ? new C6ON(r0p, interfaceC55965RtN, this.A00) : r0p;
    }
}
