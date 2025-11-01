package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ITn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38647ITn extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("NTFDSActionTextButtonComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38647ITn() {
        super("NTFDSActionTextButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C49332Fj c49332FjA00;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean zA0U = C24750yX.A0U(c41681s6, l02);
        String string = l02.getString(48);
        if (string == null || (c49332FjA00 = JCR.A00(C36597Ha8.A05(l02, c118825ig, 54))) == null) {
            return null;
        }
        String strA06 = L02.A06(l02);
        I0V i0v = new I0V(c41681s6);
        ((I16) i0v).A05 = string;
        ((I16) i0v).A03 = c49332FjA00;
        if (strA06 != null) {
            string = strA06;
        }
        ((I16) i0v).A04 = string;
        i0v.A06 = !l02.getBoolean(43, zA0U);
        EnumC39856Iw1 enumC39856Iw1 = (EnumC39856Iw1) L02.A01(l02, EnumC39856Iw1.class, "LEVEL_2", 46).orNull();
        if (enumC39856Iw1 != null) {
            ((I16) i0v).A00 = enumC39856Iw1;
        }
        EnumC39858Iw3 enumC39858Iw3 = (EnumC39858Iw3) L02.A01(l02, EnumC39858Iw3.class, "TWO_LINES", 50).mo10or(EnumC39858Iw3.A03);
        if (enumC39858Iw3 != null) {
            ((I16) i0v).A02 = enumC39858Iw3;
        }
        return i0v.A0T(A02);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
