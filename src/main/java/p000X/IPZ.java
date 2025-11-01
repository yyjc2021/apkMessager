package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IPZ extends C1H4 {
    public final C1GB A00;
    public final C1GB A01;
    public final C29X A02;
    public final String A03;
    public final Function0 A04;

    public IPZ(C1GB c1gb, C1GB c1gb2, C29X c29x, String str, Function0 function0) {
        this.A02 = c29x;
        this.A03 = str;
        this.A00 = c1gb;
        this.A01 = c1gb2;
        this.A04 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0Y;
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A02;
        String str = this.A03;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C1GB c1gb = this.A00;
        if (c1gb != null) {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), C0RG.A02, 0, AbstractC41565Jjh.A08);
            C41681s6 c41681s62 = c2h4A0V.A00;
            anonymousClass271A0Y = C2H5.A0Y(c41681s62, AbstractC22360AkL.A0O(c1gb, c41681s62), c29xA00);
        } else {
            anonymousClass271A0Y = null;
        }
        c2h4A0V.A00(anonymousClass271A0Y);
        C41681s6 c41681s63 = c2h4A0V.A00;
        AbstractC165627oS.A1G(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A0W, new C39688ItG(AbstractC165627oS.A0H(), AbstractC165627oS.A0F()), str, null, null, null, 0, 0, false), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V);
        C29Y c29y2 = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(null, num, 1.0f, 1), C0RG.A0C, 0.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V2.A00(this.A01);
        c2h4A0V.A00(C2H5.A0e(c41681s63, c2h4A0V2, c29xA002));
        AnonymousClass271 anonymousClass271A0f = C2H5.A0f(c41681s6, c2h4A0V, c29x);
        KKZ kkz = new KKZ(num, num, num);
        Function0 function0 = this.A04;
        if (function0 == null) {
            function0 = C43695Kjd.A00;
        }
        return AbstractC36435HSq.A16(anonymousClass271A0f, c29y2, kkz, function0, null);
    }
}
