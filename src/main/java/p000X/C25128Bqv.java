package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25128Bqv extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public C57162hE A05;
    public MigColorScheme A06;
    public String A07;
    public String A08;
    public List A09;
    public Function0 A0A;
    public Function1 A0B;
    public boolean A0C;

    public static final String A05(int i, int i2, int i3) {
        return AbstractC12100Xa.A0b("\n", "", "", new C066307b(0, i2 - 1), new C22373AkZ(AbstractC12100Xa.A0b(" ", "", "", new C066307b(0, i3 - 1), new C22373AkZ(AbstractC18140lj.A0X("#", i), 20), -1), 19), -1);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        C1GB c1gbA0F;
        char cCodePointAt;
        String str;
        int i = 0;
        C24750yX.A0G(c479229a, 0);
        int i2 = this.A02;
        if (i2 < 1) {
            throw AnonymousClass001.A0P("block number should be greater than and equal to 1");
        }
        int i3 = this.A03;
        if (i3 < 1) {
            throw AnonymousClass001.A0P("row number should be greater than and equal to 1");
        }
        int i4 = this.A01;
        if (i4 < 1) {
            throw AnonymousClass001.A0P("column number should be greater than and equal to 1");
        }
        boolean z = this.A0C;
        if (!z && ((str = this.A07) == null || str.length() != i3 * i4 * i2)) {
            throw C18N.A0k();
        }
        int iA00 = AbstractC22359AkK.A00(c479229a, C29671DwQ.A00(this, 4), new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29671DwQ.A00(this, 5), new Object[]{this.A05});
        List list = (List) C2J4.A00(c479229a, C29671DwQ.A00(this, 6), new Object[0]);
        C29X c29xA0U = C29X.A02;
        String str2 = this.A08;
        if (str2 != null) {
            c29xA0U = AbstractC165637oT.A0U(null, str2, 0);
        }
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A1G, C29966E3h.A00(this, 24), 2);
        if (c29xA0U == c29xA0U) {
            c29xA0U = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA0U, c61692qyA0t);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A06;
        if (str2 == null || str2.length() == 0) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            c2heA0p.A27("EncryptedBackupsRecoveryCodeLayout-tapToCopy-title");
            c2heA0p.A2p(migColorScheme);
            c2heA0p.A2q(str2);
            c2heA0p.A0G();
            c2heA0p.A2Z();
            c2heA0p.A2V();
            c2heA0p.A0r(10.0f);
            c2h9A2N = c2heA0p.A2N();
        }
        c2h4A0V.A00(c2h9A2N);
        if (z) {
            int i5 = this.A00;
            List list2 = this.A09;
            String str3 = this.A07;
            String strA05 = A05(i2, i3, i4);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s62);
            c24060BZhA05.A2Q(fbUserSession);
            c24060BZhA05.A27("EncryptedBackupsRecoveryCodeLayout-code");
            c24060BZhA05.A1m(c57162hE);
            if (str3 == null) {
                str3 = "";
            }
            C24750yX.A0G(strA05, 1);
            String strA00 = D0Q.A00(str3, iA00, 0);
            int iA06 = AbstractC22358AkJ.A06(strA00);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int length = strA05.length();
            for (int i6 = 0; i6 < length; i6++) {
                if (((char) strA05.codePointAt(i6)) != '#') {
                    cCodePointAt = (char) strA05.codePointAt(i6);
                } else if (i < iA06) {
                    sbA0k.append((char) strA00.codePointAt(i));
                    i++;
                } else {
                    cCodePointAt = '-';
                }
                sbA0k.append(cCodePointAt);
            }
            String strA03 = C24750yX.A03(sbA0k);
            C25508Bxk c25508Bxk = c24060BZhA05.A01;
            c25508Bxk.A0R = strA03;
            c25508Bxk.A0a = true;
            c25508Bxk.A0X = true;
            c24060BZhA05.A0G();
            c24060BZhA05.A2R(migColorScheme);
            c24060BZhA05.A01.A04 = i5;
            c24060BZhA05.A2S(list2);
            C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
            c25508Bxk2.A01 = 17;
            c25508Bxk2.A0Z = true;
            String strA052 = A05(i2, i3, i4);
            C24750yX.A0G(strA052, 2);
            C42137JyI c42137JyI = new C42137JyI();
            c42137JyI.A00 = c41681s62;
            c42137JyI.A01 = strA052;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c24060BZhA05.A2P(c42137JyI);
            c24060BZhA05.A01.A0D = AbstractC165607oQ.A0b(C29979E3u.A00(fbUserSession, c57162hE, this, c2h4A0V, 27));
            AbstractC22355AkG.A1H(c24060BZhA05, new C22563Ani(iA00, 7, c2h4A0V, c57162hE));
            c24060BZhA05.A01.A0F = AbstractC165607oQ.A0b(C29966E3h.A00(this, 23));
            c1gbA0F = c24060BZhA05.A2N();
            C24750yX.A0C(c1gbA0F);
        } else {
            C41681s6 c41681s63 = c2h4A0V.A00;
            AbstractC165607oQ.A09(c41681s63).getDisplayMetrics();
            Resources resources = c41681s63.A0E.A02;
            resources.getDisplayMetrics();
            resources.getDisplayMetrics();
            C28u c28u = C28u.CENTER;
            Integer num = C0RG.A00;
            C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            int i7 = 0;
            do {
                int i8 = i7 * i4 * i2;
                C41681s6 c41681s64 = c2h4A0V2.A00;
                C2GK c2gkA05 = C2GI.A05(c41681s64);
                c2gkA05.A2O(9.0f);
                int i9 = 0;
                do {
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                    int i10 = 0;
                    do {
                        int i11 = i8 + i10;
                        c2h4A0V3.A00(new C33P(fbUserSession, AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(C0RG.A0D, StringFormatUtil.formatStrLocaleSafe("recoverycode_idx_%d", Integer.valueOf(i11)), 2), num, c28u, 1), C29V.A07, migColorScheme, (CharSequence) list.get(i11), 16.0f, 0.0f, 1.0f));
                        i10++;
                    } while (i10 < i2);
                    c2gkA05.A2P(C2H5.A0V(c41681s64, c2h4A0V3));
                    i9++;
                } while (i9 < i4);
                C29X c29xA0K = AbstractC22362AkN.A0K(AbstractC165637oT.A0P(null, num, 0), 8.0d, 0);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                c2gkA05.A0D();
                AbstractC22358AkJ.A1D(c2gkA05.A01, c41681s64, c2h4A0V4, c2h4A0V2, c29xA0K);
                i7++;
            } while (i7 < i3);
            c1gbA0F = C2H5.A0F(c41681s63, c2h4A0V2, c29xA01);
        }
        return AbstractC165607oQ.A0Y(c1gbA0F, c41681s6, c2h4A0V, c29xA0d);
    }
}
