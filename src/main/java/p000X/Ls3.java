package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Ls3 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public N1T A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    public Ls3() {
        super("AccountLoginSSOComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        List list = this.A03;
        MigColorScheme migColorScheme = this.A02;
        N1T n1t = this.A01;
        Preconditions.checkArgument(!list.isEmpty());
        if (list.size() > 1) {
            C46147LsI c46147LsI = new C46147LsI();
            LrG lrG = new LrG(c46147LsI, c41681s6, 0, 0);
            String[] strArr = {"accountLoginSSOComponentSpecListener", "accountModelList", "fbUserSession", "migColorScheme"};
            lrG.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            lrG.A02 = bitSetA1D;
            lrG.A01 = c46147LsI;
            lrG.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c46147LsI.A00 = fbUserSession;
            bitSetA1D.set(2);
            c46147LsI.A03 = list;
            bitSetA1D.set(1);
            c46147LsI.A02 = migColorScheme;
            bitSetA1D.set(3);
            c46147LsI.A01 = n1t;
            bitSetA1D.set(0);
            AbstractC88894Cm.A05(bitSetA1D, strArr, 4);
            lrG.A0D();
            return lrG.A01;
        }
        LsG lsG = new LsG();
        LrP lrP = new LrP(lsG, c41681s6, 0, 0);
        lrP.A03 = new String[]{"accountLoginSSOComponentSpecListener", "fbUserSession", "migColorScheme", "ssoAccountModel"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
        lrP.A02 = bitSetA1D2;
        lrP.A01 = lsG;
        lrP.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lsG.A00 = fbUserSession;
        bitSetA1D2.set(1);
        SSOAccountModel sSOAccountModel = (SSOAccountModel) list.get(0);
        LsG lsG2 = lrP.A01;
        lsG2.A02 = sSOAccountModel;
        BitSet bitSet = lrP.A02;
        bitSet.set(3);
        lsG2.A03 = migColorScheme;
        bitSet.set(2);
        lsG2.A01 = n1t;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, lrP.A03, 4);
        lrP.A0D();
        return lrP.A01;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A03, this.A00, this.A02};
    }
}
