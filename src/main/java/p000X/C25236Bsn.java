package p000X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bsn */
/* loaded from: classes6.dex */
public final class C25236Bsn extends C1H4 {
    public static final int A0J;
    public static final int A0K;
    public static final CallerContext A0L;
    public int A00;
    public int A01;
    public FbUserSession A02;
    public AbstractC36459HTy A03;
    public AbstractC27651CzM A04;
    public MigColorScheme A05;
    public MigColorScheme A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Function0 A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        A0K = (enumC45451zD.A00() * 2) + 40;
        A0J = (enumC45451zD.A00() * 2) + AbstractC22353AkE.A01() + 40;
        A0L = CallerContext.A0B("UgcEnhancedCreationAvatarComponent");
    }

    private final AnonymousClass271 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, boolean z, boolean z2) {
        C29Y c29y = C29X.A02;
        long jA0A = AbstractC22357AkI.A0A();
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0A);
        long jA05 = C18O.A05(EnumC45451zD.A04);
        Integer num2 = C0RG.A0H;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA05);
        C28u c28u = C28u.CENTER;
        Integer num3 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA002, num3, c28u, 1);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        boolean z3 = this.A0G;
        if (!z3 && z) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C22795Arn c22795Arn = new C22795Arn(EnumC34131dQ.A5V, null, null, "editImagePillId", AbstractC480029j.A08(c2h4A0V, 2132018332), "", null, null, new C22409Al9(1, this, z2), E1L.A00, 0, 0);
            C29X c29xA0c = AbstractC22362AkN.A0c(AbstractC165637oT.A0O(C61692qy.A01(null, num3, c28u, 1), num, 35.0d, 0), EnumC45451zD.A05, num2, 0);
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            FbUserSession fbUserSession2 = this.A02;
            MigColorScheme migColorScheme = this.A05;
            AbstractC22358AkJ.A1D(new Bs7(fbUserSession2, c45761zkA0O, null, c22795Arn, A07(), migColorScheme, null, null, migColorScheme.BCk(), 0, 0, 0, 6064), c41681s6, c2h4A0V2, c2h4A0V, c29xA0c);
        }
        C45761zk c45761zkA0F = AbstractC22355AkG.A0F();
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018331);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3y;
        C29967E3i c29967E3iA00 = C29967E3i.A00(this, 20);
        E1L e1l = E1L.A00;
        C22795Arn c22795Arn2 = new C22795Arn(enumC34131dQ, null, null, "createImagPillId", strA08, "", null, null, c29967E3iA00, e1l, 0, 0);
        C29X c29xA012 = C61692qy.A01(null, num3, c28u, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(35.0d);
        C29X c29xA003 = C61682qx.A00(c29xA012, num, 0, jDoubleToRawLongBits);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC22362AkN.A0c(c29xA003, enumC45451zD, num2, 0), AbstractC22352AkD.A00(enumC45451zD), 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme2 = this.A05;
        AbstractC22358AkJ.A1D(new Bs7(fbUserSession, c45761zkA0F, null, c22795Arn2, A07(), migColorScheme2, null, null, migColorScheme2.BCk(), 0, 0, 0, 6064), c41681s62, c2h4A0V3, c2h4A0V, c29xA0Q);
        if (z3) {
            C45761zk c45761zkA0F2 = AbstractC22355AkG.A0F();
            C22795Arn c22795Arn3 = new C22795Arn(EnumC34131dQ.A6j, null, null, "createImagPillId", AbstractC480029j.A08(c2h4A0V, 2132018337), "", null, null, C29967E3i.A00(this, 22), e1l, 0, 0);
            C29X c29xA0c2 = AbstractC22362AkN.A0c(C61682qx.A00(C61692qy.A01(null, num3, c28u, 1), num, 0, jDoubleToRawLongBits), enumC45451zD, num2, 0);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            MigColorScheme migColorScheme3 = this.A05;
            AbstractC22358AkJ.A1D(new Bs7(fbUserSession, c45761zkA0F2, null, c22795Arn3, A07(), migColorScheme3, null, null, migColorScheme3.BCk(), 0, 0, 0, 6064), c41681s62, c2h4A0V4, c2h4A0V, c29xA0c2);
        }
        return C2H5.A0a(c41681s6AgU, c2h4A0V, c29xA01);
    }

    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q) {
        InterfaceC162197iL c5m2;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        String str = this.A07;
        Uri uriA04 = str != null ? C0C4.A04(str) : null;
        if (this.A0F || uriA04 == null) {
            ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(this.A05.B7V());
            C24750yX.A0G(colorDrawableA06, 0);
            c5m2 = new C5M2(colorDrawableA06);
        } else {
            c5m2 = C5LL.A01(uriA04, null);
        }
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(interfaceC84623wX);
        AbstractC165607oQ.A1J(c53gA0E, AbstractC22360AkL.A05(interfaceC881248q, 20.0d));
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C53E c53eA06 = C53C.A06(c41681s6AgU);
        c53eA06.A2S(c5m2);
        c53eA06.A2R(c53fA0G);
        c53eA06.A2T(A0L);
        c53eA06.A0V(0.5625f);
        if (!this.A0F) {
            c53eA06.A2Q(this.A03);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        return C2H5.A0S(c41681s6AgU, c2h4A0V);
    }

    private final C27377Ctq A07() {
        boolean z = this.A0F;
        C29T c29t = C29T.A03;
        if (z) {
            return A08(C29V.A05, c29t, this.A05.Ak7());
        }
        return A08(C29V.A09, c29t, this.A05.B7P());
    }

    public static final C27377Ctq A08(C29V c29v, C29T c29t, int i) {
        return new C27377Ctq(null, c29v, c29t, null, null, null, 0, 0.6f, C01882._name_removed__res_0x7f19000a, C01882._name_removed__res_0x7f190019, C01882._name_removed__res_0x7f19001b, i, false, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA03;
        AnonymousClass271 anonymousClass271A0o;
        AnonymousClass271 anonymousClass271A0d;
        C2GD c2gd;
        C26T c26tA0G;
        C24750yX.A0G(c479229a, 0);
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        C29Y c29y = C29X.A02;
        int iBHB = this.A05.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A02;
        if (this.A0D) {
            int i = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V, 2132018412);
            DBA.A06(dbaA02, c2h4A0V, 2132018413);
            dbaA02.A0B(this.A05);
            c93954aZA03 = DBA.A03(dbaA02, this, 12);
        } else {
            c93954aZA03 = null;
        }
        boolean z = this.A0I;
        String strA08 = z ? AbstractC480029j.A08(c2h4A0V, 2132018350) : this.A0B;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2T(this.A05);
        c93934aXA05.A2a(false);
        c93934aXA05.A2b(z);
        c93934aXA05.A2X(strA08);
        c93934aXA05.A2P();
        C28261DSh.A03(c93934aXA05, this, 12);
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA05, c93954aZA03);
        C2HE c2heA0e = AbstractC22353AkE.A0e(this.A0I ? AbstractC165607oQ.A0Y(new IRP(null, EnumC39899Iwi.A05, null, EnumC39917Ix0.A04, EnumC39943IxQ.A03, this.A0B, this.A01, this.A00, false), c41681s62, AbstractC165627oS.A0V(c41681s62), AbstractC22362AkN.A0G(null, 7.0d, 0)) : null, c41681s62, c2h4A0V, 0);
        c2heA0e.A2p(this.A05);
        c2heA0e.A0q(100.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1C(c2heA0e, enumC45451zD);
        AbstractC93744aC.A1D(c2heA0e, enumC45451zD);
        AbstractC165607oQ.A1S(c2heA0e, c2h4A0V, 2132018335);
        c2heA0e.A2a();
        c2heA0e.A2D(true);
        c2heA0e.A2I(true);
        C29V c29v = C29V.A09;
        c2heA0e.A2n(c29v);
        c2heA0e.A2Q();
        c2heA0e.A2R();
        C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA0e, 0);
        c2heA0e2.A2p(this.A05);
        c2heA0e2.A0q(100.0f);
        AbstractC93744aC.A1D(c2heA0e2, enumC45451zD);
        AbstractC165617oR.A1C(c2heA0e2, EnumC45451zD.A07);
        AbstractC165607oQ.A1S(c2heA0e2, c2h4A0V, 2132018336);
        c2heA0e2.A2Z();
        c2heA0e2.A2D(true);
        c2heA0e2.A2I(true);
        C29V c29v2 = C29V.A0B;
        c2heA0e2.A2n(c29v2);
        c2heA0e2.A2Q();
        c2heA0e2.A2R();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e2);
        boolean zA1X = C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0U, fbUserSession), 72341650290843021L);
        boolean zA1X2 = C18N.A1X(C1CO.A05(fbUserSession), 72341650291498391L);
        int iA00 = this.A0H ? A0K : enumC45451zD.A00();
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jA05 = AbstractC22352AkD.A05(EnumC45451zD.A08.A00() + enumC45451zD.A00());
        long jA052 = C18O.A05(enumC45451zD);
        long jA053 = AbstractC22352AkD.A05(iA00);
        Integer num2 = C0RG.A0G;
        C29X c29xA002 = C61682qx.A00(c29xA01, num2, 0, jA05);
        Integer num3 = C0RG.A0A;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(c29xA002, AbstractC165607oQ.A0s(num3, 0, jA052), 0, jA053);
        Integer num4 = C0RG.A0Y;
        C29X c29xA0M = AbstractC22361AkM.A0M(c29xA0Y, AbstractC165607oQ.A0q(num4, 0.5625f, 1), num, 100.0f, 0);
        boolean z2 = this.A0F;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (z2) {
            C2H4 c2h4 = new C2H4(c41681s62, arrayListA0t);
            c2h4.A00(A06(c2h4));
            c2gd = C2GD.ABSOLUTE;
            C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num4, c2gd, 1), num, c28u, 1);
            C41681s6 c41681s63 = c2h4.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            Uri uriA0F = AbstractC93734aB.A0F(((C54652c6) C3FZ.A00).A00.A02);
            C29X c29xA012 = C61692qy.A01(AbstractC165647oU.A0P(null, num, 0, AbstractC22357AkI.A07()), num, c28u, 1);
            C41681s6 c41681s64 = c2h4A0V2.A00;
            AbstractC165627oS.A1H(new C5LK(null, uriA0F, null, null, -3355444, "ai_bot", "theme_sparkle", 1.0f, -1, true), c41681s64, AbstractC165627oS.A0V(c41681s64), c2h4A0V2, c29xA012);
            C2HE c2heA05 = C2H9.A05(c41681s64, 0);
            MigColorScheme migColorScheme = this.A05;
            c2heA05.A2p(migColorScheme);
            AbstractC165617oR.A1D(c2heA05, EnumC45451zD.A06);
            c2heA05.A2n(c29v2);
            AbstractC165607oQ.A1S(c2heA05, c2h4A0V2, 2132018333);
            c2heA05.A2b();
            c2heA05.A2Q();
            C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s64, c2h4A0V2, migColorScheme, c2heA05, 0);
            c2heA0Y.A2n(c29v2);
            AbstractC165607oQ.A1S(c2heA0Y, c2h4A0V2, 2132018334);
            c2heA0Y.A2W();
            c2heA0Y.A2Q();
            AbstractC22361AkM.A1E(c41681s63, c2h4A0V2, c2h4, c29xA0N, c2heA0Y);
            c26tA0G = AbstractC22355AkG.A0I(A05(fbUserSession, c2h4, zA1X, zA1X2), c41681s62, c2h4, c29xA0M);
        } else {
            C2H4 c2h42 = new C2H4(c41681s62, arrayListA0t);
            c2h42.A00(A06(c2h42));
            if (this.A0A == null) {
                anonymousClass271A0o = null;
            } else {
                boolean z3 = this.A0G;
                EnumC49622Gn enumC49622Gn = z3 ? this.A0E ? EnumC49622Gn.SPACE_BETWEEN : EnumC49622Gn.FLEX_START : EnumC49622Gn.FLEX_END;
                C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61672qw.A00(AbstractC165637oT.A0J(C61692qy.A01(null, num, c28u, 1), 48.0d, 0), num, 100.0f, 0), num2, 0, AbstractC22352AkD.A05(enumC45451zD.A00() * 2)), num3, 0, C18O.A05(enumC45451zD));
                C2GD c2gd2 = C2GD.ABSOLUTE;
                C29X c29xA013 = C61692qy.A01(c29xA003, num4, c2gd2, 1);
                C41681s6 c41681s65 = c2h42.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s65);
                if (z3) {
                    String str = this.A0A;
                    if (str == null) {
                        anonymousClass271A0d = null;
                    } else {
                        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str, null);
                        C53G c53gA0E = AbstractC165607oQ.A0E();
                        c53gA0E.A01(interfaceC84623wX);
                        ((HTF) c53gA0E).A05 = C53V.A05;
                        ((HTF) c53gA0E).A04 = new JZA(AbstractC165637oT.A05(c2h4A0V3, 4.0d), 0.0f, this.A05.BOc(), false);
                        c53gA0E.A0M = true;
                        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
                        C29X c29xA0H = AbstractC22362AkN.A0H(null, enumC45451zD.A00() * 2, 0);
                        C41681s6 c41681s66 = c2h4A0V3.A00;
                        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
                        C53E c53eA0L = AbstractC22360AkL.A0L(c53fA0G, interfaceC162197iLA02, c2h4A0V4);
                        c53eA0L.A0V(1.0f);
                        c53eA0L.A2T(A0L);
                        c53eA0L.A0b(100.0f);
                        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V4);
                        anonymousClass271A0d = C2H5.A0d(c41681s66, c2h4A0V4, c29xA0H);
                    }
                    c2h4A0V3.A00(anonymousClass271A0d);
                }
                if (this.A0E) {
                    Drawable drawableA09 = AbstractC22356AkH.A09(EnumC34131dQ.A2I, AbstractC93754aD.A0O(), this.A06);
                    C29X c29xA0O = AbstractC22362AkN.A0O(null, enumC45451zD.A00() * 2, 0);
                    C41681s6 c41681s67 = c2h4A0V3.A00;
                    C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s67);
                    C62O c62oA0T = AbstractC22353AkE.A0T();
                    MigColorScheme migColorScheme2 = this.A06;
                    c62oA0T.setColor(migColorScheme2.BCC());
                    c62oA0T.setStroke(1, migColorScheme2.Aw9());
                    c62oA0T.setShape(1);
                    C41681s6 c41681s68 = c2h4A0V5.A00;
                    C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c62oA0T, c41681s68, 0);
                    c49312FhA0g.A0a(48.0f);
                    c49312FhA0g.A0p(48.0f);
                    AbstractC165607oQ.A1Q(c2h4A0V5, c49312FhA0g);
                    C49312Fh c49312FhA0g2 = AbstractC165607oQ.A0g(drawableA09, c41681s68, 0);
                    c49312FhA0g2.A25(c2gd2);
                    AbstractC22357AkI.A1D(c49312FhA0g2);
                    c49312FhA0g2.A1o(c28u);
                    AbstractC165617oR.A1L(c49312FhA0g2, C29967E3i.A00(this, 21));
                    AbstractC22358AkJ.A1D(c49312FhA0g2.A2N(), c41681s67, c2h4A0V5, c2h4A0V3, c29xA0O);
                }
                anonymousClass271A0o = C2H5.A0o(c41681s65, c2h4A0V3, c29xA013, enumC49622Gn);
            }
            c2h42.A00(anonymousClass271A0o);
            long jA0A = AbstractC22357AkI.A0A();
            Integer num5 = C0RG.A0C;
            C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num5, 0, jA0A), num, c28u, 1);
            c2gd = C2GD.ABSOLUTE;
            C29X c29xA0I = AbstractC165637oT.A0I(C61692qy.A01(c29xA0N2, num4, c2gd, 1), A0J, 1);
            C41681s6 c41681s69 = c2h42.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s69);
            if (this.A0G && zA1X) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                C22795Arn c22795Arn = new C22795Arn(EnumC34131dQ.A5V, null, null, "editImagePillId", AbstractC480029j.A08(c2h4A0V6, 2132018332), "", null, null, new C22409Al9(2, this, zA1X2), E1L.A00, 0, 0);
                C29X c29xA0c = AbstractC22362AkN.A0c(AbstractC165637oT.A0O(C61692qy.A01(null, num, c28u, 1), num5, 35.0d, 0), EnumC45451zD.A04, num2, 0);
                C41681s6 c41681s610 = c2h4A0V6.A00;
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s610);
                MigColorScheme migColorScheme3 = this.A06;
                AbstractC22358AkJ.A1D(new Bs7(fbUserSession, c45761zkA0O, null, c22795Arn, A08(c29v, C29T.A03, migColorScheme3.B7P()), migColorScheme3, null, null, migColorScheme3.BCC(), migColorScheme3.BCC(), 0, 0, 5936), c41681s610, c2h4A0V7, c2h4A0V6, c29xA0c);
            }
            c2h42.A00(C2H5.A0a(c41681s69, c2h4A0V6, c29xA0I));
            c2h42.A00(A05(fbUserSession, c2h42, zA1X, zA1X2));
            c26tA0G = C2H5.A0G(c41681s62, c2h42, c29xA0M);
        }
        c2h4A0V.A00(c26tA0G);
        if (this.A0H) {
            C29X c29xA0I2 = AbstractC165637oT.A0I(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num, 100.0f, 0), num4, c2gd, 1), 0.0d, 1);
            C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s62);
            MigColorScheme migColorScheme4 = this.A05;
            boolean z4 = !this.A0F;
            AbstractC165627oS.A1I(new C25098BqR(AbstractC22360AkL.A0U(AbstractC165637oT.A0R(null, C0RG.A0F, 2, z4), C0RG.A01, 1), c29v2, DSI.A01(this, 11), EnumC94054aj.A02, migColorScheme4, AbstractC480029j.A08(c2h4A0V8, 2132018412), null, null, null, z4), c41681s62, c2h4A0V8, c2h4A0V, c29xA0I2);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
