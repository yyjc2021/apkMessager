package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BqW */
/* loaded from: classes6.dex */
public final class C25103BqW extends C1H4 {
    public final int A00;
    public final C45761zk A01;
    public final C29V A02;
    public final EAW A03;
    public final MigColorScheme A04;
    public final Function2 A05;
    public final boolean A06;
    public final int A07;
    public final FbUserSession A08;
    public final boolean A09;

    public C25103BqW(FbUserSession fbUserSession, C45761zk c45761zk, C29V c29v, EAW eaw, MigColorScheme migColorScheme, Function2 function2, int i, int i2, boolean z, boolean z2) {
        C18Q.A0W(fbUserSession, migColorScheme, eaw);
        AbstractC22361AkM.A0z(5, function2, c29v, c45761zk);
        this.A08 = fbUserSession;
        this.A04 = migColorScheme;
        this.A03 = eaw;
        this.A09 = z;
        this.A05 = function2;
        this.A00 = i;
        this.A02 = c29v;
        this.A01 = c45761zk;
        this.A06 = z2;
        this.A07 = i2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A09;
        int iAsk = z ? this.A04.Ask() : this.A00;
        C2JG c2jgA00 = C2JB.A00(c479229a, C29389Drq.A00);
        if (AbstractC165627oS.A1Y(c2jgA00) && !z) {
            c2jgA00.A02();
        }
        Uri uriA0F = AbstractC93734aB.A0F(((C54652c6) C3FZ.A00).A00.A02);
        C29Y c29y = C29X.A02;
        C29974E3p c29974E3pA00 = C29974E3p.A00(this, c2jgA00, 1);
        Integer num = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(null, num, c29974E3pA00, 2);
        Integer num2 = C0RG.A0F;
        Boolean boolValueOf = Boolean.valueOf(!z);
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(c29xA01, num2, boolValueOf, 2), C0RG.A01, boolValueOf, 2);
        int i = this.A07;
        long jA05 = AbstractC22356AkH.A05();
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, true);
        AbstractC22361AkM.A1L(c479229a, c6g4A0O, i, jA05);
        AbstractC22360AkL.A1H(c479229a, c6g4A0O, jA04);
        c6g4A0O.A2P();
        c6g4A0O.A2R();
        c6g4A0O.A2Q();
        AbstractC22361AkM.A1N(c6g4A0O, false);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            c2h4A0V.A00(new C5LK(null, uriA0F, AbstractC22361AkM.A0L(AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22358AkJ.A08()), 1), null, Integer.valueOf(this.A00), "write_with_ai", "sparkle_animation", 1.0f, -1, true));
        }
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0U(C61682qx.A00(null, C0RG.A07, 0, jA0B), AbstractC165607oQ.A0s(num, 0, jA0B), 0, AbstractC165627oS.A0G()), C0RG.A0u, new C70173Jq(AbstractC165627oS.A1Y(c2jgA00) ? 4 : 0));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s63);
        AbstractC49322Fi.A00(c2ggA05, AbstractC22362AkN.A0O(AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22358AkJ.A08()), 2.0d, 0));
        EAW eaw = this.A03;
        c2ggA05.A2T(eaw.As6(AbstractC480329m.A00(c2h4A0V2), this.A01));
        c2ggA05.A2P(iAsk);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V2);
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A2p(this.A04);
        c2heA05.A2q(eaw.B7x(AbstractC480329m.A00(c2h4A0V2)));
        c2heA05.A2W();
        c2heA05.A2n(this.A02);
        AbstractC22359AkK.A1J(c2heA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y);
        return AbstractC22359AkK.A0Q(C2H5.A0U(c41681s6, c2h4A0V), c29xA012, c6g4A0O);
    }
}
