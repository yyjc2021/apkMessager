package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BvZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25373BvZ extends AbstractC63432tz {
    public static final CallerContext A01 = CallerContext.A0B("LandingPageCoverPhotoComponentSpec");
    public static final C53F A02 = AbstractC22352AkD.A0G(AbstractC165627oS.A0P());

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C28060DKf A00;

    public C25373BvZ() {
        super("LandingPageCoverPhotoComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C28060DKf c28060DKf = this.A00;
        C24750yX.A0I(c41681s6, c28060DKf);
        String str = c28060DKf.A00;
        if (str == null || str.length() == 0) {
            return null;
        }
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2T(A01);
        AbstractC22354AkF.A1G(c53eA06, str);
        c53eA06.A2R(A02);
        c53eA06.A1A(C01882._name_removed__res_0x7f190152);
        return AbstractC22352AkD.A0F(c53eA06);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
