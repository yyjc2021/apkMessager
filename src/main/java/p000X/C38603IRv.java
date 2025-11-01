package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.IRv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38603IRv extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38603IRv() {
        super("NTFDSToggleIconButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, l02);
        JWP jwpA00 = JCT.A00(c41681s6, l02.getString(46));
        if (jwpA00 == null) {
            return null;
        }
        I0S i0s = new I0S(c41681s6);
        i0s.A06 = C0RG.A00;
        i0s.A07 = zA0Q;
        ((AbstractC37922I0s) i0s).A02 = JIT.A00;
        ((AbstractC37922I0s) i0s).A00 = jwpA00;
        EnumC39929IxC enumC39929IxC = (EnumC39929IxC) L02.A01(l02, EnumC39929IxC.class, "", 53).mo10or(EnumC39929IxC.A08);
        if (enumC39929IxC == null) {
            ((AbstractC42040JuP) i0s).A00 = zA0Q;
            enumC39929IxC = null;
        }
        ((AbstractC37922I0s) i0s).A01 = enumC39929IxC;
        i0s.A08 = l02.getBoolean(57, false);
        ((AbstractC37922I0s) i0s).A03 = JCR.A00(C36597Ha8.A05(l02, c118825ig, l02.getBoolean(57, false) ? 61 : 62));
        String strBGC = l02.BGC(38, "");
        String strBGC2 = l02.BGC(38, "");
        ((AbstractC37922I0s) i0s).A04 = strBGC;
        ((AbstractC37922I0s) i0s).A05 = strBGC2;
        i0s.A07 = !l02.getBoolean(43, false);
        return i0s.A0T(CallerContext.A0B("NTFDSToggleIconButtonComponentSpec"));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
