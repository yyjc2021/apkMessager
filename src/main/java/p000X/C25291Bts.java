package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;

@Deprecated
/* renamed from: X.Bts, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25291Bts extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1087658x A01;

    public C25291Bts() {
        super("MigMultiLineTextInputListItemLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C1087658x c1087658x = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, c1087658x);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s6);
        c24073BZuA06.A2X(c1087658x.A05);
        c24073BZuA06.A2Z(c1087658x.A07);
        c24073BZuA06.A2Y(c1087658x.A06);
        boolean z = c1087658x.A0A;
        C25502Bxe c25502Bxe = c24073BZuA06.A01;
        c25502Bxe.A0P = z;
        c24073BZuA06.A2b(c1087658x.A0B);
        c24073BZuA06.A2P(c1087658x.A02);
        c24073BZuA06.A2R(c1087658x.A04);
        c24073BZuA06.A2Q(c1087658x.A03);
        c25502Bxe.A02 = c1087658x.A01;
        c25502Bxe.A01 = 0;
        c24073BZuA06.A2a(c1087658x.A08);
        List list = c1087658x.A09;
        if (list != null) {
            C25502Bxe c25502Bxe2 = c24073BZuA06.A01;
            if (c25502Bxe2.A0O.isEmpty()) {
                c25502Bxe2.A0O = list;
            } else {
                c25502Bxe2.A0O.addAll(list);
            }
        }
        c24073BZuA06.A0u(c1087658x.A00);
        c24073BZuA06.A0K();
        C25502Bxe c25502BxeA2N = c24073BZuA06.A2N();
        C24750yX.A0C(c25502BxeA2N);
        return c25502BxeA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
