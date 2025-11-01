package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.favicon.MigFaviconColorMapping;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.Buh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25319Buh extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27270Cri A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25319Buh() {
        super("CustomerFeedbackStarRatingItem");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        int iA07 = AbstractC22360AkL.A07(c89744Gn.A03);
        C27270Cri c27270Cri = ((C25319Buh) c4aq).A02;
        C24750yX.A0G(c27270Cri, 1);
        C25496BxY.A07(c27270Cri.A01, c27270Cri.A02, c27270Cri.A03, iA07, AnonymousClass001.A1P(iA07, c27270Cri.A00));
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        U9Q u9q;
        U9Q u9q2;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        boolean z = this.A04;
        int i = this.A00;
        AbstractC93764aE.A13(c41681s6, fbUserSession, migColorScheme);
        C140516hm c140516hmA05 = C140506hl.A05(c41681s6);
        c140516hmA05.A2P(fbUserSession);
        AbstractC22357AkI.A1F(c140516hmA05);
        c140516hmA05.A2R(migColorScheme);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A73;
        if (z) {
            u9q = MigFaviconColorMapping.A0H;
            u9q2 = MigFaviconColorMapping.A09;
        } else {
            u9q = EnumC45781zm.A0J;
            u9q2 = EnumC44601xd.A09;
        }
        c140516hmA05.A2Q(C83J.A00(enumC34131dQ, u9q, u9q2));
        c140516hmA05.A1a(c41681s6.A0F(C25319Buh.class, "CustomerFeedbackStarRatingItem", AnonymousClass001.A1Z(i)));
        c140516hmA05.A2L(AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s6), i + 1, R.plurals._name_removed__res_0x7f12002f));
        return c140516hmA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, Integer.valueOf(this.A00), Boolean.valueOf(this.A04), this.A02};
    }
}
