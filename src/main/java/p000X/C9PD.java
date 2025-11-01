package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC142686lr A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C206649r4 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22189AhI A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C9PD() {
        super("MediaBlurOverlayComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(131090082449123L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        EnumC142686lr enumC142686lr;
        EnumC142686lr enumC142686lr2;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C9PD c9pd = (C9PD) c89744Gn.A00.A01;
            C206649r4 c206649r4 = c9pd.A02;
            InterfaceC21908AcS interfaceC21908AcS = c9pd.A01;
            C18P.A1I(c206649r4, interfaceC21908AcS);
            C199669cC c199669cC = c206649r4.A00;
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            C142676lq c142676lq = (C142676lq) c131016Ek.A01.A01.A00(C142676lq.A01);
            if (c142676lq != null && (enumC142686lr = c142676lq.A00) != null && enumC142686lr != (enumC142686lr2 = EnumC142686lr.A04)) {
                C5O2 c5o2 = c199669cC.A00;
                C130466Ca c130466Ca = (C130466Ca) c5o2.A02.get();
                if (c130466Ca == null) {
                    c130466Ca = C130466Ca.A01;
                }
                if (enumC142686lr.ordinal() == 0) {
                    enumC142686lr2 = EnumC142686lr.A03;
                }
                C61Y c61y = c5o2.A01;
                String str = ((AbstractC187088rA) c131016Ek.A00).A08;
                LinkedHashMap linkedHashMapA0x = AbstractC165637oT.A0x(c130466Ca.A00);
                if (str != null) {
                    linkedHashMapA0x.put(str, enumC142686lr2);
                }
                c61y.A00(new C130466Ca(C05A.A0A(linkedHashMapA0x)));
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC142686lr enumC142686lr = this.A00;
        String strA0O = c41681s6.A0O();
        EnumC142686lr enumC142686lr2 = this.A00;
        InterfaceC22189AhI interfaceC22189AhI = this.A03;
        boolean z = this.A04;
        C201529hL c201529hL = new C201529hL();
        c201529hL.A02 = strA0O;
        c201529hL.A00 = enumC142686lr2;
        c201529hL.A01 = interfaceC22189AhI;
        c201529hL.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1282862g c1282862gBAz = (C1282862g) c41681s6.A0N(c201529hL, strA0O, 0);
        if (c1282862gBAz == null) {
            EnumC142686lr enumC142686lr3 = this.A00;
            InterfaceC22189AhI interfaceC22189AhI2 = this.A03;
            boolean z2 = this.A04;
            C24750yX.A0H(enumC142686lr3, 1, interfaceC22189AhI2);
            int iOrdinal = enumC142686lr3.ordinal();
            c1282862gBAz = interfaceC22189AhI2.BAz(C41681s6.A00(c41681s6), z2 ? C0RG.A00 : C0RG.A0C, iOrdinal != 0 ? iOrdinal != 1 ? C0RG.A0C : C0RG.A01 : C0RG.A00);
            c41681s6.A0U(c201529hL, c1282862gBAz, strA0O, 0);
        }
        int iA04 = AbstractC93754aD.A04(enumC142686lr, c1282862gBAz, 1);
        C26u c26uA0N = AbstractC165647oU.A0N(c41681s6);
        C9PY c9py = new C9PY();
        C9JM c9jm = new C9JM(c9py, c41681s6, 0, 0);
        String[] strArr = {"ctaText", "titleText"};
        c9jm.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(iA04);
        c9jm.A02 = bitSetA1D;
        c9jm.A01 = c9py;
        c9jm.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9py.A01 = c1282862gBAz.A05;
        bitSetA1D.set(1);
        c9py.A00 = c1282862gBAz.A04;
        AbstractC93744aC.A1G(c9jm, bitSetA1D, strArr, 0, iA04);
        c26uA0N.A2P(c9jm.A01);
        AbstractC165607oQ.A1N(c26uA0N, c41681s6, C9PD.class, "MediaBlurOverlayComponent");
        if (enumC142686lr == EnumC142686lr.A02) {
            c26uA0N.A1Q(c1282862gBAz.A00);
        }
        return c26uA0N.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A04), this.A00, this.A02, this.A03, this.A01};
    }
}
