package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class Ex2 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33793Fvo A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31647EqA A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public F4D A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public Ex2() {
        super("MSGRSupportInboxRequestAnotherReviewActionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C31647EqA c31647EqA = this.A02;
        F4D f4d = this.A03;
        C33793Fvo c33793Fvo = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, c31647EqA);
        C24750yX.A0G(f4d, 4);
        C24750yX.A0G(c33793Fvo, 5);
        if (c31647EqA.A0w().A0w().A0L(-2026427773, C31043Eg8.class, -1238621234) == null || !C18N.A1X(C1CO.A08(), 36323607869149536L)) {
            return new C479929i();
        }
        C31878Euv c31878EuvA05 = C32015Exb.A05(c41681s6);
        C32015Exb c32015Exb = c31878EuvA05.A01;
        c32015Exb.A00 = fbUserSession;
        BitSet bitSet = c31878EuvA05.A02;
        bitSet.set(3);
        c32015Exb.A03 = f4d;
        bitSet.set(0);
        c32015Exb.A04 = migColorScheme;
        bitSet.set(1);
        c31878EuvA05.A2M(true);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3Z;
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
