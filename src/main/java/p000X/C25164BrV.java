package p000X;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BrV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25164BrV extends C1H4 {
    public final FbUserSession A00;
    public final InterfaceC30149EAj A01;
    public final BSf A02;
    public final MigColorScheme A03;
    public final InterfaceC60151UAv A04;

    public C25164BrV(FbUserSession fbUserSession, InterfaceC60151UAv interfaceC60151UAv, InterfaceC30149EAj interfaceC30149EAj, BSf bSf, MigColorScheme migColorScheme) {
        C18P.A1J(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A02 = bSf;
        this.A03 = migColorScheme;
        this.A01 = interfaceC30149EAj;
        this.A04 = interfaceC60151UAv;
    }

    private final boolean A05() {
        if (this.A02.A03 != C0RG.A00) {
            return false;
        }
        C24750yX.A0G(this.A00, 0);
        C0M4 c0m4 = AbstractC22998Av9.A00.A00;
        return C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324136150914271L) && C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324136151831781L);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c2h1;
        C64792wc c64792wc;
        C53312Zh c53312Zh;
        C2H1 c2h12;
        C1GB c25080Bq9;
        C24750yX.A0G(c479229a, 0);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C29672DwR.A00(this, 5));
        DFH dfh = (DFH) C2J4.A00(c479229a, C29672DwR.A00(function0A00, 6), new Object[]{function0A00});
        C89744Gn c89744Gn = (C89744Gn) C2J4.A00(c479229a, C29672DwR.A00(function0A00, 4), new Object[]{function0A00});
        BSf bSf = this.A02;
        if (bSf.A0A) {
            String strA08 = AbstractC480029j.A08(c479229a, 2132031256);
            if (A05()) {
                C29Y c29y = C29X.A02;
                C29X c29xA0U = AbstractC22360AkL.A0U(null, C0RG.A01, 1);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C114035Wo c114035WoA06 = C114025Wn.A06(c2h4A0V.A00);
                c114035WoA06.A2Q(this.A00);
                c114035WoA06.A2T(strA08);
                c114035WoA06.A2R(this.A03);
                AbstractC93744aC.A1E(c114035WoA06, EnumC45451zD.A04);
                c114035WoA06.A01.A01 = dfh;
                c2h4A0V.A00(c114035WoA06.A2N());
                c2h1 = C2H5.A0a(c41681s6, c2h4A0V, c29xA0U);
            } else {
                SpannableString spannableString = new SpannableString(strA08);
                MigColorScheme migColorScheme = this.A03;
                spannableString.setSpan(new ForegroundColorSpan(migColorScheme.AwF()), 0, spannableString.length(), 33);
                C29T c29t = C29T.A02;
                C29V c29v = C29V.A0B;
                C29W c29w = C29W.A02;
                C29Y c29y2 = C29X.A02;
                c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, c89744Gn, C61682qx.A00(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009)), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableString, null, spannableString, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
            }
        } else {
            c2h1 = null;
        }
        C29Y c29y3 = C29X.A02;
        MigColorScheme migColorScheme2 = this.A03;
        int iBHB = migColorScheme2.BHB();
        Integer num = C0RG.A00;
        C24532BhJ c24532BhJ = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (bSf.A0C) {
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C93934aX c93934aXA05 = C93914aV.A05(c41681s63);
            AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V2, 2132031253);
            AbstractC22357AkI.A1L(migColorScheme2, c93934aXA05, false);
            C28260DSg.A01(c93934aXA05, this, 24);
            if (!AbstractC31971Xk.A00(c41681s63.A0C)) {
                C272118f.A01(66946);
                if (C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72339631655618838L)) {
                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                    int i = AbstractC93944aY.A00;
                    C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c2h4A0V2, 2132031263);
                    c141436jZA0W.A06 = migColorScheme2;
                    AbstractC22353AkE.A1E(EnumC34131dQ.A6X, c45761zkA0O, c141436jZA0W);
                    c93934aXA05.A2W(DSI.A00(c141436jZA0W, this, 81));
                }
            }
            AbstractC22355AkG.A1L(c2h4A0V2, c93934aXA05);
        }
        C29X c29xA0T = AbstractC22360AkL.A0T(C61672qw.A00(AbstractC165637oT.A0Q(null, num, migColorScheme2.BHB(), 2), num2, 1.0f, 1), 0, AbstractC480029j.A01(c2h4A0V2));
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0Q(null, num, migColorScheme2.BHB(), 2), num2, 1.0f, 1);
        C41681s6 c41681s65 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
        UserKey userKey = bSf.A01;
        if (userKey != null) {
            FbUserSession fbUserSession = this.A00;
            C53292Zf c53292Zf = AbstractC53282Ze.A00;
            C24750yX.A0D(c53292Zf);
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            C29X c29xA01 = C61692qy.A01(null, num, C28u.CENTER, 1);
            boolean zA05 = A05();
            int i2 = C01882._name_removed__res_0x7f190061;
            if (zA05) {
                i2 = 2132344832;
            }
            c64792wc = new C64792wc(fbUserSession, C61682qx.A00(c29xA01, C0RG.A0A, 0, AbstractC480029j.A05(c2h4A0V4, i2)), c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme2, userKey, null, 0);
        } else {
            c64792wc = null;
        }
        c2h4A0V4.A00(c64792wc);
        InterfaceC78183kB interfaceC78183kB = bSf.A02;
        if (interfaceC78183kB != null) {
            FbUserSession fbUserSession2 = this.A00;
            C53292Zf c53292Zf2 = AbstractC53282Ze.A00;
            C24750yX.A0D(c53292Zf2);
            C29X c29xA012 = C61692qy.A01(null, num, C28u.CENTER, 1);
            boolean zA052 = A05();
            int i3 = C01882._name_removed__res_0x7f190061;
            if (zA052) {
                i3 = 2132344832;
            }
            C29X c29xA003 = C61682qx.A00(c29xA012, C0RG.A0A, 0, AbstractC480029j.A05(c2h4A0V4, i3));
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            c53312Zh = new C53312Zh(fbUserSession2, c29xA003, c53292Zf2, enumC53302Zg, enumC53302Zg, migColorScheme2, interfaceC78183kB, null, null, null);
        } else {
            c53312Zh = null;
        }
        c2h4A0V4.A00(c53312Zh);
        String str = bSf.A07;
        C29T c29t2 = C29T.A07;
        C29V c29v2 = C29V.A09;
        C28u c28u = C28u.CENTER;
        C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(null, num, c28u, 1), C0RG.A08, 0, true);
        long jA01 = AbstractC480029j.A01(c2h4A0V4);
        int i4 = 2132344837;
        long jA03 = AbstractC480029j.A03(c2h4A0V4);
        String str2 = bSf.A08;
        if (str2 != null && str2.length() != 0 && A05()) {
            i4 = C01882._name_removed__res_0x7f190008;
        }
        long jA05 = AbstractC480029j.A05(c2h4A0V4, i4);
        Integer num3 = C0RG.A0G;
        C29X c29xA004 = C61682qx.A00(c29xA0R, num3, 0, jA01);
        Integer num4 = C0RG.A0A;
        C29X c29xA005 = C61682qx.A00(c29xA004, num4, 0, jA03);
        Integer num5 = C0RG.A0D;
        C29X c29xA006 = C61682qx.A00(c29xA005, num5, 0, jA05);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA006, null, enumC49722Gy, c29v2, null, c29t2, migColorScheme2, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
        if (str2 == null || str2.length() == 0) {
            c2h12 = null;
        } else {
            C29T c29t3 = C29T.A02;
            c2h12 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61692qy.A01(null, num, c28u, 1), num3, 0, AbstractC480029j.A01(c2h4A0V4)), C29W.A02, enumC49722Gy, C29V.A0B, null, c29t3, migColorScheme2, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        }
        c2h4A0V4.A00(c2h12);
        Bitmap bitmap = bSf.A00;
        if (bitmap != null || bSf.A09) {
            FbUserSession fbUserSession3 = this.A00;
            boolean z = bSf.A09;
            InterfaceC60151UAv interfaceC60151UAv = this.A04;
            C24750yX.A0G(fbUserSession3, 1);
            c24532BhJ = new C24532BhJ();
            c24532BhJ.A01 = fbUserSession3;
            c24532BhJ.A03 = migColorScheme2;
            c24532BhJ.A00 = bitmap;
            c24532BhJ.A04 = z;
            c24532BhJ.A02 = interfaceC60151UAv;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2h4A0V4.A00(c24532BhJ);
        String str3 = bSf.A04;
        C29T c29t4 = C29T.A02;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61692qy.A01(null, num, c28u, 1), num3, 0, AbstractC480029j.A01(c2h4A0V4)), C29W.A02, enumC49722Gy, C29V.A0B, null, c29t4, migColorScheme2, null, str3, null, str3, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        AbstractC165627oS.A1I(c2h1, c41681s65, c2h4A0V4, c2h4A0V3, c29xA002);
        if (bSf.A0B) {
            C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            C24068BZp c24068BZpA05 = C25458Bww.A05(c2h4A0V5.A00);
            c24068BZpA05.A2Q(this.A00);
            c24068BZpA05.A2P(2132031261);
            c24068BZpA05.A01.A03 = DFH.A01(this, 100);
            c24068BZpA05.A2R(migColorScheme2);
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            AbstractC165617oR.A1G(c24068BZpA05, enumC45451zD);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
            AbstractC93744aC.A1E(c24068BZpA05, enumC45451zD2);
            c24068BZpA05.A0Y(1.0f);
            c24068BZpA05.A0X(0.0f);
            c24068BZpA05.A0i(0.0f);
            c2h4A0V5.A00(c24068BZpA05.A2N());
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22690Apq.A01(this, 5));
            String strA082 = AbstractC480029j.A08(c2h4A0V5, 2132031265);
            C29X c29xA007 = C61672qw.A00(null, C0RG.A0C, 0.0f, 0);
            long jA052 = C18O.A05(enumC45451zD);
            c25080Bq9 = AbstractC165617oR.A0J(new C25080Bq9(c49332FjA0b, C61682qx.A00(C61672qw.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA007, C0RG.A09, 0, jA052), num4, 0, C18O.A05(enumC45451zD2)), num5, 0, C18O.A05(enumC45451zD)), num2, 1.0f, 1), num, 1, AbstractC165617oR.A04()), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme2, strA082, null, true), c41681s65, c2h4A0V5, c29xA0P);
        } else {
            c25080Bq9 = new C25080Bq9(C22690Apq.A00(this, 6), AbstractC22361AkM.A0N(C61692qy.A01(null, num, c28u, 1), c2h4A0V3, num5, 2132344901, 0), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme2, AbstractC480029j.A08(c2h4A0V3, 2132031265), null, true);
        }
        AbstractC165627oS.A1I(c25080Bq9, c41681s64, c2h4A0V3, c2h4A0V2, c29xA0T);
        return C2H5.A0F(c41681s62, c2h4A0V2, c29xA00);
    }
}
