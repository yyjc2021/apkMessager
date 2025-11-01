package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154797Kq extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BU A01;

    public C154797Kq() {
        super("TextLabelAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5BU c5bu = this.A01;
        C24750yX.A0H(c41681s6, 0, c5bu);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2q(c5bu.A04);
        c2heA05.A2o(c5bu.A02);
        c2heA05.A2n(c5bu.A01);
        c2heA05.A2p(c5bu.A03);
        c2heA05.A1E(c5bu.A00);
        c2heA05.A0U(1.0f);
        return c2heA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
