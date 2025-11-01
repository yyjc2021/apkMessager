package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.Bw3 */
/* loaded from: classes6.dex */
public final class C25403Bw3 extends AbstractC63432tz {
    public static final float A01 = AbstractC22353AkE.A02();
    public static final float A02 = AbstractC165607oQ.A02(EnumC45451zD.A07);
    public static final MigColorScheme A03 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A00;

    public C25403Bw3() {
        super("JoiningCallWithBlockedUserLayout");
        this.A00 = A03;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1760520986:
            case -1118622769:
            case -1047175806:
                C24750yX.A0G(null, 1);
                throw C0RU.createAndThrow();
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C24750yX.A0I(c41681s6, null);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, null, null, null, null};
    }
}
