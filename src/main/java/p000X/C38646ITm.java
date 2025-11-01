package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITm */
/* loaded from: classes8.dex */
public final class C38646ITm extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A01;

    public C38646ITm() {
        super("NTSubTreeComponent");
    }

    public static IIA A05(C41681s6 c41681s6) {
        C38646ITm c38646ITm = new C38646ITm();
        IIA iia = new IIA(c38646ITm, c41681s6, 0, 0);
        iia.A03 = new String[]{"bloksContext", "templates"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        iia.A02 = bitSetA1D;
        iia.A01 = c38646ITm;
        iia.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iia;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C118825ig c118825ig = this.A00;
        List list = this.A01;
        AbstractC36939Hfp.A00(c118825ig);
        return AbstractC42003Jtb.A00(c41681s6, c118825ig, list, false, false, false);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, false, false, false, null, this.A01};
    }
}
