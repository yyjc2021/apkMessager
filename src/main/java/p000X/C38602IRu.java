package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.IRu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38602IRu extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38602IRu() {
        super("NTFDSContainedIconButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, l02);
        JWP jwpA00 = JCT.A00(c41681s6, l02.getString(49));
        if (jwpA00 == null) {
            return null;
        }
        C37924I0u c37924I0u = new C37924I0u(c41681s6);
        EnumC40082Izw enumC40082Izw = EnumC40082Izw.A02;
        c37924I0u.A02 = enumC40082Izw;
        c37924I0u.A01 = EnumC40081Izv.FILLED;
        c37924I0u.A08 = zA0Q;
        c37924I0u.A00 = jwpA00;
        EnumC39928IxB enumC39928IxBValueOf = EnumC39928IxB.valueOf(L02.A08(l02, "", 55));
        if (enumC39928IxBValueOf == null) {
            ((AbstractC42040JuP) c37924I0u).A00 = zA0Q;
            enumC39928IxBValueOf = null;
        }
        c37924I0u.A03 = enumC39928IxBValueOf;
        EnumC40082Izw enumC40082Izw2 = (EnumC40082Izw) L02.A01(l02, EnumC40082Izw.class, "", 58).mo10or(enumC40082Izw);
        if (enumC40082Izw2 == null) {
            ((AbstractC42040JuP) c37924I0u).A00 = zA0Q;
            enumC40082Izw2 = null;
        }
        c37924I0u.A02 = enumC40082Izw2;
        c37924I0u.A05 = JCR.A00(l02.getBoolean(44, false) ? null : C36597Ha8.A05(l02, c118825ig, 56));
        c37924I0u.A06 = L02.A06(l02);
        c37924I0u.A08 = !l02.getBoolean(44, false);
        c37924I0u.A07 = l02.getString(50);
        return c37924I0u.A0T(CallerContext.A0B("NTFDSContainedIconButtonComponentSpec"));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
