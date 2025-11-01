package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes6.dex */
public final class BuL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BH A00;

    public BuL() {
        super("MigSwitchAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -436306655) {
            C5BH c5bh = ((BuL) c89744Gn.A00.A01).A00;
            C24750yX.A0G(c5bh, 2);
            C27274Crm c27274Crm = c5bh.A00;
            if (c27274Crm != null) {
                c27274Crm.A02.A01();
                if (AbstractC165627oS.A1Y(c27274Crm.A01)) {
                    C24781BlK c24781BlK = c27274Crm.A03;
                    FbUserSession fbUserSession = c24781BlK.A01;
                    C27515CwX c27515CwX = (C27515CwX) AbstractC29061Hl.A06(fbUserSession, 82464);
                    AbstractC165607oQ.A1O(c27274Crm.A00.AgU());
                    c27515CwX.A01(fbUserSession, c24781BlK.A05, "OPT_IN_HUB");
                    return null;
                }
                C24781BlK c24781BlK2 = c27274Crm.A03;
                FbUserSession fbUserSession2 = c24781BlK2.A01;
                C27514CwW c27514CwW = (C27514CwW) AbstractC29061Hl.A06(fbUserSession2, 82465);
                AbstractC165607oQ.A1O(c27274Crm.A00.AgU());
                c27514CwW.A01(fbUserSession2, c24781BlK2.A05);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5BH c5bh = this.A00;
        C18O.A1K(c41681s6, 0, c5bh);
        C23982BWe c23982BWeA05 = C25381Bvh.A05(c41681s6);
        c23982BWeA05.A01.A02 = c5bh.A02;
        c23982BWeA05.A01.A01 = c5bh.A00 != null ? c41681s6.A0E(BuL.class, "MigSwitchAccessoryLayout", -436306655) : null;
        c23982BWeA05.A2L(c5bh.A01);
        c23982BWeA05.A1B(0);
        c23982BWeA05.A0D();
        C25381Bvh c25381Bvh = c23982BWeA05.A01;
        C24750yX.A0C(c25381Bvh);
        return c25381Bvh;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
