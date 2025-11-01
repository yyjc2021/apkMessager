package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.Bse, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25227Bse extends C1H4 {
    public static final CallerContext A0M = CallerContext.A0B("AiBotPickerListItemComponent");
    public final int A00;
    public final int A01;
    public final long A02;
    public final Uri A03;
    public final EnumC25989CMj A04;
    public final C2ON A05;
    public final CNF A06;
    public final FbUserSession A07;
    public final CZN A08;
    public final MigColorScheme A09;
    public final Integer A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;

    public C25227Bse(Uri uri, EnumC25989CMj enumC25989CMj, C2ON c2on, CNF cnf, FbUserSession fbUserSession, CZN czn, MigColorScheme migColorScheme, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(str, 6);
        C24750yX.A0G(czn, 17);
        this.A07 = fbUserSession;
        this.A09 = migColorScheme;
        this.A00 = i;
        this.A02 = j;
        this.A03 = uri;
        this.A0H = str;
        this.A0B = str2;
        this.A0C = str3;
        this.A0L = z;
        this.A0K = z2;
        this.A0A = num;
        this.A0D = str4;
        this.A01 = i2;
        this.A06 = cnf;
        this.A05 = c2on;
        this.A0G = str5;
        this.A08 = czn;
        this.A0F = str6;
        this.A04 = enumC25989CMj;
        this.A0E = str7;
        this.A0J = z3;
        this.A0I = z4;
    }

    private final C2H9 A05(InterfaceC881248q interfaceC881248q, C29V c29v, String str) {
        if (str == null) {
            return null;
        }
        C2HE c2heA0X = AbstractC22364AkP.A0X(interfaceC881248q);
        c2heA0X.A2p(this.A09);
        c2heA0X.A2q(str);
        c2heA0X.A2W();
        c2heA0X.A2n(c29v);
        c2heA0X.A2g(this.A0L ? 2 : 1);
        c2heA0X.A2R();
        AbstractC165617oR.A1G(c2heA0X, EnumC45451zD.A09);
        return c2heA0X.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(82349);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0)), C0RG.A08, "ai_studio_list_item", 2);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        long jA053 = C18O.A05(enumC45451zD2);
        long jA054 = C18O.A05(enumC45451zD2);
        Integer num2 = C0RG.A1G;
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA01, AbstractC165607oQ.A0s(num2, 0, jA05), 0, jA053), AbstractC165607oQ.A0s(C0RG.A02, 0, jA052), 0, jA054);
        Integer num3 = C0RG.A0C;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(AbstractC165637oT.A0R(c29xA0K, num3, 2, false), num2, C22403Al3.A02(this, c273418wA00, 21), 2), num, C29967E3i.A00(this, 4));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C53F c53fA0C = AbstractC22362AkN.A0C();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A2P(this.A03);
        c53eA06.A0Z(0.0f);
        c53eA06.A0V(1.0f);
        c53eA06.A2R(c53fA0C);
        c53eA06.A2T(A0M);
        c53eA06.A0a(40.0f);
        c53eA06.A0G();
        AbstractC165617oR.A1E(c53eA06, enumC45451zD2);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        FbUserSession fbUserSession = this.A07;
        long jA06 = AbstractC22359AkK.A06();
        long jA055 = C18O.A05(enumC45451zD2);
        C29X c29xA0Q = AbstractC165647oU.A0Q(C61682qx.A00(C61682qx.A00(AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, jA055), 0, C18O.A05(enumC45451zD2)), C0RG.A0E, 0, jA06), C0RG.A0F, 0, C18O.A05(enumC45451zD2)), C0RG.A01, num3, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (this.A0K) {
            C29X c29xA00 = C61672qw.A00(null, num3, 0.0f, 1);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C2HE c2heA0X = AbstractC22364AkP.A0X(c2h4A0V3);
            c2heA0X.A2p(this.A09);
            c2heA0X.A2q(this.A0H);
            c2heA0X.A2d();
            c2heA0X.A2g(1);
            c2heA0X.A2R();
            c2heA0X.A2U();
            AbstractC165617oR.A1G(c2heA0X, EnumC45451zD.A09);
            c2h4A0V3.A00(c2heA0X.A2N());
            c1gbA2N = AbstractC165617oR.A0J(new IRE(SY2.A3C, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED, EnumC41571rt.A0A, (HTO) I1I.A0E(HTO.A00, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), null, null)), c41681s63, c2h4A0V3, c29xA00);
        } else {
            C2HE c2heA0X2 = AbstractC22364AkP.A0X(c2h4A0V2);
            c2heA0X2.A2p(this.A09);
            c2heA0X2.A2q(this.A0H);
            c2heA0X2.A2d();
            c2heA0X2.A2g(1);
            c2heA0X2.A2R();
            c2heA0X2.A2U();
            AbstractC165617oR.A1G(c2heA0X2, EnumC45451zD.A09);
            c1gbA2N = c2heA0X2.A2N();
        }
        c2h4A0V2.A00(c1gbA2N);
        String str = this.A0C;
        C29V c29v = C29V.A0B;
        c2h4A0V2.A00(A05(c2h4A0V2, c29v, str));
        C29X c29xA002 = C61672qw.A00(null, num3, 0.0f, 1);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        c2h4A0V4.A00(A05(c2h4A0V4, c29v, ((C18N.A1X(AbstractC22359AkK.A0k(AbstractC22359AkK.A0U(), fbUserSession), 72340211481580035L) && this.A04 == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED) || (this.A04 == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED && C18N.A1X(C1CO.A03(), 72340890081368175L))) ? AbstractC480029j.A08(c2h4A0V4, 2132018192) : null));
        c2h4A0V4.A00(A05(c2h4A0V4, c29v, this.A0F));
        String str2 = this.A0B;
        c2h4A0V4.A00(A05(c2h4A0V4, c29v, str2 != null ? AbstractC480029j.A09(c2h4A0V2, str2, 2132018193) : null));
        Context contextA00 = AbstractC480329m.A00(c2h4A0V4);
        Integer num4 = this.A0A;
        AbstractC165627oS.A1I(AbstractC165617oR.A0J(A05(c2h4A0V4, c29v, num4 != null ? AbstractC480029j.A09(c2h4A0V2, C0RB.A00(C18N.A0F(contextA00), num4, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false, true, false), 2132034746) : null), c41681s64, c2h4A0V4, c29xA002), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Y);
    }
}
