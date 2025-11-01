package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ExK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31998ExK extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36322HNx A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public C31998ExK() {
        super("SimpleUserControlBottomSheetComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 2032563062) {
            Object[] objArr = c89744Gn.A03;
            Object obj2 = objArr[0];
            boolean zA1b = AbstractC165617oR.A1b(objArr, 1);
            ThreadSummary threadSummary = (ThreadSummary) objArr[2];
            InterfaceC36411HRl interfaceC36411HRl = (InterfaceC36411HRl) objArr[3];
            AbstractC22360AkL.A1N(obj2, interfaceC36411HRl);
            C271918d c271918dA00 = C271918d.A00(100051);
            if (threadSummary != null && zA1b) {
                ((G7b) c271918dA00.get()).A00(threadSummary, AbstractC10760Rg.A0Z("tda_exposure_", interfaceC36411HRl.AYw()));
            }
            G2C g2cAsh = interfaceC36411HRl.Ash();
            if (g2cAsh != null) {
                ThreadKey threadKey = g2cAsh.A02.A0i;
                boolean zA12 = threadKey.A12();
                C273418w.A0G(g2cAsh.A01.A01);
                M4OmnipickerParam m4OmnipickerParam = new M4OmnipickerParam(GRU.A00(zA12 ? 1 : 0));
                C78643l3 c78643l3 = (C78643l3) AbstractC29061Hl.A06(g2cAsh.A00, 99855);
                FO5 fo5 = FO5.INBOX_LONG_PRESS_MENU;
                FLD fld = m4OmnipickerParam.A01;
                C24750yX.A0C(fld);
                c78643l3.A05(AbstractC33234FmA.A00(fld), fo5, FNk.START_GROUP_CREATION, threadKey);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C5D0 c5d0A02;
        User userA02;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A04;
        MigColorScheme migColorScheme = this.A03;
        InterfaceC36322HNx interfaceC36322HNx = this.A02;
        ThreadSummary threadSummary = this.A01;
        String str = this.A05;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(100051);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 49244);
        if (immutableList == null || migColorScheme == null || interfaceC36322HNx == null) {
            return null;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0K();
        if (threadSummary == null || (userA02 = ((C1072752b) c29931LmA0L.get()).A02(threadSummary.A0i)) == null) {
            z = false;
        } else {
            z = true;
            if (userA02.A0D() != zA0Q) {
            }
        }
        G7b g7b = (G7b) c271918dA00.get();
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        if (str != null) {
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
            C24750yX.A0D(interfaceC90634Ku);
            C1086258j c1086258j = new C1086258j(null, null, interfaceC90634Ku, null, migColorScheme, str, null, null, null, zA0Q ? 1 : 0, str.hashCode(), zA0Q);
            C58H c58hA05 = C58G.A05(c41681s6);
            c58hA05.A2P(c1086258j);
            c58hA05.A1q(AnonymousClass277.LEFT);
            AbstractC93744aC.A1E(c58hA05, EnumC45451zD.A05);
            c58hA05.A2D(zA0Q);
            c58hA05.A2L(str);
            c26uA01.A2P(c58hA05.A2N());
        }
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            InterfaceC36411HRl interfaceC36411HRl = (InterfaceC36411HRl) immutableList.get(i);
            int iA04 = 0;
            EnumC34131dQ enumC34131dQAs2 = interfaceC36411HRl.As2();
            if (enumC34131dQAs2 != null && enumC34131dQAs2 != EnumC34131dQ.A4X) {
                iA04 = c45761zk.A04(enumC34131dQAs2);
            }
            C5DG c5dgA00 = AbstractC113435Tt.A00(interfaceC36411HRl.getTitle());
            if (iA04 != 0) {
                c5d0A02 = C5D0.A05.A02(C41681s6.A00(c41681s6), "", iA04, interfaceC36411HRl.BK6() == EnumC1083756x.DESTRUCTIVE ? migColorScheme.Ajl() : migColorScheme.B7P());
            } else {
                c5d0A02 = null;
            }
            if (c5dgA00 == null) {
                throw AnonymousClass001.A0O();
            }
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A03(c5dgA00);
            c1083656wA0c.A05(migColorScheme);
            c1083656wA0c.A03 = c5d0A02;
            c1083656wA0c.A04(interfaceC36411HRl.BK6());
            c1083656wA0c.A04 = new C35591Gus(fbUserSession, g7b, threadSummary, interfaceC36411HRl, interfaceC36322HNx, z);
            c1083656wA0c.A0A = interfaceC36411HRl.Ajd();
            InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            AbstractC165617oR.A1D(c26uA01, enumC45451zD);
            C58H c58hA052 = C58G.A05(c41681s6);
            c58hA052.A2P(interfaceC163557keA0W);
            c58hA052.A1d(c41681s6.A0G(C31998ExK.class, "SimpleUserControlBottomSheetComponent", new Object[]{fbUserSession, Boolean.valueOf(z), threadSummary, interfaceC36411HRl}, 2032563062));
            c58hA052.A0r(i == ECF.A06(immutableList) ? AbstractC165607oQ.A02(enumC45451zD) : 0.0f);
            c26uA01.A2P(c58hA052.A2N());
            i++;
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A05, this.A04, null, this.A01};
    }
}
