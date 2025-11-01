package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Bk2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24701Bk2 extends C1H4 {
    public InterfaceC162287iU A00;
    public InterfaceC162297iV A01;
    public InterfaceC162297iV A02;
    public E7D A03;
    public C27375Cto A04;
    public MigColorScheme A05;
    public ImmutableList A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C5CS c5csA2N;
        C5CS c5csA2N2;
        C2GI c2gi;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        C27375Cto c27375Cto = this.A04;
        C29X c29xA0P = AbstractC165637oT.A0P(C61682qx.A00(null, C0RG.A06, 0, C18O.A05(c27375Cto.A05)), C0RG.A00, 0);
        long jA05 = AbstractC22352AkD.A05(c27375Cto.A00);
        Integer num = C0RG.A0u;
        C29X c29xA00 = C61682qx.A00(c29xA0P, num, 0, jA05);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        E7D e7d = this.A03;
        AnonymousClass271 anonymousClass271A0c = null;
        if (e7d != null) {
            C29X c29xA002 = C61682qx.A00(null, C0RG.A02, 0, C18O.A05(c27375Cto.A06));
            Integer num2 = C0RG.A0C;
            C29X c29xA003 = C61682qx.A00(C61672qw.A00(c29xA002, num2, 0.0f, 1), num2, 0, jA05);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C5CP c5cpA05 = C5CO.A05(c2h4A0V2.A00);
            c5cpA05.A2P(fbUserSessionA0G);
            c5cpA05.A2Q(e7d);
            c5cpA05.A2R(c27375Cto.A01);
            anonymousClass271A0c = AbstractC165607oQ.A0c(c5cpA05.A2N(), c41681s62, c2h4A0V2, c29xA003);
        }
        c2h4A0V.A00(anonymousClass271A0c);
        InterfaceC162287iU interfaceC162287iU = this.A00;
        InterfaceC162297iV interfaceC162297iV = this.A02;
        InterfaceC162297iV interfaceC162297iV2 = this.A01;
        MigColorScheme migColorScheme = this.A05;
        C29X c29xA004 = C61682qx.A00(null, num, 0, jA05);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C29T c29t = c27375Cto.A09;
        C29V c29v = c27375Cto.A04;
        boolean z = c27375Cto.A0C;
        C5CR c5crA05 = C5CQ.A05(c2h4A0V4.A00);
        c5crA05.A2P(fbUserSessionA0G);
        c5crA05.A2Q(interfaceC162287iU);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        int iCsG = migColorScheme.CsG(c29v);
        c5crA05.A2R(new C5CG(AbstractC22360AkL.A0E(c2h4A0V4, c29t), alignment, AbstractC49822Hj.A03(c29t).textSizeSp, iCsG, 1, z));
        c5crA05.A0F();
        c2h4A0V4.A00(c5crA05.A2N());
        C29T c29t2 = c27375Cto.A08;
        C29V c29v2 = c27375Cto.A03;
        boolean z2 = c27375Cto.A0B;
        if (interfaceC162297iV == null) {
            c5csA2N = null;
        } else {
            C5CT c5ctA05 = C5CS.A05(c2h4A0V4.AgU());
            c5ctA05.A2P(fbUserSessionA0G);
            c5ctA05.A2Q(interfaceC162297iV);
            int iCsG2 = migColorScheme.CsG(c29v2);
            c5ctA05.A2R(new C5CH(AbstractC22360AkL.A0E(c2h4A0V4, c29t2), AbstractC49822Hj.A03(c29t2).textSizeSp, iCsG2, z2, false));
            c5csA2N = c5ctA05.A2N();
        }
        c2h4A0V4.A00(c5csA2N);
        C29T c29t3 = c27375Cto.A07;
        C29V c29v3 = c27375Cto.A02;
        boolean z3 = c27375Cto.A0A;
        if (interfaceC162297iV2 == null) {
            c5csA2N2 = null;
        } else {
            C5CT c5ctA052 = C5CS.A05(c2h4A0V4.AgU());
            c5ctA052.A2P(fbUserSessionA0G);
            c5ctA052.A2Q(interfaceC162297iV2);
            int iCsG3 = migColorScheme.CsG(c29v3);
            c5ctA052.A2R(new C5CH(AbstractC22360AkL.A0E(c2h4A0V4, c29t3), AbstractC49822Hj.A03(c29t3).textSizeSp, iCsG3, z3, false));
            c5csA2N2 = c5ctA052.A2N();
        }
        AbstractC165627oS.A1G(c5csA2N2, c41681s64, c2h4A0V4, c2h4A0V3);
        AbstractC165627oS.A1I(C2H5.A0W(c41681s63, c2h4A0V3, c29xA004), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V, AbstractC22363AkO.A0P(null, C0RG.A01, 1.0f));
        ImmutableList immutableList = this.A06;
        if (immutableList != null && !immutableList.isEmpty()) {
            if (immutableList.isEmpty()) {
                c2gi = null;
            } else {
                List listA04 = AbstractC29301Ir.A04(new C30351EJj(c41681s63, fbUserSessionA0G, 9), immutableList);
                C2GK c2gkA05 = C2GI.A05(c41681s63);
                c2gkA05.A0L();
                c2gkA05.A2Q(listA04);
                c2gkA05.A0D();
                c2gi = c2gkA05.A01;
            }
            c2h4A0V.A00(c2gi);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
