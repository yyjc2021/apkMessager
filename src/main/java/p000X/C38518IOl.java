package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38518IOl extends C1H4 {
    public final C1GB A00;
    public final String A01;
    public final String A02;

    public C38518IOl(C1GB c1gb, String str, String str2) {
        this.A02 = str;
        this.A01 = str2;
        this.A00 = c1gb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43438KfT.A00);
        HV6 hv6 = new HV6(c2jgA00, 45);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        EnumC41571rt enumC41571rt = EnumC41571rt.A0f;
        C41611rx c41611rx = C41601rw.A02;
        int iA03 = c41611rx.A03(context, enumC41571rt);
        Integer numValueOf = Integer.valueOf(iA03);
        long j = AbstractC26703CiB.A04;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A29;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA0P, num, c41611rx.A03(context, enumC41571rt2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c2h4A0V, anonymousClass277, numValueOf, iA03), anonymousClass277, j);
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(null, num2, c1287664vA01, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        JWT jwt = new JWT(this.A02, null, num);
        SY2 sy2 = AbstractC165627oS.A1Y(c2jgA00) ? SY2.A5L : SY2.A5R;
        C40711JPe c40711JPe = new C40711JPe(this.A01, hv6);
        EnumC39854Ivz enumC39854Ivz = EnumC39854Ivz.A02;
        K7G k7g = new K7G();
        k7g.A00 = sy2;
        k7g.A01 = enumC39854Ivz;
        k7g.A02 = c40711JPe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(new C38565IQg(CallerContext.A08, enumC41571rt2, null, EnumC39869IwE.A03, null, k7g, null, jwt, null, null, num2, num, num, num, hv6, null, true), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            C1287564u c1287564uA0K2 = AbstractC22356AkH.A0K(c41681s62, 0);
            AbstractC22355AkG.A1B(c1287564uA0K2, AbstractC22359AkK.A0o(c1287564uA0K2, c2h4A0V, anonymousClass277, numValueOf, iA03), anonymousClass277, j);
            AbstractC165627oS.A1I(this.A00, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61692qy.A01(null, num2, c1287564uA0K2.A01(), 1));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0f);
    }
}
