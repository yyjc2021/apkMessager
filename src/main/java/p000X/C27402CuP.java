package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.CuP */
/* loaded from: classes6.dex */
public final class C27402CuP {
    public C1GB A00(C41681s6 c41681s6, InterfaceC30090E8c interfaceC30090E8c) {
        AbstractC165637oT.A12(c41681s6.A0C);
        if (C18N.A1X(C1CO.A03(), 72341723306335808L)) {
            C24081Ba2 c24081Ba2 = new C24081Ba2();
            c24081Ba2.A00 = interfaceC30090E8c;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c24081Ba2;
        }
        C25364BvQ c25364BvQ = new C25364BvQ();
        BXR bxr = new BXR(c25364BvQ, c41681s6, 0, 0);
        String[] strArr = {"callback"};
        bxr.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bxr.A02 = bitSetA1D;
        bxr.A01 = c25364BvQ;
        bxr.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25364BvQ.A00 = new C26903ClS(interfaceC30090E8c);
        bitSetA1D.set(0);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        bxr.A0D();
        C25364BvQ c25364BvQ2 = bxr.A01;
        C24750yX.A0C(c25364BvQ2);
        return c25364BvQ2;
    }
}
