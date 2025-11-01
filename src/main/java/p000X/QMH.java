package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public abstract class QMH {
    public static final QMH A00 = new Pa4();
    public static final QMH A01 = new Pa3();

    public List A01(Object msg, long offset) {
        if (!(this instanceof Pa3)) {
            return Pa4.A00(msg, 10, offset);
        }
        InterfaceC56206RyA interfaceC56206RyA = (InterfaceC56206RyA) AbstractC51184OmA.A00(msg, offset);
        if (((AbstractC51190OmI) interfaceC56206RyA).A00) {
            return interfaceC56206RyA;
        }
        InterfaceC56206RyA interfaceC56206RyABkp = interfaceC56206RyA.Bkp(AbstractC50864Ofz.A0E(interfaceC56206RyA));
        C51188OmG.A05(msg, offset, interfaceC56206RyABkp);
        return interfaceC56206RyABkp;
    }
}
