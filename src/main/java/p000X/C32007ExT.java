package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.ExT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32007ExT extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31775EtA A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34025G0s A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34175GAv A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    public C32007ExT() {
        super("FirstActiveJoinerLobbyLayout");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "ringable_user_list_key");
        c51932RwA00.A03(C2IU.A08);
        return c51932RwA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession;
        C41681s6 c41681s62;
        C31775EtA c31775EtA;
        C34025G0s c34025G0s;
        C8JM c8jm;
        C185128nE c185128nE;
        MigColorScheme migColorScheme;
        String str;
        boolean z;
        C1GB c1gbA00;
        C32075EyZ c32075EyZ = (C32075EyZ) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession2 = this.A00;
        C31775EtA c31775EtA2 = this.A01;
        C34175GAv c34175GAv = this.A03;
        S2B s2b = this.A04;
        S2B s2b2 = this.A05;
        S2B s2b3 = this.A07;
        MigColorScheme migColorScheme2 = this.A08;
        S2B s2b4 = this.A06;
        C34025G0s c34025G0s2 = this.A02;
        boolean z2 = c32075EyZ.A00;
        C24750yX.A0G(fbUserSession2, 1);
        AbstractC22363AkO.A0u(2, c31775EtA2, s2b, s2b2, s2b3);
        C18O.A1Q(migColorScheme2, 7, c34025G0s2);
        C272118f.A01(82057);
        AnonymousClass273 anonymousClass273A00 = null;
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession2, 67152);
        String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
        C29931Lm c29931LmA0J = ECF.A0J(fbUserSession2, 66479);
        C29931Lm c29931LmA0J2 = ECF.A0J(fbUserSession2, 68187);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        boolean z3 = c31775EtA2.A0D;
        if (z2) {
            if (!z3) {
                int i = c31775EtA2.A0A ? 2130706432 : 1442840576;
                c26uA01.A15(i);
                C8JM c8jm2 = (C8JM) c29931LmA0J2.get();
                C185128nE c185128nE2 = (C185128nE) c29931LmA0L.get();
                c29931LmA0J.get();
                fbUserSession = fbUserSession2;
                c41681s62 = c41681s6;
                c31775EtA = c31775EtA2;
                c34025G0s = c34025G0s2;
                c8jm = c8jm2;
                c185128nE = c185128nE2;
                migColorScheme = migColorScheme2;
                str = str2;
                z = z2;
            }
            return AbstractC165607oQ.A0X(c26uA01, c1gbA00);
        }
        if (!z3) {
            int i2 = c31775EtA2.A0A ? 2130706432 : 1442840576;
            c26uA01.A15(i2);
            boolean zBDq = c31775EtA2.A01.BDq();
            c26uA01.A2O(GFY.A01(fbUserSession2, c41681s6, c31775EtA2, c34175GAv, s2b, s2b2, s2b4, migColorScheme2, zBDq ? c31775EtA2.A07 : null, true, false));
            if (!zBDq) {
                HRK hrk = c31775EtA2.A01;
                anonymousClass273A00 = GFY.A00(fbUserSession2, c41681s6, c31775EtA2.A04, migColorScheme2, hrk.Agz(), hrk.Awg(), c31775EtA2.A07, c31775EtA2.A06, c31775EtA2.A00, true, false, z3, c31775EtA2.A0C, false, c31775EtA2.A0A, hrk.BWa());
                anonymousClass273A00.A0K();
            }
            c26uA01.A2O(anonymousClass273A00);
            if (zBDq) {
                C31848EuN c31848EuNA05 = C32028Exo.A05(c41681s6);
                String strA09 = ((C40611px) c29931LmA0J.get()).A09();
                if (strA09 == null) {
                    throw AnonymousClass001.A0O();
                }
                c31848EuNA05.A01.A00 = strA09;
                BitSet bitSet = c31848EuNA05.A02;
                bitSet.set(0);
                c31848EuNA05.A0K();
                AbstractC88894Cm.A05(bitSet, c31848EuNA05.A03, 1);
                c31848EuNA05.A0D();
                c1gbA00 = c31848EuNA05.A01;
                C24750yX.A0C(c1gbA00);
            } else {
                C8JM c8jm3 = (C8JM) c29931LmA0J2.get();
                C185128nE c185128nE3 = (C185128nE) c29931LmA0L.get();
                c29931LmA0J.get();
                fbUserSession = fbUserSession2;
                c41681s62 = c41681s6;
                c31775EtA = c31775EtA2;
                c34025G0s = c34025G0s2;
                c8jm = c8jm3;
                c185128nE = c185128nE3;
                migColorScheme = migColorScheme2;
                str = str2;
                z = false;
            }
        }
        return AbstractC165607oQ.A0X(c26uA01, c1gbA00);
        c1gbA00 = AbstractC33264Fme.A00(fbUserSession, c41681s62, c31775EtA, c34025G0s, c8jm, c185128nE, migColorScheme, str, z);
        return AbstractC165607oQ.A0X(c26uA01, c1gbA00);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32075EyZ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32075EyZ) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A08, this.A01, this.A00, this.A05, this.A06, this.A07, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
