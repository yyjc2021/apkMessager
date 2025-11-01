package p000X;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMK extends C1H4 {
    public C39411Iob A00;
    public JA9 A01;
    public Function0 A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        JA9 ja9 = this.A01;
        Uri uriA0F = AbstractC93734aB.A0F(ja9.A01);
        Integer num = C0RG.A00;
        C39411Iob c39411Iob = this.A00;
        Integer num2 = c39411Iob.A07;
        C29X c29xA00 = new C29X(null, null).A00(C61692qy.A01(null, C0RG.A08, "profile_photo", 2));
        HUP hupA00 = HUP.A00(c2h4A0V, this, 34);
        C18O.A1L(num, 2, num2);
        IN3 in3 = new IN3();
        in3.A00 = uriA0F;
        in3.A03 = num;
        in3.A02 = num2;
        in3.A04 = hupA00;
        in3.A05 = true;
        in3.A01 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(in3);
        long j = c39411Iob.A03;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, j), 0, c39411Iob.A01);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        String str = ja9.A00;
        Integer num3 = c39411Iob.A06;
        S2E s2e = S2E.A2G;
        long j2 = c39411Iob.A02;
        AbstractC165627oS.A1I(new C38555IPw(s2e, null, EnumC65342xb.TEXT_START, str, num3, c39411Iob.A04, j2), c41681s6, c2h4A0V2, c2h4A0V, c29xA0Y);
        return C2H5.A02(c41681s6A0N, c2h4A0V);
    }
}
