package p000X;

import android.graphics.drawable.RippleDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BgB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24462BgB extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public C23956BSt A02;
    public MigColorScheme A03;
    public Function2 A04;

    /* JADX WARN: Removed duplicated region for block: B:6:0x005a  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC165637oT.A0K(AbstractC22360AkL.A0T(null, 0, C18O.A05(enumC45451zD)), AbstractC22353AkE.A0l(0, AbstractC22359AkK.A06()), 0, C18O.A05(enumC45451zD)), AbstractC22354AkF.A00(), 0);
        MigColorScheme migColorScheme = this.A03;
        RippleDrawable rippleDrawableA04 = AbstractC50172Iv.A04(20.0f, migColorScheme.BCC(), migColorScheme.BCC(), migColorScheme.BCC());
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0Q, num, rippleDrawableA04, 2);
        C23956BSt c23956BSt = this.A02;
        String str = c23956BSt.A03;
        if (str != null) {
            z = str.length() == 0;
        }
        Integer num2 = C0RG.A01;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(c29xA01, num2, 2, !z), C22403Al3.A02(this, c2h4A0V, 30), 2);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0O = AbstractC22363AkO.A0O(null, num, 32.0d, 0);
        long jA05 = C18O.A05(enumC45451zD);
        Integer num3 = C0RG.A0B;
        C29X c29xA00 = C61682qx.A00(c29xA0O, num3, 0, jA05);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        c62oA0T.setShape(1);
        c62oA0T.setColor(this.A03.BHB());
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c62oA0T, c41681s63, 0);
        AbstractC22357AkI.A1D(c49312FhA0g);
        c49312FhA0g.A0G();
        AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0g);
        EnumC34131dQ enumC34131dQ = this.A02.A00 == EnumC25995CMp.IN_REVIEW ? EnumC34131dQ.A22 : EnumC34131dQ.A1h;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
        C45761zk c45761zk = this.A01;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        c49312FhA05.A2S(c45761zk.A0B(enumC34131dQ, enumC45771zl, this.A03.B7P()));
        c49312FhA05.A0R();
        c49312FhA05.A0v(4.0f);
        c49312FhA05.A0G();
        c49312FhA05.A0a(24.0f);
        c49312FhA05.A0p(24.0f);
        AbstractC165627oS.A1I(c49312FhA05.A2N(), c41681s62, c2h4A0V3, c2h4A0V2, c29xA00);
        String str2 = c23956BSt.A02;
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            C29X c29xA0O2 = AbstractC22361AkM.A0O(AbstractC22362AkN.A0c(null, EnumC45451zD.A07, num3, 0), num2, 1);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V4, 0);
            c2heA0p.A2p(this.A03);
            c2heA0p.A2q(this.A02.A02);
            c2heA0p.A2b();
            c2heA0p.A2U();
            c2heA0p.A2R();
            AbstractC22361AkM.A1E(c41681s62, c2h4A0V4, c2h4A0V2, c29xA0O2, c2heA0p);
        }
        if (str != null && !AbstractC18130li.A0Q(str)) {
            EnumC34131dQ enumC34131dQ2 = AbstractC22357AkI.A1X(c41681s62) ? EnumC34131dQ.A1t : EnumC34131dQ.A1u;
            C2GG c2ggA05 = C2GF.A05(c41681s62);
            c2ggA05.A0G();
            c2ggA05.A2S(this.A01.A05(enumC34131dQ2, enumC45771zl));
            AbstractC22354AkF.A1C(c2ggA05, this.A03);
            c2h4A0V2.A00(AbstractC165617oR.A0C(c2ggA05));
        }
        return AbstractC165617oR.A0H(C2H5.A0a(c41681s6, c2h4A0V2, c29xA0W), c41681s6A0N, c2h4A0V);
    }
}
