package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ITt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38652ITt extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("DismissBannerBottomSheetHeaderComponentSpec.class");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C38652ITt() {
        super("DismissBannerBottomSheetHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A02;
        String str2 = this.A01;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        if (str == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = str;
        i14A08.A04 = EnumC40022Iym.A0F;
        i14A08.A0o(true);
        C28u c28u = C28u.CENTER;
        i14A08.A89(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        i14A08.A0t(anonymousClass277, 24.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        i14A08.A0t(anonymousClass2772, 16.0f);
        AbstractC42040JuP.A0N(i14A08, C41921Jrm.A00());
        CallerContext callerContext = CallerContext.A08;
        AbstractC42040JuP.A0B(callerContext, i14A08, c26uA01);
        I14 i14A082 = AbstractC42040JuP.A08(c41681s6, 0);
        if (str2 == null) {
            ((AbstractC42040JuP) i14A082).A00 = true;
        }
        i14A082.A06 = str2;
        i14A082.A04 = EnumC40022Iym.A04;
        i14A082.A89(c28u);
        i14A082.A0t(anonymousClass277, 24.0f);
        i14A082.A0t(AnonymousClass277.VERTICAL, 10.0f);
        i14A082.A0t(anonymousClass2772, 16.0f);
        i14A082.A0s(anonymousClass2772, 4.0f);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A03();
        AbstractC42040JuP.A0K(EnumC41571rt.A1D, i14A082, c41921JrmA00);
        AbstractC42040JuP.A0B(callerContext, i14A082, c26uA01);
        C24750yX.A0G(c41681s6, 0);
        C37912I0f c37912I0f = new C37912I0f(c41681s6);
        c37912I0f.A0e(anonymousClass277, 20.0f);
        c37912I0f.A0e(anonymousClass2772, 7.0f);
        AbstractC42040JuP.A0B(A03, c37912I0f, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
