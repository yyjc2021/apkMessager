package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38658ITz extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    public C38658ITz() {
        super("FDSDebugWrapperComponent");
    }

    public static IGT A05(C41681s6 c41681s6) {
        C38658ITz c38658ITz = new C38658ITz();
        IGT igt = new IGT(c38658ITz, c41681s6, 0, 0);
        igt.A03 = new String[]{"component", "name"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        igt.A02 = bitSetA1D;
        igt.A00 = c38658ITz;
        igt.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return igt;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A00;
        C24750yX.A0G(c1gb, 1);
        return c1gb;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C38658ITz c38658ITz = (C38658ITz) super.makeShallowCopy();
        c38658ITz.A00 = AbstractC93754aD.A0R(c38658ITz.A00);
        return c38658ITz;
    }
}
