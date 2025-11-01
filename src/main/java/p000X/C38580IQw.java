package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQw */
/* loaded from: classes8.dex */
public final class C38580IQw extends C1H4 {
    public final AnonymousClass473 A00;
    public final InterfaceC44493Kxa A01;
    public final InterfaceC44640Kzz A02;
    public final AbstractC189058vW A03;
    public final C41780JnQ A04;
    public final C40977Ja7 A05;

    public C38580IQw(AnonymousClass473 anonymousClass473, InterfaceC44493Kxa interfaceC44493Kxa, InterfaceC44640Kzz interfaceC44640Kzz, AbstractC189058vW abstractC189058vW, C41780JnQ c41780JnQ, C40977Ja7 c40977Ja7) {
        AbstractC22360AkL.A1N(c40977Ja7, c41780JnQ);
        this.A05 = c40977Ja7;
        this.A01 = interfaceC44493Kxa;
        this.A00 = anonymousClass473;
        this.A04 = c41780JnQ;
        this.A03 = abstractC189058vW;
        this.A02 = interfaceC44640Kzz;
    }

    public static final IL6 A05(C38580IQw c38580IQw, C40977Ja7 c40977Ja7, boolean z) {
        JPD jpd = new JPD();
        EnumC40018Iyh enumC40018Iyh = EnumC40018Iyh.A04;
        String str = c38580IQw.A05.A00;
        if (str == null) {
            str = "";
        }
        Map mapA10 = jpd.A00;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            jpd.A00 = mapA10;
        }
        mapA10.put(enumC40018Iyh, str);
        C22431AlV c22431AlV = new C22431AlV(25, c40977Ja7, c38580IQw, z);
        IL6 il6 = new IL6();
        il6.A00 = jpd;
        il6.A01 = c22431AlV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return il6;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        return AbstractC22352AkD.A0V(new C38508IOb(EnumC39955Ixc.A02, new C43749KkX(this, 6)), null, AbstractC93754aD.A1b(C2Y9.A00(JAC.class), AbstractC33121bL.A05("IMPLEMENTATION")));
    }
}
