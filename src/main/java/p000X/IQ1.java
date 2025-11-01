package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQ1 extends C1H4 {
    public static final Integer A07 = C0RG.A0Y;
    public int A00;
    public AnonymousClass473 A01;
    public InterfaceC44640Kzz A02;
    public AbstractC189058vW A03;
    public C41780JnQ A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43689KjX.A00);
        List list = this.A05;
        int i = list.size() == 1 ? 1 : 2;
        int size = list.size();
        if (size > 4) {
            size = 4;
        }
        List list2 = (List) C2J4.A00(c479229a, new C64192vW(this, i, size, 4), AnonymousClass001.A1a(Integer.valueOf(size), i));
        C29Y c29y = C29X.A02;
        C43987Koe c43987KoeA00 = C43987Koe.A00(c479229a, this, 49);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C50192Ix(num, c43987KoeA00));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list3 = this.A05;
        int i2 = list3.size() == 1 ? 1 : 2;
        int size2 = list3.size();
        if (size2 > 4) {
            size2 = 4;
        }
        List listSubList = list3.subList(0, size2);
        int iA05 = AbstractC165637oT.A05(c2h4A0V, AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A15));
        float fA01 = AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A0n);
        float fA012 = AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A0m);
        float fA02 = AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A14);
        float fA022 = this.A00 != 0 ? AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A16) : 0.0f;
        int size3 = list3.size() - 3;
        String strA0V = AbstractC10760Rg.A0V("LazyStaggeredGrid_", i2);
        C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC165637oT.A0I(AbstractC165637oT.A0J(null, fA01, 0), 500.0d, 0), AbstractC22353AkE.A0m(0, AbstractC22352AkD.A04(fA022)), 0, AbstractC22352AkD.A04(fA02));
        DJU dju = new DJU(iA05);
        C24750yX.A0G(list2, 2);
        C23186Aye c23186Aye = new C23186Aye();
        c23186Aye.A00 = iA05;
        c23186Aye.A01 = list2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s62);
        C120895ms.A04(c120895ms, AbstractC12100Xa.A11(listSubList), Ko9.A00, new C44005Kp0(c2jgA00, this, listSubList, fA01, fA012, size2, size3, i2));
        C120995n2 c120995n2 = new C120995n2(c4fk, c23186Aye, null, null, null, c29xA0Y, null, new C02(c41681s62, c77983jn, dju, 1, i2, z), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        AbstractC138016dJ.A01(c120995n2, strA0V);
        c2h4A0V.A00(c120995n2);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC36441HSw.A05(AbstractC22361AkM.A0L(null, 1)), num, 100.0f, 0);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V2.A00, 0);
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1a;
            C41780JnQ c41780JnQ = this.A04;
            c1071951tA05.A2P(AbstractC42038JuL.A03(c2h4A0V2, enumC40033Iyx, c41780JnQ != null ? c41780JnQ.A04 : null));
            c1071951tA05.A0L();
            EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A0f;
            c1071951tA05.A1J(AbstractC165637oT.A05(c2h4A0V2, AbstractC42038JuL.A01(c2h4A0V2, enumC40029Iyt)));
            c1071951tA05.A19(AbstractC165637oT.A05(c2h4A0V2, AbstractC42038JuL.A01(c2h4A0V2, enumC40029Iyt)));
            c1071951tA05.A0D();
            AbstractC22358AkJ.A1C(c1071951tA05.A01, c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
