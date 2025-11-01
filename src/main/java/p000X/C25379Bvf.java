package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvf */
/* loaded from: classes6.dex */
public final class C25379Bvf extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public D50 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC25909CJh A02;

    public C25379Bvf() {
        super("FDSGlimmerShape");
    }

    public static BZJ A05(C41681s6 c41681s6) {
        C25379Bvf c25379Bvf = new C25379Bvf();
        BZJ bzj = new BZJ(c25379Bvf, c41681s6, 0, 0);
        bzj.A03 = new String[]{"glimmerConfig", "shapeType"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzj.A02 = bitSetA1D;
        bzj.A00 = c25379Bvf;
        bzj.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzj;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        D50 d50 = this.A01;
        EnumC25909CJh enumC25909CJh = this.A02;
        int i = this.A00;
        C18P.A1I(d50, enumC25909CJh);
        return new C38590IRg(null, d50, enumC25909CJh, i);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A01, this.A02, C18N.A0g()};
    }
}
