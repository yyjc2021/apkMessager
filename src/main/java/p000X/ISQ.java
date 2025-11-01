package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;

/* loaded from: classes8.dex */
public final class ISQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public ISQ() {
        super(AbstractC22351AkC.A00(98));
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        if (-1048037474 == c89744Gn.A01) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A02;
        String str2 = this.A03;
        String str3 = this.A01;
        boolean zA0V = C24750yX.A0V(c41681s6, fbUserSession);
        C38388IJl c38388IJlA05 = IVM.A05(c41681s6);
        if (str != null && str.length() != 0) {
            c38388IJlA05.A2R(AbstractC165607oQ.A0h(c41681s6, str, C01942._name_removed__res_0x7f1f045f).A2N());
        }
        if (str3 != null && str3.length() != 0) {
            C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f047b);
            c2imA05.A1N(2132344832);
            c2imA05.A34(str3);
            c38388IJlA05.A2R(c2imA05.A2N());
        }
        if (str2 != null && str2.length() != 0) {
            AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
            anonymousClass273A0S.A1N(2132344832);
            C2IM c2imA052 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f047b);
            c2imA052.A2t(C01882._name_removed__res_0x7f19005e);
            c2imA052.A2r(2132018667);
            c2imA052.A21(AnonymousClass277.RIGHT, 2132344832);
            anonymousClass273A0S.A2O(c2imA052);
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, str2, C01942._name_removed__res_0x7f1f0478);
            c2imA0h.A2t(C01882._name_removed__res_0x7f19005e);
            c2imA0h.A2q(C01872._name_removed__res_0x7f18014e);
            c2imA0h.A2u(zA0V ? 1 : 0);
            AbstractC22354AkF.A1H(c2imA0h, c41681s6, ISQ.class, AbstractC22351AkC.A00(98), -447042192);
            anonymousClass273A0S.A2O(c2imA0h);
            c38388IJlA05.A2R(anonymousClass273A0S.A00);
        }
        c38388IJlA05.A0D();
        IVM ivm = c38388IJlA05.A00;
        C24750yX.A0C(ivm);
        return ivm;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        String str = this.A01;
        String str2 = this.A02;
        FbUserSession fbUserSession = this.A00;
        Boolean boolA0g = C18N.A0g();
        return new Object[]{str, str2, fbUserSession, boolA0g, null, null, null, this.A03, null, boolA0g};
    }
}
