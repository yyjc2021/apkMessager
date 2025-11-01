package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Bjt */
/* loaded from: classes6.dex */
public final class C24692Bjt extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public C27169Cq0 A02;
    public C8OF A03;
    public MigColorScheme A04;
    public C1726884q A05;
    public C7z8 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0o;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29454Dst.A00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Object objA00 = c2jgA00.A00();
        C22819AsD c22819AsD = new C22819AsD(c2jgA00, 7);
        EnumC25961CLh[] enumC25961CLhArrValues = EnumC25961CLh.values();
        ArrayList<EnumC25961CLh> arrayListA0t = AnonymousClass001.A0t();
        for (EnumC25961CLh enumC25961CLh : enumC25961CLhArrValues) {
            if (AnonymousClass001.A1U(enumC25961CLh.killSwitch.invoke(this.A03, this.A00))) {
                arrayListA0t.add(enumC25961CLh);
            }
        }
        if (arrayListA0t.size() < 2) {
            anonymousClass271A0o = null;
        } else {
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_EVENLY;
            C29Y c29y = C29X.A02;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(28.0d);
            Integer num = C0RG.A0C;
            C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
            Integer num2 = C0RG.A00;
            C29X c29xA0P = AbstractC165637oT.A0P(c29xA00, num2, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            long jA05 = C18O.A05(enumC45451zD);
            Integer num3 = C0RG.A06;
            C29X c29xA0G = AbstractC22362AkN.A0G(C61682qx.A00(c29xA0P, num3, 0, jA05), AbstractC22353AkE.A02(), 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            for (EnumC25961CLh enumC25961CLh2 : arrayListA0t) {
                boolean zA1W = C18O.A1W(enumC25961CLh2, objA00);
                C29X c29xA0c = AbstractC22362AkN.A0c(C61682qx.A00(null, num, 0, jDoubleToRawLongBits), enumC45451zD, num3, 0);
                int iBCk = zA1W ? this.A04.BCk() : 0;
                C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0F(AbstractC22362AkN.A0d(C61692qy.A01(c29xA0c, num2, AbstractC50172Iv.A04(C0CS.A00(AbstractC480329m.A00(c2h4A0V2), 16.0f), iBCk, this.A04.BCk(), iBCk), 2), c2h4A0V2, enumC25961CLh2.contentDescription, 0)), new C29707Dx0(42, enumC25961CLh2, c22819AsD), 2);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                MigColorScheme migColorScheme = this.A04;
                int iB7P = zA1W ? migColorScheme.B7P() : migColorScheme.BCP();
                C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V3, 0);
                AbstractC22353AkE.A1D(enumC25961CLh2.icon, this.A01, c49312FhA0V, iB7P);
                c49312FhA0V.A17(enumC25961CLh2.contentDescription);
                c49312FhA0V.A0a(28.0f);
                AbstractC22358AkJ.A1D(c49312FhA0V.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA0W);
            }
            anonymousClass271A0o = C2H5.A0o(c41681s62, c2h4A0V2, c29xA0G, enumC49622Gn);
        }
        c2h4A0V.A00(anonymousClass271A0o);
        FbUserSession fbUserSession = this.A00;
        if (((EnumC25961CLh) c2jgA00.A00()).ordinal() != 0) {
            throw C18N.A16();
        }
        C209289xI c209289xI = (C209289xI) AbstractC272018e.A05(69522);
        C41681s6 c41681s64 = c2h4A0V.A00;
        C24066BZn c24066BZnA05 = C25481BxJ.A05(c41681s64);
        c24066BZnA05.A2O(fbUserSession);
        c24066BZnA05.A2Q(this.A04);
        c24066BZnA05.A2P(new DMA(this, 3));
        ImmutableList immutableListA0c = this.A06.A00;
        if (immutableListA0c == null) {
            immutableListA0c = C18N.A0c();
        }
        C24750yX.A0G(fbUserSession, 0);
        c24066BZnA05.A2R(c209289xI.A01(fbUserSession, immutableListA0c, C18N.A0c(), null, false));
        boolean z = AbstractC22358AkJ.A04(c41681s64.A0C) != 2;
        C25481BxJ c25481BxJ = c24066BZnA05.A01;
        c25481BxJ.A0F = z;
        c25481BxJ.A0H = true;
        c24066BZnA05.A0K();
        c24066BZnA05.A0N();
        C25481BxJ c25481BxJA06 = C24066BZn.A06(c24066BZnA05);
        C24750yX.A0C(c25481BxJA06);
        return AbstractC165617oR.A0H(c25481BxJA06, c41681s6, c2h4A0V);
    }
}
