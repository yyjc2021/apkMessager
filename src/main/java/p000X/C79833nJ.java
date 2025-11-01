package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.3nJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79833nJ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C79833nJ() {
        super("InboxUnitFolderTitle");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A02;
        MigColorScheme migColorScheme = this.A01;
        C53122Yn c53122Yn = (C53122Yn) c41681s6.A0L(C53122Yn.class);
        C24750yX.A0G(str, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(c53122Yn, 4);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2q(str);
        c2heA05.A2o(c53122Yn.A05);
        c2heA05.A2n(c53122Yn.A01);
        return c2heA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
