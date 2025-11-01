package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Bs5 extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public C23953BSq A02;
    public C89744Gn A03;
    public C89744Gn A04;
    public C26173CVz A05;
    public DAH A06;
    public MigColorScheme A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public C08Q A0B;

    public static final int A05(InterfaceC30048E6l interfaceC30048E6l, int i) {
        return interfaceC30048E6l instanceof BVv ? ((BVv) interfaceC30048E6l).A01.hashCode() : interfaceC30048E6l instanceof C23976BVw ? ((C23976BVw) interfaceC30048E6l).A02.hashCode() + i : interfaceC30048E6l.hashCode();
    }

    public static final C2GM A06(EnumC81763qp enumC81763qp, InterfaceC881248q interfaceC881248q, Bs5 bs5, InterfaceC30048E6l interfaceC30048E6l, BQ3 bq3, CLL cll, InterfaceC78183kB interfaceC78183kB, CharSequence charSequence, CharSequence charSequence2, Double d, String str, int i, int i2, int i3, boolean z) {
        CKD ckd;
        C58I c58i = (C58I) C272118f.A01(82993);
        C34841eo c34841eoA0e = AbstractC22358AkJ.A0e();
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132030317);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C27650CzL c27650CzL = new C27650CzL();
        c27650CzL.A00 = i;
        c27650CzL.A06(charSequence);
        if (z) {
            c27650CzL.A03 = AbstractC22743Aqr.A01(charSequence2, 2);
            ckd = CKD.DEFAULT_WITH_INVERSE_TITLE_STYLES;
        } else {
            c27650CzL.A05(charSequence2);
            ckd = CKD.DEFAULT_WITH_LABEL_TITLE;
        }
        c27650CzL.A07 = ckd;
        if (!c34841eoA0e.A07(bs5.A00)) {
            c27650CzL.A02(AbstractC22770ArN.A00(new DSF(enumC81763qp, bs5, interfaceC30048E6l, cll, str, i2, i3, 1), bs5.A07, strA08, strA08));
        }
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(interfaceC78183kB);
        anonymousClass572.A01(AbstractC53282Ze.A0A);
        MigColorScheme migColorScheme = bs5.A07;
        anonymousClass572.A02(migColorScheme);
        c27650CzL.A01(new C5CZ(anonymousClass572.A00(), new DRU(enumC81763qp, bs5, interfaceC30048E6l, bq3, cll, str, i2, i3, 1)));
        c27650CzL.A0B.add(C57A.A09.A00(new DRO(enumC81763qp, bs5, interfaceC30048E6l, cll, str, i2, i3, 1), null));
        c27650CzL.A03(migColorScheme);
        C1GB c1gbA00 = c58i.A00(c41681s6AgU, c27650CzL.A00());
        if (c1gbA00 == null) {
            return null;
        }
        C29Y c29y = C29X.A02;
        return AbstractC22358AkJ.A0U(c1gbA00, AbstractC22360AkL.A0V(AbstractC22362AkN.A0g(null, C0RG.A0C, false), new C29740DxY(enumC81763qp, bs5, interfaceC30048E6l, cll, d, str, i2, i3)), C2GL.A00(c41681s6AgU));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24517Bh4 c24517Bh4;
        C1GB c120995n2;
        C24750yX.A0G(c479229a, 0);
        C23953BSq c23953BSq = this.A02;
        BSb bSb = (BSb) c23953BSq.A01;
        if (bSb.A09) {
            C26173CVz c26173CVz = this.A05;
            List list = (List) c23953BSq.A02;
            MigColorScheme migColorScheme = this.A07;
            String strA00 = AbstractC26278Can.A00((CLL) c23953BSq.A00);
            C18Q.A0W(c26173CVz, list, migColorScheme);
            c24517Bh4 = new C24517Bh4();
            c24517Bh4.A01 = c26173CVz;
            c24517Bh4.A04 = list;
            c24517Bh4.A02 = migColorScheme;
            c24517Bh4.A03 = strA00;
            c24517Bh4.A00 = C273518x.A00(82999);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24517Bh4 = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List<BTJ> list2 = (List) ((C22571Anq) c23953BSq.A04).A00;
        if (!list2.isEmpty()) {
            C120685mW c120685mW = new C120685mW();
            for (BTJ btj : list2) {
                c120685mW.A02(btj.A02 ? new BTS(C0RG.A01, C0RG.A00, 7) : null, (CharSequence) btj.A01);
            }
            c2h4A0V.A00(new C120725mb(null, null, EnumC44251wz.A04, null, this.A07, EnumC120715ma.A03, new DST(this, 8), c120685mW.A00(), -1, true, false, false));
        }
        if (bSb.A08) {
            C29Y c29y = C29X.A02;
            C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            c120995n2 = AbstractC22355AkG.A0I(new C24936Bnp(null, EnumC45781zm.A02, this.A07, null), c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0P);
        } else {
            CLL cll = (CLL) c23953BSq.A00;
            if (cll == CLL.A05) {
                List list3 = ((BSb) this.A02.A01).A04;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list3) {
                    if (obj instanceof BVt) {
                        arrayListA0t.add(obj);
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                for (Object obj2 : arrayListA0t) {
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.peopletab.segments.friendrequests.data.FriendRequestRowItem");
                    arrayListA1R.add(obj2);
                }
                ImmutableList immutableListA0d = C18N.A0d(arrayListA1R);
                C29Y c29y2 = C29X.A02;
                C29X c29xA0V = AbstractC22360AkL.A0V(null, C22597AoG.A00(this, 14));
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s63 = c2h4A0V.A00;
                AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s63);
                boolean zIsEmpty = immutableListA0d.isEmpty();
                MigColorScheme migColorScheme2 = this.A07;
                if (zIsEmpty) {
                    AnonymousClass655.A00(new C24994Bol(this.A03, bSb, cll, migColorScheme2, this.A0A), anonymousClass655A0Y, null, false);
                } else {
                    boolean zA1Y = C18O.A1Y(bSb.A02, true);
                    C26173CVz c26173CVz2 = this.A05;
                    C18O.A1M(migColorScheme2, 1, c26173CVz2);
                    C24515Bh2 c24515Bh2 = new C24515Bh2();
                    c24515Bh2.A02 = migColorScheme2;
                    c24515Bh2.A03 = immutableListA0d;
                    c24515Bh2.A04 = zA1Y;
                    c24515Bh2.A01 = c26173CVz2;
                    c24515Bh2.A00 = C273518x.A00(82999);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AnonymousClass655.A00(c24515Bh2, anonymousClass655A0Y, null, false);
                }
                AnonymousClass655.A00(c24517Bh4, anonymousClass655A0Y, null, false);
                if (bSb.A07 && AbstractC22358AkJ.A0e().A08(this.A00)) {
                    C41681s6 c41681s64 = anonymousClass655A0Y.A00;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
                    c2h4A0V2.A00(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme2, null));
                    AnonymousClass655.A00(C2H5.A04(c41681s64, c2h4A0V2), anonymousClass655A0Y, null, false);
                }
                c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA0V, null, AnonymousClass657.A06(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            } else if (bSb.A06 && bSb.A04.isEmpty()) {
                MigColorScheme migColorScheme3 = this.A07;
                C89744Gn c89744Gn = this.A04;
                C24750yX.A0H(migColorScheme3, 1, c89744Gn);
                C24116Bab c24116Bab = new C24116Bab();
                c24116Bab.A01 = migColorScheme3;
                c24116Bab.A00 = c89744Gn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c120995n2 = c24116Bab;
            } else {
                List list4 = bSb.A04;
                if (!list4.isEmpty() && !C18O.A1Y(bSb.A01, true)) {
                    C29Y c29y3 = C29X.A02;
                    C29X c29xA0V2 = AbstractC22360AkL.A0V(null, C22597AoG.A00(this, 16));
                    C27096Con c27096Con = new C27096Con(C22415AlF.A00(this, 39), 0);
                    E54 e54 = new E54(this, 2);
                    long jA042 = AbstractC165617oR.A04();
                    C4FK c4fk2 = C120885mr.A0S;
                    C41681s6 c41681s65 = c2h4A0V.A00;
                    AnonymousClass050 anonymousClass0502 = c41681s65.A03.A01;
                    C77983jn c77983jn2 = anonymousClass0502.A02;
                    boolean z2 = anonymousClass0502.A0Y;
                    AnonymousClass655 anonymousClass655A0Y2 = AbstractC22352AkD.A0Y(c41681s65);
                    AnonymousClass655.A02(anonymousClass655A0Y2, AbstractC12100Xa.A11(list4), C22597AoG.A00(this, 13), C22595AoE.A00(this, 16));
                    AnonymousClass655.A00(c24517Bh4, anonymousClass655A0Y2, null, false);
                    if (bSb.A07 && AbstractC22358AkJ.A0e().A08(this.A00)) {
                        C41681s6 c41681s66 = anonymousClass655A0Y2.A00;
                        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s66);
                        c2h4A0V3.A00(new C24936Bnp(null, EnumC45781zm.A02, this.A07, null));
                        AnonymousClass655.A00(C2H5.A04(c41681s66, c2h4A0V3), anonymousClass655A0Y2, null, false);
                    }
                    c120995n2 = new C120995n2(c4fk2, null, null, null, null, c29xA0V2, null, AnonymousClass657.A06(c41681s65, c77983jn2, AbstractC165617oR.A02(c2h4A0V, jA042), z2), anonymousClass655A0Y2.A01, null, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e54, true, true, true, true, true, false, false);
                } else if (c24517Bh4 == null) {
                    c120995n2 = new C24994Bol(this.A03, bSb, cll, this.A07, this.A0A);
                } else {
                    C29Y c29y4 = C29X.A02;
                    C29X c29xA0V3 = AbstractC22360AkL.A0V(null, C22597AoG.A00(this, 15));
                    E54 e542 = new E54(this, 3);
                    long jA043 = AbstractC165617oR.A04();
                    C4FK c4fk3 = C120885mr.A0S;
                    C41681s6 c41681s67 = c2h4A0V.A00;
                    AnonymousClass050 anonymousClass0503 = c41681s67.A03.A01;
                    C77983jn c77983jn3 = anonymousClass0503.A02;
                    boolean z3 = anonymousClass0503.A0Y;
                    AnonymousClass655 anonymousClass655A0Y3 = AbstractC22352AkD.A0Y(c41681s67);
                    MigColorScheme migColorScheme4 = this.A07;
                    AnonymousClass655.A00(new C24994Bol(this.A03, bSb, cll, migColorScheme4, this.A0A), anonymousClass655A0Y3, null, false);
                    AnonymousClass655.A00(c24517Bh4, anonymousClass655A0Y3, null, false);
                    if (bSb.A07 && AbstractC22358AkJ.A0e().A08(this.A00)) {
                        C41681s6 c41681s68 = anonymousClass655A0Y3.A00;
                        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s68);
                        c2h4A0V4.A00(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme4, null));
                        AnonymousClass655.A00(C2H5.A04(c41681s68, c2h4A0V4), anonymousClass655A0Y3, null, false);
                    }
                    c120995n2 = new C120995n2(c4fk3, null, null, null, null, c29xA0V3, null, AnonymousClass657.A06(c41681s67, c77983jn3, AbstractC165617oR.A02(c2h4A0V, jA043), z3), anonymousClass655A0Y3.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e542, true, true, true, true, true, false, false);
                }
            }
        }
        return AbstractC165617oR.A0H(c120995n2, c41681s6, c2h4A0V);
    }
}
