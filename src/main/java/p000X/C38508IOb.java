package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.IOb */
/* loaded from: classes8.dex */
public final class C38508IOb extends C1H4 {
    public final EnumC39955Ixc A00;
    public final Function0 A01;

    public C38508IOb(EnumC39955Ixc enumC39955Ixc, Function0 function0) {
        this.A00 = enumC39955Ixc;
        this.A01 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA00;
        C24750yX.A0G(c479229a, 0);
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 0) {
            zA00 = true;
        } else if (iOrdinal == 1) {
            zA00 = false;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            zA00 = JGK.A00(AbstractC480329m.A00(c479229a));
        }
        return AbstractC22352AkD.A0V((C1GB) this.A01.invoke(), AbstractC93754aD.A1b(InterfaceC44222Kt4.class, C2J4.A00(c479229a, new C22430AlU(36, c479229a, zA00), AbstractC93744aC.A1a(zA00))), null);
    }
}
