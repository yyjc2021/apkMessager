package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class Ca6 {
    public static final C23198Ayq A00(InterfaceC881248q interfaceC881248q, C2H6 c2h6, C2H6 c2h62, C2H6 c2h63, C2H6 c2h64) {
        C24750yX.A0G(interfaceC881248q, 0);
        Integer numValueOf = c2h6 != null ? Integer.valueOf(AbstractC22356AkH.A02(interfaceC881248q, c2h6.A00)) : null;
        Integer numValueOf2 = c2h62 != null ? Integer.valueOf(AbstractC22356AkH.A02(interfaceC881248q, c2h62.A00)) : null;
        Integer numValueOf3 = c2h63 != null ? Integer.valueOf(AbstractC22356AkH.A02(interfaceC881248q, c2h63.A00)) : null;
        Integer numValueOf4 = c2h64 != null ? Integer.valueOf(AbstractC22356AkH.A02(interfaceC881248q, c2h64.A00)) : null;
        C23198Ayq c23198Ayq = new C23198Ayq();
        c23198Ayq.A00 = numValueOf;
        c23198Ayq.A01 = numValueOf2;
        c23198Ayq.A03 = numValueOf3;
        c23198Ayq.A02 = numValueOf4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23198Ayq;
    }
}
