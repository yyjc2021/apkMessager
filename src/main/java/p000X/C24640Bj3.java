package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bj3 */
/* loaded from: classes6.dex */
public final class C24640Bj3 extends C1H4 {
    public FbUserSession A00;
    public C27096Con A01;
    public E8B A02;
    public C27622Cyn A03;
    public D9E A04;
    public MigColorScheme A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        EnumC34121dP enumC34121dP;
        String strA08;
        List listA07;
        List listA072;
        int iOrdinal;
        C24140Baz c24140Baz;
        C24750yX.A0G(c479229a, 0);
        D9E d9e = this.A04;
        CKC ckc = (CKC) AbstractC41083Jbs.A00(d9e.A05, c479229a);
        if (ckc == null) {
            ckc = CKC.A03;
        }
        List listA0f = AbstractC22364AkP.A0f(d9e.A03, c479229a);
        List list = (List) AbstractC41083Jbs.A01(d9e.A04, c479229a, C29480DtJ.A00, new Object[]{listA0f});
        EnumC25947CKt enumC25947CKt = (EnumC25947CKt) AbstractC41083Jbs.A00(d9e.A01, c479229a);
        if (enumC25947CKt == null) {
            enumC25947CKt = EnumC25947CKt.A02;
        }
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29481DtK.A00);
        MigColorScheme migColorScheme = this.A05;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        int iA05 = AbstractC22359AkK.A05(list);
        CKC ckc2 = CKC.A06;
        if (ckc == ckc2) {
            enumC34121dP = EnumC34121dP.A03;
            strA08 = AbstractC22355AkG.A0t(c2h4A0V, iA05, 2132025384);
        } else {
            enumC34121dP = EnumC34121dP.A02;
            strA08 = this.A04.A0E;
            if (strA08 == null) {
                strA08 = AbstractC480029j.A08(c2h4A0V, 2132025377);
            }
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        MigColorScheme migColorScheme2 = this.A05;
        c93934aXA05.A2T(migColorScheme2);
        c93934aXA05.A2a(false);
        c93934aXA05.A2X(strA08);
        c93934aXA05.A2U(enumC34121dP);
        C28260DSg.A01(c93934aXA05, this, 47);
        D9E d9e2 = this.A04;
        if (d9e2.A0I) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c2h4A0V, 2132025378);
            c141436jZA0W.A00(this.A05);
            AbstractC22353AkE.A1E(EnumC34131dQ.A2o, c45761zkA0O, c141436jZA0W);
            if (ckc != CKC.A04) {
                boolean z = ckc == ckc2;
                c141436jZA0W.A09 = z;
                listA072 = C24750yX.A07(AbstractC22354AkF.A0m(new DS7(18, ckc, c2h4A0V, this), c141436jZA0W));
                if (ckc == ckc2) {
                    C141436jZ c141436jZA0W2 = AbstractC22363AkO.A0W(c2h4A0V, 2132025380);
                    MigColorScheme migColorScheme3 = this.A05;
                    c141436jZA0W2.A00(migColorScheme3);
                    AbstractC22353AkE.A1E(EnumC34131dQ.A2q, c45761zkA0O, c141436jZA0W2);
                    if (iA05 > 0) {
                        long j = iA05;
                        D9E d9e3 = this.A04;
                        C273418w.A0G(d9e3.A0B);
                        boolean z2 = j <= C18N.A0B(C1CO.A0B(d9e3.A06, 0), 36605327660490331L);
                        c141436jZA0W2.A09 = z2;
                        C114015Wm c114015WmA00 = DSI.A00(c141436jZA0W2, this, 92);
                        C141436jZ c141436jZA0W3 = AbstractC22363AkO.A0W(c2h4A0V, 2132025365);
                        c141436jZA0W3.A00(migColorScheme3);
                        c141436jZA0W3.A00 = c45761zkA0O.A01();
                        c141436jZA0W3.A09 = iA05 > 0;
                        listA07 = AbstractC16250gj.A1H(c114015WmA00, DSI.A00(c141436jZA0W3, this, 93));
                        Long l = d9e2.A0D;
                        if (l != null && l.longValue() >= 0) {
                            listA072 = AbstractC12100Xa.A0e(listA072, listA07);
                        }
                    }
                }
            }
            c93934aXA05.A2Y(listA072);
            AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
            String strA082 = AbstractC480029j.A08(c2h4A0V, enumC25947CKt.labelId);
            C58H c58hA05 = C58G.A05(c41681s62);
            C27552CxL c27552CxL = new C27552CxL();
            MigColorScheme migColorScheme4 = this.A05;
            C24750yX.A0G(migColorScheme4, 0);
            c27552CxL.A04 = migColorScheme4;
            c27552CxL.A07 = strA082;
            c27552CxL.A06 = AbstractC480029j.A08(c2h4A0V, 2132025388);
            c27552CxL.A08 = AbstractC165627oS.A1Y(c2jgA0T);
            c27552CxL.A03 = new ViewOnClickListenerC27922DEv(10, fbUserSession, c2jgA0T, this, c2h4A0V);
            AbstractC22359AkK.A1L(c2h4A0V, c27552CxL.A00(), c58hA05);
            iOrdinal = ckc.ordinal();
            if (iOrdinal != 1) {
                C24750yX.A0G(fbUserSession, 1);
                C24140Baz c24140Baz2 = new C24140Baz();
                c24140Baz2.A00 = fbUserSession;
                c24140Baz2.A01 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24140Baz = c24140Baz2;
            } else if (iOrdinal != 0) {
                List list2 = list == null ? C17700kr.A00 : list;
                Integer num2 = ckc == ckc2 ? C0RG.A01 : num;
                E8B e8b = this.A02;
                C27096Con c27096Con = this.A01;
                boolean z3 = d9e.A0I;
                C24750yX.A0G(fbUserSession, 1);
                AbstractC93754aD.A1M(e8b, num2);
                C24774BlD c24774BlD = new C24774BlD();
                c24774BlD.A01 = fbUserSession;
                c24774BlD.A00 = 3;
                c24774BlD.A06 = listA0f;
                c24774BlD.A04 = migColorScheme;
                c24774BlD.A03 = e8b;
                c24774BlD.A05 = num2;
                c24774BlD.A07 = list2;
                c24774BlD.A02 = c27096Con;
                c24774BlD.A08 = z3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24140Baz = c24774BlD;
            } else {
                C24750yX.A0G(fbUserSession, 1);
                C24139Bay c24139Bay = new C24139Bay();
                c24139Bay.A00 = fbUserSession;
                c24139Bay.A01 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24140Baz = c24139Bay;
            }
            c2h4A0V.A00(c24140Baz);
            if (ckc == ckc2 && !d9e.A0I) {
                boolean zA1b = list != null ? AbstractC165607oQ.A1b(list) : false;
                C28u c28u = C28u.CENTER;
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
                C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22361AkM.A0I(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0s(C0RG.A0j, 1, AbstractC165617oR.A04()), num, 0)), C0RG.A0C, 2, false);
                MigColorScheme migColorScheme5 = this.A05;
                C29X c29xA0M = AbstractC22363AkO.A0M(AbstractC165637oT.A0Q(c29xA0R, num, migColorScheme5.BHB(), 2), EnumC45451zD.A08, 0);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                EnumC34141dR enumC34141dR = EnumC34141dR.A1L;
                C2JK c2jk = C2JK.SIZE_32;
                String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132025380);
                C4VK c4vk = new C4VK(AbstractC480029j.A08(c2h4A0V2, 2132025379));
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29975E3q.A01(this, 36));
                Integer num3 = C0RG.A0F;
                Boolean boolValueOf = Boolean.valueOf(zA1b);
                C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num3, boolValueOf, 2), num, c28u, 1);
                EnumC79033lr enumC79033lr = EnumC79033lr.A02;
                EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
                c2h4A0V2.A00(new C79043ls(enumC34141dR, c2jk, c49332FjA0b, null, c29xA0N, null, null, enumC45781zm, enumC79033lr, c4vk, migColorScheme5, strA083, zA1b));
                c2h4A0V2.A00(new C79043ls(EnumC34141dR.A3f, c2jk, AbstractC165607oQ.A0b(C29975E3q.A01(this, 37)), null, AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num3, boolValueOf, 2), num, c28u, 1), null, null, enumC45781zm, enumC79033lr, new C4VK(AbstractC480029j.A08(c2h4A0V2, 2132025364)), migColorScheme5, AbstractC480029j.A08(c2h4A0V2, 2132025365), zA1b));
                c2h4A0V.A00(C2H5.A0l(c41681s62, c2h4A0V2, c29xA0M, c28u, enumC49622Gn));
            }
            return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
        }
        int i2 = AbstractC93944aY.A00;
        DBA dba = new DBA(null);
        dba.A0B(migColorScheme2);
        dba.A05 = C18O.A1W(ckc, CKC.A04);
        DBA.A06(dba, c2h4A0V, 2132025382);
        listA07 = C24750yX.A07(DBA.A03(dba, this, 94));
        listA072 = listA07;
        c93934aXA05.A2Y(listA072);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        String strA0822 = AbstractC480029j.A08(c2h4A0V, enumC25947CKt.labelId);
        C58H c58hA052 = C58G.A05(c41681s62);
        C27552CxL c27552CxL2 = new C27552CxL();
        MigColorScheme migColorScheme42 = this.A05;
        C24750yX.A0G(migColorScheme42, 0);
        c27552CxL2.A04 = migColorScheme42;
        c27552CxL2.A07 = strA0822;
        c27552CxL2.A06 = AbstractC480029j.A08(c2h4A0V, 2132025388);
        c27552CxL2.A08 = AbstractC165627oS.A1Y(c2jgA0T);
        c27552CxL2.A03 = new ViewOnClickListenerC27922DEv(10, fbUserSession, c2jgA0T, this, c2h4A0V);
        AbstractC22359AkK.A1L(c2h4A0V, c27552CxL2.A00(), c58hA052);
        iOrdinal = ckc.ordinal();
        if (iOrdinal != 1) {
        }
        c2h4A0V.A00(c24140Baz);
        if (ckc == ckc2) {
            if (list != null) {
            }
            C28u c28u2 = C28u.CENTER;
            EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.SPACE_AROUND;
            C29X c29xA0R2 = AbstractC165637oT.A0R(AbstractC22361AkM.A0I(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0s(C0RG.A0j, 1, AbstractC165617oR.A04()), num, 0)), C0RG.A0C, 2, false);
            MigColorScheme migColorScheme52 = this.A05;
            C29X c29xA0M2 = AbstractC22363AkO.A0M(AbstractC165637oT.A0Q(c29xA0R2, num, migColorScheme52.BHB(), 2), EnumC45451zD.A08, 0);
            C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s62);
            EnumC34141dR enumC34141dR2 = EnumC34141dR.A1L;
            C2JK c2jk2 = C2JK.SIZE_32;
            String strA0832 = AbstractC480029j.A08(c2h4A0V22, 2132025380);
            C4VK c4vk2 = new C4VK(AbstractC480029j.A08(c2h4A0V22, 2132025379));
            C49332Fj c49332FjA0b2 = AbstractC165607oQ.A0b(C29975E3q.A01(this, 36));
            Integer num32 = C0RG.A0F;
            Boolean boolValueOf2 = Boolean.valueOf(zA1b);
            C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num32, boolValueOf2, 2), num, c28u2, 1);
            EnumC79033lr enumC79033lr2 = EnumC79033lr.A02;
            EnumC45781zm enumC45781zm2 = EnumC45781zm.A0J;
            c2h4A0V22.A00(new C79043ls(enumC34141dR2, c2jk2, c49332FjA0b2, null, c29xA0N2, null, null, enumC45781zm2, enumC79033lr2, c4vk2, migColorScheme52, strA0832, zA1b));
            c2h4A0V22.A00(new C79043ls(EnumC34141dR.A3f, c2jk2, AbstractC165607oQ.A0b(C29975E3q.A01(this, 37)), null, AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num32, boolValueOf2, 2), num, c28u2, 1), null, null, enumC45781zm2, enumC79033lr2, new C4VK(AbstractC480029j.A08(c2h4A0V22, 2132025364)), migColorScheme52, AbstractC480029j.A08(c2h4A0V22, 2132025365), zA1b));
            c2h4A0V.A00(C2H5.A0l(c41681s62, c2h4A0V22, c29xA0M2, c28u2, enumC49622Gn2));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
