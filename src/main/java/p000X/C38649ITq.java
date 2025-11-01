package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ITq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38649ITq extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("NTFDSButtonComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38649ITq() {
        super("NTFDSIconButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean zA0U = C24750yX.A0U(c41681s6, l02);
        JWP jwpA00 = JCT.A00(c41681s6, l02.getString(49));
        String strA06 = L02.A06(l02);
        if (jwpA00 == null || strA06 == null) {
            return null;
        }
        I0Y i0y = new I0Y(c41681s6);
        ((I17) i0y).A00 = jwpA00;
        i0y.A07 = strA06;
        Object objMo10or = L02.A01(l02, EnumC39929IxC.class, "", 54).mo10or(EnumC39929IxC.A08);
        C24750yX.A0C(objMo10or);
        EnumC39929IxC enumC39929IxC = (EnumC39929IxC) objMo10or;
        C24750yX.A0G(enumC39929IxC, zA0U ? 1 : 0);
        ((I17) i0y).A02 = enumC39929IxC;
        Object objMo10or2 = L02.A01(l02, EnumC39898Iwh.class, "", 58).mo10or(EnumC39898Iwh.A03);
        C24750yX.A0C(objMo10or2);
        i0y.A0r((EnumC39898Iwh) objMo10or2);
        i0y.A08 = !l02.getBoolean(45, zA0U);
        i0y.A06 = JCR.A00(C36597Ha8.A05(l02, c118825ig, 57));
        return i0y.A0T(A02);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
