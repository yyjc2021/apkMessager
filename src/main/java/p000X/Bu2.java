package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* loaded from: classes6.dex */
public final class Bu2 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A02;

    public Bu2() {
        super("MigBottomSheetTitleHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A01;
        CharSequence charSequence = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1T(c2heA05, charSequence);
        c2heA05.A2Q();
        c2heA05.A0K();
        c2heA05.A2p(migColorScheme);
        AbstractC22355AkG.A1O(anonymousClass273A00, c2heA05);
        anonymousClass273A00.A2V();
        anonymousClass273A00.A2U();
        anonymousClass273A00.A0a(56.0f);
        AbstractC93744aC.A1D(anonymousClass273A00, EnumC45451zD.A03);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
