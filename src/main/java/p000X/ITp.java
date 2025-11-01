package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ITp extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("NTFDSButtonGroupComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public ITp() {
        super("NTFDSButtonGroupComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        AbstractC93764aE.A13(c41681s6, l02, c118825ig);
        I0R i0r = new I0R(c41681s6);
        L02 l02B0l = l02.B0l(43);
        if (l02B0l != null) {
            JCL.A00(i0r, c41681s6, l02B0l, c118825ig);
        }
        L02 l02B0l2 = l02.B0l(54);
        I1B i1bA00 = l02B0l2 != null ? JCM.A00(c41681s6, l02B0l2, c118825ig) : null;
        L02 l02B0l3 = l02.B0l(55);
        I1B i1bA002 = l02B0l3 != null ? JCM.A00(c41681s6, l02B0l3, c118825ig) : null;
        I0R i0r2 = new I0R(c41681s6);
        L02 l02B0l4 = l02.B0l(44);
        if (l02B0l4 != null) {
            JCL.A00(i0r2, c41681s6, l02B0l4, c118825ig);
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        I12 i12 = new I12(c41681s6);
        if (i1bA00 == null) {
            i12.A0q(i0r);
        } else {
            i12.A01 = i1bA00;
        }
        i12.A0r(i0r2);
        if (i1bA002 != null) {
            i12.A02 = i1bA002;
        }
        AbstractC42040JuP.A0B(A02, i12, c26uA00);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
