package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IUU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44214Ksw A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A03;

    public IUU() {
        super("ScrollViewWithHeaderFooterComponent");
    }

    public static IG8 A05(C41681s6 c41681s6) {
        IUU iuu = new IUU();
        IG8 ig8 = new IG8(iuu, c41681s6, 0, 0);
        ig8.A03 = new String[]{"content", "footer", "header"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        ig8.A02 = bitSetA1D;
        ig8.A00 = iuu;
        ig8.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ig8;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 186211502595907L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        InterfaceC44214Ksw interfaceC44214Ksw;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739 && (interfaceC44214Ksw = ((IUU) c89744Gn.A00.A01).A00) != null) {
            interfaceC44214Ksw.CeO();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A03;
        C1GB c1gb2 = this.A01;
        C1GB c1gb3 = this.A02;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A14(R.attr._name_removed__res_0x7f040534);
        c26uA01.A2Q(C28u.STRETCH);
        c26uA01.A0F();
        c26uA01.A2P(c1gb);
        c26uA01.A2P(c1gb2);
        c26uA01.A2P(c1gb3);
        c26uA01.A1l(c41681s6.A0C(IUU.class, "ScrollViewWithHeaderFooterComponent"));
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A03, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        IUU iuu = (IUU) super.makeShallowCopy();
        iuu.A01 = AbstractC22356AkH.A0L(iuu.A01);
        iuu.A02 = AbstractC22356AkH.A0L(iuu.A02);
        C1GB c1gb = iuu.A03;
        iuu.A03 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return iuu;
    }
}
