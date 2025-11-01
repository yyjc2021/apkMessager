package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Blz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24822Blz extends C1H4 {
    public FbUserSession A00;
    public C23953BSq A01;
    public C89744Gn A02;
    public C89744Gn A03;
    public EAE A04;
    public C26173CVz A05;
    public DAH A06;
    public MigColorScheme A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public C08Q A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29409DsA.A00);
        C08R c08rA04 = AbstractC76923hg.A04(c479229a, new E54(this, 4));
        C27096Con c27096Con = (C27096Con) C2J4.A00(c479229a, C22415AlF.A00(this, 41), new Object[]{this.A08});
        C23953BSq c23953BSq = this.A01;
        C4CK c4ck = (C4CK) C2J4.A00(c479229a, C22415AlF.A00(this, 40), new Object[]{c23953BSq});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29974E3p.A00(this, c1075453gA00, 27));
        C2JG c2jgA00 = C2JB.A00(c479229a, C29410DsB.A00);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        MigColorScheme migColorScheme = this.A07;
        BTN btn = (BTN) c23953BSq.A03;
        CLL cll = (CLL) c23953BSq.A00;
        EAE eae = this.A04;
        FbUserSession fbUserSession = this.A00;
        C22597AoG c22597AoGA00 = C22597AoG.A00(c2jgA00, 17);
        AbstractC93764aE.A0j(1, migColorScheme, btn, cll);
        C18O.A1N(eae, 4, fbUserSession);
        C24624Bin c24624Bin = new C24624Bin();
        c24624Bin.A04 = migColorScheme;
        c24624Bin.A01 = btn;
        c24624Bin.A03 = cll;
        c24624Bin.A02 = eae;
        c24624Bin.A00 = fbUserSession;
        c24624Bin.A05 = c22597AoGA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(c24624Bin, anonymousClass655A0Y, null, false);
        C22571Anq c22571Anq = (C22571Anq) c23953BSq.A04;
        if (!AbstractC22353AkE.A1a(c22571Anq.A00)) {
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
            C24750yX.A0G(function1A01, 4);
            C24394Bf5 c24394Bf5 = new C24394Bf5();
            c24394Bf5.A01 = migColorScheme;
            c24394Bf5.A00 = c22571Anq;
            c24394Bf5.A03 = zA1Y;
            c24394Bf5.A02 = function1A01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24394Bf5, anonymousClass655A0Y, null, true);
        }
        BSb bSb = (BSb) c23953BSq.A01;
        if (bSb.A08) {
            C29Y c29y = C29X.A02;
            C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
            C41681s6 c41681s62 = anonymousClass655A0Y.A00;
            AnonymousClass655.A00(AbstractC22355AkG.A0I(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null), c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0P), anonymousClass655A0Y, null, false);
        } else if (bSb.A06 && bSb.A04.isEmpty()) {
            C89744Gn c89744Gn = this.A03;
            C24750yX.A0G(c89744Gn, 2);
            C24116Bab c24116Bab = new C24116Bab();
            c24116Bab.A01 = migColorScheme;
            c24116Bab.A00 = c89744Gn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24116Bab, anonymousClass655A0Y, null, false);
        } else {
            List list = bSb.A04;
            if (list.isEmpty() || C24750yX.areEqual(bSb.A01, true)) {
                AnonymousClass655.A00(new C24994Bol(this.A02, bSb, cll, migColorScheme, this.A0A), anonymousClass655A0Y, null, false);
            } else if (cll == CLL.A05) {
                List list2 = ((BSb) this.A01.A01).A04;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list2) {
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
                boolean zAreEqual = C24750yX.areEqual(bSb.A02, true);
                C26173CVz c26173CVz = this.A05;
                C24750yX.A0G(c26173CVz, 4);
                C24515Bh2 c24515Bh2 = new C24515Bh2();
                c24515Bh2.A02 = migColorScheme;
                c24515Bh2.A03 = immutableListA0d;
                c24515Bh2.A04 = zAreEqual;
                c24515Bh2.A01 = c26173CVz;
                c24515Bh2.A00 = C273518x.A00(82999);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass655.A00(c24515Bh2, anonymousClass655A0Y, null, false);
            } else {
                AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(list), C22597AoG.A00(this, 18), new C22449Alp(1, c1075453gA00, this));
            }
        }
        if (bSb.A09) {
            C26173CVz c26173CVz2 = this.A05;
            List list3 = (List) c23953BSq.A02;
            String strA00 = AbstractC26278Can.A00(cll);
            C18Q.A0W(c26173CVz2, list3, migColorScheme);
            C24517Bh4 c24517Bh4 = new C24517Bh4();
            c24517Bh4.A01 = c26173CVz2;
            c24517Bh4.A04 = list3;
            c24517Bh4.A02 = migColorScheme;
            c24517Bh4.A03 = strA00;
            c24517Bh4.A00 = C273518x.A00(82999);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24517Bh4, anonymousClass655A0Y, null, false);
        }
        if (bSb.A07 && AbstractC22358AkJ.A0e().A08(fbUserSession)) {
            C41681s6 c41681s63 = anonymousClass655A0Y.A00;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s63);
            c2h4A0V.A00(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null));
            AnonymousClass655.A00(C2H5.A04(c41681s63, c2h4A0V), anonymousClass655A0Y, null, false);
        }
        return new C120995n2(c4fk, c4ck, null, null, null, null, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c08rA04, true, true, true, true, true, false, false);
    }
}
