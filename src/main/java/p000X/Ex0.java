package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class Ex0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31647EqA A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34400GPo A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public F4D A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public Ex0() {
        super("MSGRSupportInboxBlockUserActionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        User userA0f;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C31647EqA c31647EqA = this.A01;
        F4D f4d = this.A03;
        C34400GPo c34400GPo = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, migColorScheme, c31647EqA);
        C24750yX.A0G(f4d, 4);
        C24750yX.A0G(c34400GPo, 5);
        C31675Eqc c31675EqcA0w = c31647EqA.A0w().A0w();
        C31041Eg6 c31041Eg6A0w = c31675EqcA0w.A0w();
        if (c31041Eg6A0w == null || c31041Eg6A0w.A0t(-226345212) == null) {
            return new C479929i();
        }
        C31041Eg6 c31041Eg6A0w2 = c31675EqcA0w.A0w();
        C24750yX.A0F(c31041Eg6A0w2);
        boolean zA1b = ECH.A1b(c34400GPo.A01);
        boolean z = false;
        if (zA1b && c31041Eg6A0w2.A0t(-226345212) != null && (userA0f = ECI.A0f(ECH.A0f(fbUserSession), c31041Eg6A0w2.A0t(-226345212))) != null && userA0f.A02() == C2MA.FULLY_BLOCKED) {
            z = true;
        }
        boolean z2 = !z;
        C31878Euv c31878EuvA05 = C32015Exb.A05(c41681s6);
        C32015Exb c32015Exb = c31878EuvA05.A01;
        c32015Exb.A00 = fbUserSession;
        BitSet bitSet = c31878EuvA05.A02;
        bitSet.set(3);
        c32015Exb.A03 = f4d;
        bitSet.set(0);
        c32015Exb.A04 = migColorScheme;
        bitSet.set(1);
        c31878EuvA05.A2M(z2);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A16;
        C32015Exb c32015Exb2 = c31878EuvA05.A01;
        c32015Exb2.A01 = enumC34131dQ;
        BitSet bitSet2 = c31878EuvA05.A02;
        bitSet2.set(4);
        c32015Exb2.A02 = c31647EqA;
        bitSet2.set(5);
        AbstractC165617oR.A1K(c31878EuvA05, bitSet2, c31878EuvA05.A03);
        C32015Exb c32015Exb3 = c31878EuvA05.A01;
        C24750yX.A0C(c32015Exb3);
        return c32015Exb3;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, this.A00, this.A01, this.A02};
    }
}
