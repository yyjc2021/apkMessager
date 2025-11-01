package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38651ITs extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JO9 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38651ITs() {
        super("NTRecyclerComponent");
    }

    public static II9 A05(C41681s6 c41681s6) {
        C38651ITs c38651ITs = new C38651ITs();
        II9 ii9 = new II9(c38651ITs, c41681s6, 0, 0);
        ii9.A03 = new String[]{"bloksContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        ii9.A02 = bitSetA1D;
        ii9.A01 = c38651ITs;
        ii9.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ii9;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C118825ig c118825ig = this.A02;
        AbstractC89334Eq abstractC89334Eq = this.A00;
        JO9 jo9 = this.A01;
        try {
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            AbstractC22352AkD.A1I(c41681s6);
            C38740IXd c38740IXd = new C38740IXd();
            c38740IXd.A00 = AbstractC36939Hfp.A00(c118825ig);
            c38740IXd.A03 = c118825ig;
            c38740IXd.A01 = jo9;
            c2SdA05.A2W(c38740IXd);
            c2SdA05.A2P(null);
            c2SdA05.A2a(true);
            c2SdA05.A2R(abstractC89334Eq);
            C2SX c2sx = new C2SX();
            C44261x0 c44261x0A00 = AbstractC1287864x.A00();
            c44261x0A00.A08 = false;
            AbstractC22358AkJ.A1L(new C2SW(), AbstractC36440HSv.A0P(c2sx, c44261x0A00), c2SdA05);
            return c2SdA05.A2N();
        } catch (Exception e) {
            AbstractC41934Js0.A00(c118825ig, e);
            return null;
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00, null, C18N.A0g()};
    }
}
