package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BuU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25306BuU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BL A01;

    public C25306BuU() {
        super("MigCheckboxAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -952092468) {
            C4AQ c4aq = c89744Gn.A00.A01;
            boolean z = ((C27090Coh) obj).A01;
            C5BL c5bl = ((C25306BuU) c4aq).A01;
            C24750yX.A0G(c5bl, 2);
            E8P e8p = c5bl.A01;
            if (e8p != null) {
                e8p.BuG(z);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C5BL c5bl = this.A01;
        AbstractC93764aE.A13(c41681s6, fbUserSession, c5bl);
        BZV bzvA05 = C25398Bvy.A05(c41681s6);
        bzvA05.A2P(fbUserSession);
        bzvA05.A2Q(c5bl.A02);
        bzvA05.A01.A05 = c5bl.A04;
        bzvA05.A2L(c5bl.A03);
        E8P e8p = c5bl.A01;
        C89744Gn c89744GnA0E = e8p != null ? c41681s6.A0E(C25306BuU.class, "MigCheckboxAccessoryLayout", -952092468) : null;
        C25398Bvy c25398Bvy = bzvA05.A01;
        c25398Bvy.A01 = c89744GnA0E;
        bzvA05.A1B(c5bl.A00);
        c25398Bvy.A04 = AnonymousClass001.A1S(e8p);
        C25398Bvy c25398BvyA2N = bzvA05.A2N();
        C24750yX.A0C(c25398BvyA2N);
        return c25398BvyA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
