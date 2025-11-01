package p000X;

import java.util.List;

/* renamed from: X.9md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204189md {
    public static final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        C186288pk c186288pk;
        List list;
        C186318pn c186318pn;
        InterfaceC21909AcT interfaceC21909AcT;
        C7pR c7pR;
        C186418px c186418px;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C113955Wf) || (c186288pk = (C186288pk) ((AbstractC187088rA) interfaceC164647mX).B09(C69U.A00)) == null || (list = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) AbstractC12100Xa.A0Z(list)) == null || (interfaceC21909AcT = (InterfaceC21909AcT) c186318pn.A01) == null || !(interfaceC21909AcT instanceof C7pR) || (c186418px = (c7pR = (C7pR) interfaceC21909AcT).A01) == null) {
            return false;
        }
        InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) c186418px.A00;
        if (!(interfaceC1519178w instanceof C130906Du)) {
            return false;
        }
        C24750yX.A0K(interfaceC1519178w, AbstractC93724aA.A00(3));
        return C24750yX.areEqual(((C130906Du) interfaceC1519178w).A06, "xma_e2ee_live_location_sharing") && !c7pR.A02;
    }
}
