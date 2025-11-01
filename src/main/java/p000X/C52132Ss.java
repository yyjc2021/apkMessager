package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Ss */
/* loaded from: classes2.dex */
public final class C52132Ss {
    public final C52142St A00 = (C52142St) C272118f.A01(16793);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A00(FbUserSession fbUserSession, C41681s6 c41681s6, C44791xx c44791xx, C52132Ss c52132Ss, InterfaceC881948z interfaceC881948z, C2SJ c2sj, InterfaceC90114Ij interfaceC90114Ij, C4DP c4dp, AbstractC127115ys abstractC127115ys, C2QP c2qp, MigColorScheme migColorScheme, boolean z, boolean z2) {
        C33L c33l;
        BitSet bitSet;
        String[] strArr;
        int i;
        C124945uP c124945uP;
        C124945uP c124945uP2;
        C52162Sv c52162Sv;
        C24750yX.A0I(c41681s6, fbUserSession);
        C24750yX.A0G(c2sj, 2);
        C24750yX.A0G(migColorScheme, 8);
        switch (c2sj.A00) {
            case 0:
                C124955uQ c124955uQ = new C124955uQ(c41681s6, new C124945uP());
                C124945uP c124945uP3 = c124955uQ.A01;
                c124945uP3.A00 = fbUserSession;
                BitSet bitSet2 = c124955uQ.A02;
                bitSet2.set(0);
                C78453ki c78453ki = c2sj.A02;
                if (c78453ki == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c124945uP3.A03 = c78453ki;
                bitSet2.set(3);
                c124945uP3.A01 = c44791xx;
                bitSet2.set(1);
                c124945uP3.A06 = c2qp;
                bitSet2.set(2);
                c124945uP3.A02 = interfaceC881948z;
                c124945uP3.A04 = interfaceC90114Ij;
                c124945uP3.A07 = migColorScheme;
                bitSet2.set(4);
                c124945uP3.A05 = abstractC127115ys;
                c124945uP3.A09 = z;
                c124945uP3.A08 = z2;
                AbstractC88894Cm.A04(bitSet2, c124955uQ.A03);
                C18Q.A0O(c124955uQ);
                c124945uP = c124945uP3;
                if (C18N.A0Q(c52132Ss.A00.A00).Ac7(AbstractC124965uR.A00, false)) {
                    AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                    anonymousClass273A00.A2F(false);
                    anonymousClass273A00.A2P(c124945uP3);
                    long j = C33O.A04;
                    RankingLoggingItem rankingLoggingItem = c78453ki.A02;
                    if (rankingLoggingItem == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C33O c33o = new C33O();
                    c33o.A00 = fbUserSession;
                    c33o.A02 = migColorScheme;
                    c33o.A01 = rankingLoggingItem;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass273A00.A2P(c33o);
                    return anonymousClass273A00.A00;
                }
                return c124945uP;
            case 1:
            case 4:
            case 9:
            case 12:
            default:
                throw C18P.A0d(c2sj, "Unknown item type for model: ", AnonymousClass001.A0k());
            case 2:
            case 3:
                return null;
            case 5:
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A0p(80.0f);
                anonymousClass273A01.A2V();
                C29Y c29y = C29X.A02;
                anonymousClass273A01.A2P(new C24936Bnp(C61682qx.A00(null, C0RG.A0D, 0, Double.doubleToRawLongBits(16.0d)), EnumC45781zm.A02, migColorScheme, null));
                return anonymousClass273A01.A00;
            case 6:
                C56512ft c56512ft = c2sj.A06;
                if (c56512ft == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c44791xx.A03(c56512ft);
                C2m3 c2m3 = new C2m3(c41681s6, new C57722iF());
                C57722iF c57722iF = c2m3.A01;
                c57722iF.A00 = fbUserSession;
                bitSet = c2m3.A02;
                bitSet.set(2);
                c57722iF.A06 = migColorScheme;
                bitSet.set(1);
                c57722iF.A02 = interfaceC90114Ij;
                bitSet.set(0);
                c57722iF.A03 = c56512ft;
                bitSet.set(4);
                c57722iF.A01 = c44791xx;
                bitSet.set(3);
                c57722iF.A05 = c2qp;
                bitSet.set(5);
                c57722iF.A04 = abstractC127115ys;
                strArr = c2m3.A03;
                i = 6;
                c52162Sv = c2m3;
                c124945uP2 = c57722iF;
                AbstractC88894Cm.A05(bitSet, strArr, i);
                c124945uP = c124945uP2;
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c52162Sv.A0D();
                    return c124945uP2;
                }
                return c124945uP;
            case 7:
                C33L c33l2 = new C33L();
                c33l2.A00 = migColorScheme;
                c33l = c33l2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c33l;
            case 8:
                C35801gd c35801gd = c2sj.A04;
                if (c35801gd == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c44791xx.A03(c35801gd);
                C52162Sv c52162Sv2 = new C52162Sv(c41681s6, new C52152Su());
                C52152Su c52152Su = c52162Sv2.A01;
                c52152Su.A00 = fbUserSession;
                bitSet = c52162Sv2.A02;
                bitSet.set(1);
                c52152Su.A03 = c35801gd;
                bitSet.set(4);
                c52152Su.A01 = c44791xx;
                bitSet.set(2);
                c52152Su.A05 = c2qp;
                bitSet.set(3);
                c52152Su.A06 = migColorScheme;
                bitSet.set(5);
                c52152Su.A02 = interfaceC881948z;
                bitSet.set(0);
                c52152Su.A04 = interfaceC90114Ij;
                bitSet.set(6);
                strArr = c52162Sv2.A03;
                i = 7;
                c52162Sv = c52162Sv2;
                c124945uP2 = c52152Su;
                AbstractC88894Cm.A05(bitSet, strArr, i);
                c124945uP = c124945uP2;
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                }
                return c124945uP;
            case 10:
                C78063jw c78063jw = c2sj.A01;
                if (c78063jw == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C33F c33f = new C33F();
                c33f.A03 = migColorScheme;
                c33f.A00 = fbUserSession;
                c33f.A01 = c78063jw;
                c33f.A02 = interfaceC881948z;
                c33l = c33f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c33l;
            case 11:
                throw AnonymousClass001.A0P("Required value was null.");
            case 13:
                C78073jx c78073jx = c2sj.A05;
                if (c78073jx == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C33G c33g = new C33G();
                c33g.A00 = fbUserSession;
                c33g.A02 = c78073jx;
                c33g.A03 = migColorScheme;
                c33g.A01 = interfaceC881948z;
                c33l = c33g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c33l;
            case 14:
                C78483kl c78483kl = c2sj.A03;
                if (c78483kl == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C24562Bhn c24562Bhn = new C24562Bhn();
                c24562Bhn.A00 = fbUserSession;
                c24562Bhn.A02 = c78483kl;
                c24562Bhn.A01 = interfaceC881948z;
                c24562Bhn.A04 = migColorScheme;
                c24562Bhn.A03 = c2qp;
                c33l = c24562Bhn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c33l;
            case 15:
                C78463kj c78463kj = c2sj.A07;
                if (c78463kj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C25000Bor c25000Bor = new C25000Bor();
                c25000Bor.A00 = fbUserSession;
                c25000Bor.A02 = c78463kj;
                c25000Bor.A01 = c4dp;
                c25000Bor.A04 = migColorScheme;
                c25000Bor.A03 = c2qp;
                c33l = c25000Bor;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c33l;
            case 16:
                C78473kk c78473kk = c2sj.A08;
                if (c78473kk == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C25001Bos c25001Bos = new C25001Bos();
                c25001Bos.A00 = fbUserSession;
                c25001Bos.A02 = c78473kk;
                c25001Bos.A01 = c4dp;
                c25001Bos.A04 = migColorScheme;
                c25001Bos.A03 = c2qp;
                c33l = c25001Bos;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c33l;
        }
    }
}
