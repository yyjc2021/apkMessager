package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154787Kp extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C109685Cl A01;

    public C154787Kp() {
        super("SINBoxNetworkIconTileLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C109685Cl c109685Cl = this.A01;
        AbstractC93754aD.A1K(c41681s6, c109685Cl);
        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
        c57392hgA05.A2Q(c109685Cl.A01);
        c57392hgA05.A2P(c109685Cl.A00);
        c57392hgA05.A2R(c109685Cl.A02);
        return c57392hgA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
