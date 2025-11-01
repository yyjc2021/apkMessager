package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EwG */
/* loaded from: classes7.dex */
public final class C31950EwG extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public G2N A02;
    public C31726ErR A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    /* JADX WARN: Removed duplicated region for block: B:119:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0242  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        String strA0P;
        String str;
        Uri uriA04;
        int i;
        String str2;
        CharSequence charSequence;
        String strA0P2;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C273418w c273418wA0c = ECF.A0c();
        C34677GdV c34677GdV = (C34677GdV) C272118f.A01(100179);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A04;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        boolean z2 = this.A0D;
        if (!z2) {
            FbUserSession fbUserSession = this.A01;
            C45661za c45661za = (C45661za) C273418w.A0D(c273418wA0c);
            boolean z3 = this.A0A;
            C24750yX.A0G(fbUserSession, 0);
            C18P.A1J(c45661za, migColorScheme);
            String strA0u = AbstractC165617oR.A0u(c41681s6, AbstractC65092x8.A01(c41681s6.A0C.getApplicationContext(), c45661za), 2132027629);
            LightColorScheme.A00();
            String str3 = "";
            if (z3 || !ECJ.A1I()) {
                strA0P2 = c41681s6.A0P(2132027631);
                str3 = strA0u;
            } else {
                strA0P2 = c41681s6.A0P(2132027632);
            }
            C1087258t c1087258t = new C1087258t();
            c1087258t.A00 = migColorScheme;
            c1087258t.A02 = strA0P2;
            c1087258t.A01 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            dbbA00.A03.add((Object) c1087258t);
        }
        C31726ErR c31726ErR = this.A03;
        C26T c26tA07 = null;
        if (c31726ErR == null || (str2 = c31726ErR.A04) == null || str2.length() == 0 || (charSequence = c31726ErR.A02) == null) {
            z = false;
        } else {
            z = true;
            if (charSequence.length() == 0) {
            }
        }
        FbUserSession fbUserSession2 = this.A01;
        G2N g2n = this.A02;
        String str4 = this.A05;
        boolean z4 = this.A0C;
        int size = this.A00;
        boolean z5 = this.A0A;
        C24750yX.A0G(fbUserSession2, 0);
        C18O.A1L(g2n, 2, str4);
        C24750yX.A0G(c34677GdV, 8);
        C27808D5i c27808D5i = new C27808D5i();
        C35431Grv.A00(c27808D5i, g2n, 6);
        c27808D5i.A01 = str4;
        if (z4) {
            c27808D5i.A05(c41681s6.A0P(2132027626), c41681s6.A0P(2132027628), "PUBLIC", !z);
        }
        boolean z6 = !z;
        c27808D5i.A05(c41681s6.A0P(2132027622), c41681s6.A0P(2132027627), "FRIENDS", z6);
        String strA0P3 = c41681s6.A0P(2132027621);
        if (c34677GdV.A02()) {
            size += c34677GdV.A08.size() - c34677GdV.A09.size();
        }
        if ("CUSTOM".equals(str4) && size > 0) {
            strA0P = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s6), size, R.plurals._name_removed__res_0x7f12008e);
        } else if (!z5) {
            int i2 = ECJ.A1I() ? 2132027620 : 2132027619;
            strA0P = c41681s6.A0P(i2);
        }
        C24750yX.A0C(strA0P);
        c27808D5i.A05(strA0P3, strA0P, "CUSTOM", z6);
        E89 e89 = c27808D5i.A00;
        if (e89 == null) {
            throw AnonymousClass001.A0R(AbstractC22351AkC.A00(368));
        }
        List<C27312CsS> list = c27808D5i.A02;
        for (C27312CsS c27312CsS : list) {
            c27312CsS.A03 = Objects.equal(c27808D5i.A01, c27312CsS.A02);
        }
        ImmutableList immutableListA0d = C18N.A0d(list);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA0d);
        int i3 = 1;
        while (c4ggA0e.hasNext()) {
            C27312CsS c27312CsS2 = (C27312CsS) c4ggA0e.next();
            Context context = dbbA00.A01.A0C;
            AbstractC165637oT.A12(context);
            C24750yX.A0F(c27312CsS2);
            builder.add((Object) DBB.A01(c27312CsS2, dbbA00, new DRR(c27312CsS2, e89, 30), AbstractC114355Yz.A00(context, i3, immutableListA0d.size())));
            i3++;
        }
        dbbA00.A03.addAll(C1C4.A01(builder));
        if (!z5 && ECJ.A1I()) {
            if (!"PUBLIC".equals(str4)) {
                i = "FRIENDS".equals(str4) ? 2132027624 : 2132027630;
            }
            String strA01 = AbstractC65092x8.A01(c41681s6.A0C.getApplicationContext(), (C45661za) C273418w.A0D(c273418wA0c));
            C24750yX.A0C(strA01);
            dbbA00.A0L(AbstractC480029j.A09(c479229a, strA01, i));
        } else if ("PUBLIC".equals(str4)) {
            dbbA00.A0C(2132027623);
        }
        dbbA00.A0B();
        if ("FRIENDS".equals(str4) || "FRIENDS_AND_CONNECTIONS".equals(str4)) {
            Gv5.A04(dbbA00, AbstractC480029j.A08(c479229a, 2132027608), g2n, 63);
        }
        if (!z2) {
            if (this.A0E) {
                String str5 = this.A06;
                E7D c57c = null;
                if (str5 == null || AbstractC18130li.A0Q(str5)) {
                    String strA0P4 = c41681s6.A0P(2132027287);
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5w;
                    EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_36;
                    EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
                    C24750yX.A0G(migColorScheme, 0);
                    c57c = new C57C(enumC34131dQ, enumC45771zl, enumC45781zm, migColorScheme, strA0P4, 0);
                    String strA08 = AbstractC480029j.A08(c479229a, 2132027606);
                    int i4 = this.A0B ? 2132027617 : 2132027618;
                    str = this.A07;
                    if (str == null) {
                        str = "";
                    }
                    Spanned spannedFromHtml = Html.fromHtml(AbstractC480029j.A09(c479229a, str, i4), 0);
                    C24750yX.A0C(spannedFromHtml);
                    boolean z7 = this.A08;
                    DBB.A03(c57c, dbbA00, new C35575Guc(2, g2n, z7), spannedFromHtml, strA08, 0L, true, z7);
                    dbbA00.A0B();
                } else {
                    try {
                        uriA04 = C0C4.A04(str5);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null) {
                        c57c = AbstractC157497a8.A01(uriA04, AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, migColorScheme, c41681s6.A0P(2132027288), 0);
                        if (c57c == null) {
                        }
                        String strA082 = AbstractC480029j.A08(c479229a, 2132027606);
                        if (this.A0B) {
                        }
                        str = this.A07;
                        if (str == null) {
                        }
                        Spanned spannedFromHtml2 = Html.fromHtml(AbstractC480029j.A09(c479229a, str, i4), 0);
                        C24750yX.A0C(spannedFromHtml2);
                        boolean z72 = this.A08;
                        DBB.A03(c57c, dbbA00, new C35575Guc(2, g2n, z72), spannedFromHtml2, strA082, 0L, true, z72);
                        dbbA00.A0B();
                    }
                    String strA0P42 = c41681s6.A0P(2132027287);
                    EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A5w;
                    EnumC45771zl enumC45771zl2 = EnumC45771zl.SIZE_36;
                    EnumC45781zm enumC45781zm2 = EnumC45781zm.A0J;
                    C24750yX.A0G(migColorScheme, 0);
                    c57c = new C57C(enumC34131dQ2, enumC45771zl2, enumC45781zm2, migColorScheme, strA0P42, 0);
                    String strA0822 = AbstractC480029j.A08(c479229a, 2132027606);
                    if (this.A0B) {
                    }
                    str = this.A07;
                    if (str == null) {
                    }
                    Spanned spannedFromHtml22 = Html.fromHtml(AbstractC480029j.A09(c479229a, str, i4), 0);
                    C24750yX.A0C(spannedFromHtml22);
                    boolean z722 = this.A08;
                    DBB.A03(c57c, dbbA00, new C35575Guc(2, g2n, z722), spannedFromHtml22, strA0822, 0L, true, z722);
                    dbbA00.A0B();
                }
            }
            Gv5.A04(dbbA00, AbstractC480029j.A08(c479229a, 2132027306), g2n, 64);
            dbbA00.A0B();
            String strA083 = AbstractC480029j.A08(c479229a, 2132027123);
            boolean z8 = this.A09;
            dbbA00.A0J(new C35575Guc(1, g2n, z8), strA083, z8);
            dbbA00.A0C(2132027122);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC165637oT.A0Q(AbstractC22361AkM.A0I(null), C0RG.A00, migColorScheme.BHB(), 2);
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        if (z) {
            C29X c29xA0Q2 = AbstractC22362AkN.A0Q(null, AbstractC22353AkE.A01(), 0);
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            int i5 = c31726ErR.A00;
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A002.A00, 0);
            c49312FhA05.A2R(i5);
            c49312FhA05.A2Q();
            c49312FhA05.A0t(AbstractC22353AkE.A02());
            c2h4A002.A00(new C25134Br1(fbUserSession2, c49312FhA05.A2N(), null, null, new DSP(c31726ErR, 7), migColorScheme, null, null, c31726ErR.A04, c31726ErR.A02, null, c31726ErR.A03, false, true));
            c26tA07 = C2H5.A07(c41681s62, c2h4A002, c29xA0Q2);
        }
        c2h4A00.A00(c26tA07);
        return DBB.A00(c41681s6, c2h4A00, c29xA0Q, dbbA00);
    }
}
