package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Btq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25289Btq extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BN A01;

    public C25289Btq() {
        super("MigListCheckboxAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C5BN c5bn = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, c5bn);
        C22930Au2 c22930Au2A05 = C22932Au4.A05(c41681s6);
        c22930Au2A05.A2P(fbUserSession);
        c22930Au2A05.A2S(c5bn.A02);
        c22930Au2A05.A01.A02 = null;
        c22930Au2A05.A2Q(c5bn.A00);
        c22930Au2A05.A2L(c5bn.A01);
        c22930Au2A05.A1B(0);
        return c22930Au2A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
