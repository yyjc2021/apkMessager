package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.7Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154817Ks extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1087258t A01;

    public C154817Ks() {
        super("LargeSectionHeaderLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1087258t c1087258t = this.A01;
        C24750yX.A0H(c41681s6, 0, c1087258t);
        C26u c26uA00 = C26D.A00(c41681s6);
        AbstractC93744aC.A1D(c26uA00, EnumC45451zD.A06);
        c26uA00.A0v(EnumC45451zD.A04.A00());
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        MigColorScheme migColorScheme = c1087258t.A00;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2X();
        c2heA05.A2U();
        c2heA05.A2q(c1087258t.A02);
        c26uA00.A2P(c2heA05.A2N());
        c26uA00.A0T();
        CharSequence charSequence = c1087258t.A01;
        if (charSequence != null && charSequence.length() != 0) {
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            c2heA052.A2v(false);
            c2heA052.A2p(migColorScheme);
            c2heA052.A2W();
            c2heA052.A2V();
            c2heA052.A2q(charSequence);
            c26uA00.A2P(c2heA052.A2N());
        }
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
