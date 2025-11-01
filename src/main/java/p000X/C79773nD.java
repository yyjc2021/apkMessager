package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.3nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79773nD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C77743jK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C77823jT A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C79773nD() {
        super("InboxUnitFolderTitleAndSnippet");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C77743jK c77743jK = this.A01;
        String str = this.A04;
        C77823jT c77823jT = this.A02;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c77743jK, 2);
        C24750yX.A0G(str, 3);
        C24750yX.A0G(c77823jT, 4);
        C24750yX.A0G(migColorScheme, 5);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C79843nK c79843nK = new C79843nK(c41681s6, new C79833nJ());
        C79833nJ c79833nJ = c79843nK.A01;
        c79833nJ.A00 = fbUserSession;
        BitSet bitSet = c79843nK.A02;
        bitSet.set(1);
        c79833nJ.A02 = str;
        bitSet.set(2);
        c79833nJ.A01 = migColorScheme;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, c79843nK.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c79843nK.A0D();
        }
        c26uA01.A2P(c79833nJ);
        C79863nM c79863nM = new C79863nM(c41681s6, new C79853nL());
        C79853nL c79853nL = c79863nM.A01;
        c79853nL.A00 = fbUserSession;
        BitSet bitSet2 = c79863nM.A02;
        bitSet2.set(1);
        c79853nL.A01 = c77743jK;
        bitSet2.set(3);
        c79853nL.A02 = c77823jT;
        bitSet2.set(2);
        c79853nL.A03 = migColorScheme;
        bitSet2.set(0);
        AbstractC88894Cm.A05(bitSet2, c79863nM.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c79863nM.A0D();
        }
        c26uA01.A2P(c79853nL);
        c26uA01.A0Y(1.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A02, this.A01, this.A04};
    }
}
