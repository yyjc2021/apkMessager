package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BoX */
/* loaded from: classes6.dex */
public final class C24980BoX extends C1H4 {
    public final String A00;
    public final String A01;
    public final Function2 A02;
    public final FbUserSession A03;
    public final C1GB A04;

    public C24980BoX(FbUserSession fbUserSession, C1GB c1gb, String str, String str2, Function2 function2) {
        AbstractC22361AkM.A0y(1, fbUserSession, str2, function2);
        this.A03 = fbUserSession;
        this.A04 = c1gb;
        this.A00 = str;
        this.A01 = str2;
        this.A02 = function2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29139Dnm.A00);
        HV6 hv6 = new HV6(c2jgA00, 47);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, AbstractC26703CiB.A03);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        EnumC41571rt enumC41571rt = EnumC41571rt.A0f;
        C41611rx c41611rx = C41601rw.A02;
        int iA03 = c41611rx.A03(context, enumC41571rt);
        Integer numValueOf = Integer.valueOf(iA03);
        long j = AbstractC26703CiB.A04;
        C1287564u c1287564u = new C1287564u(c41681s6);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        AbstractC22355AkG.A1B(c1287564u, AbstractC22359AkK.A0o(c1287564u, c479229a, anonymousClass277, numValueOf, iA03), anonymousClass277, j);
        C29X c29xA0P = AbstractC165637oT.A0P(C61692qy.A01(c29xA00, C0RG.A01, c1287564u.A01(), 1), C0RG.A00, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C24904BnJ(this.A00, this.A01, new HV6(this, 46)), c2h4A0V2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6A0M);
        C29X c29xA0P2 = AbstractC22361AkM.A0P(null, hv6);
        String str = AbstractC165627oS.A1Y(c2jgA00) ? "See Details" : "Hide Details";
        C41681s6 c41681s63 = c2h4A0V3.A00;
        int iA032 = c41611rx.A03(c41681s63.A0C, EnumC41571rt.A0B);
        long j2 = AbstractC26703CiB.A02;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, str, 0, iA032);
        AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, j2);
        AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c2h4A0V3, c2imA0Y, jA04);
        c2imA0Y.A39(true);
        c2imA0Y.A35(true);
        c2imA0Y.A38(false);
        c2imA0Y.A36(true);
        c2imA0Y.A1m(null);
        AbstractC165637oT.A14(null, c2h4A0V3, c29xA0P2, c2imA0Y);
        c2h4A0V2.A00(C2H5.A0T(c41681s6A0M, c2h4A0V3));
        c2h4A0V.A00(C2H5.A0p(c41681s62, c2h4A0V2, enumC49622Gn));
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            c2h4A0V.A00(this.A04);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0P);
    }
}
