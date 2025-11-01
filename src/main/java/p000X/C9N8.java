package p000X;

import android.net.Uri;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9N8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9N8 extends C1H4 {
    public final C44101wk A00;
    public final MigColorScheme A01;
    public final C9HW A02;
    public final Integer A03;

    public C9N8(C44101wk c44101wk, MigColorScheme migColorScheme, C9HW c9hw, Integer num) {
        AbstractC165637oT.A1P(c44101wk, migColorScheme, num);
        this.A00 = c44101wk;
        this.A01 = migColorScheme;
        this.A02 = c9hw;
        this.A03 = num;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = 0;
        Object objA00 = C2J4.A00(c479229a, C21739AZa.A00, new Object[0]);
        Object objA002 = C2J4.A00(c479229a, AZZ.A00, new Object[0]);
        C167377sO c167377sO = (C167377sO) C187658sI.A01(c479229a, this, new Object[0], 4);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C44101wk c44101wk = this.A00;
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c44101wk);
        MigColorScheme migColorScheme = this.A01;
        anonymousClass837A05.A2R(migColorScheme);
        C9HW c9hw = this.A02;
        C1GB c1gb = c9hw.A00;
        C29Y c29y = C29X.A02;
        AnonymousClass271 anonymousClass271A0j = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f1900e3);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num, 0, jA05);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c1gb);
        C56852gf c56852gfA2N = null;
        C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        long jA052 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190002);
        Integer num2 = C0RG.A0C;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(c29xA0d2, num2, 0, jA052), num, objA00);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA0T, num3, c2gd, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA01, AbstractC165607oQ.A0r(0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = c9hw.A05;
        if (str == null) {
            str = "";
        }
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                C57392hg c57392hgA05 = C56852gf.A05(c44101wk);
                c57392hgA05.A2Q(AbstractC53282Ze.A04);
                c57392hgA05.A2R(migColorScheme);
                c57392hgA05.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f19000d);
                c57392hgA05.A0G();
                c57392hgA05.A2P(uriA04);
                c56852gfA2N = c57392hgA05.A2N();
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c2h4A0V2.A00(c56852gfA2N);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c44101wk, false);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2o(C29T.A05);
        c2heA0o.A2T();
        c2heA0o.A2q(c9hw.A07);
        c2heA0o.A2g(1);
        c2heA0o.A0G();
        AbstractC165627oS.A1H(c2heA0o.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0L);
        if (c1gb != null) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C29X c29xA002 = C61672qw.A00(C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), num2, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190002)), num, 100.0f, 0);
            long jA04 = AbstractC165617oR.A04();
            C29X c29xA0T2 = AbstractC165637oT.A0T(C61682qx.A00(C61682qx.A00(c29xA002, num3, 1, jA04), C0RG.A0j, 1, jA04), num, objA002);
            C28u c28u = C28u.FLEX_END;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            C2GG c2ggA05 = C2GF.A05(c44101wk);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0P, c45761zkA0O);
            c2ggA05.A2P(migColorScheme.AYk());
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
            AbstractC165617oR.A1H(c2ggA05, enumC45451zD2);
            AbstractC165617oR.A1F(c2ggA05, enumC45451zD2);
            AbstractC165617oR.A17(c2ggA05, c2h4A0V3);
            anonymousClass271A0j = C2H5.A0j(c41681s62, c2h4A0V3, c29xA0T2, c28u);
        }
        anonymousClass837A05.A2Q(AbstractC165607oQ.A0Y(anonymousClass271A0j, c41681s6, c2h4A0V, c29xA00));
        anonymousClass837A05.A01.A0H = c9hw.A01;
        AnonymousClass835 anonymousClass835A2N = anonymousClass837A05.A2N();
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0) {
            i = 9;
        } else if (iIntValue == 1) {
            i = 8;
        } else if (iIntValue != 2) {
            if (iIntValue != 3) {
                if (iIntValue == 4) {
                    return anonymousClass835A2N;
                }
                throw C18N.A16();
            }
            i = 6;
        }
        return new C169417vu(anonymousClass835A2N, null, c167377sO.A00(i));
    }
}
