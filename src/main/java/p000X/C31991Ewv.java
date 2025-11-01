package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Ewv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31991Ewv extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31647EqA A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public F4D A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C31991Ewv() {
        super("MSGRSupportInboxCommunityStandardsActionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C31647EqA c31647EqA = this.A01;
        F4D f4d = this.A02;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, migColorScheme);
        C24750yX.A0G(c31647EqA, 3);
        C24750yX.A0G(f4d, 4);
        C31878Euv c31878EuvA05 = C32015Exb.A05(c41681s6);
        C32015Exb c32015Exb = c31878EuvA05.A01;
        c32015Exb.A00 = fbUserSession;
        BitSet bitSet = c31878EuvA05.A02;
        bitSet.set(3);
        c32015Exb.A03 = f4d;
        bitSet.set(0);
        c32015Exb.A04 = migColorScheme;
        bitSet.set(zA1a ? 1 : 0);
        c31878EuvA05.A2M(zA1a);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4U;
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
        return new Object[]{this.A02, this.A03, this.A00, this.A01};
    }
}
