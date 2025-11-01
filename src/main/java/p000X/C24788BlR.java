package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BlR */
/* loaded from: classes6.dex */
public final class C24788BlR extends C1H4 {
    public float A00;
    public long A01;
    public FbUserSession A02;
    public C1GB A03;
    public HighlightsFeedContent A04;
    public MigColorScheme A05;
    public C28u A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, this.A01);
        Integer num = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 1.0f, 1);
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA002, num2, null, 2);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        long jA05 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190002);
        Integer num3 = C0RG.A00;
        C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0s(num3, 0, jA05), 1);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C28u c28u2 = this.A06;
        C41681s6 c41681s63 = c2h4A0V3.A00;
        c2h4A0V3.A00(C2H5.A0m(c41681s63, AbstractC165627oS.A0V(c41681s63), null, c28u2, enumC49622Gn));
        c2h4A0V2.A00(C2H5.A0l(c41681s62, c2h4A0V3, c29xA0T, c28u, enumC49622Gn));
        AbstractC22363AkO.A1J(c2h4A0V2, C01882._name_removed__res_0x7f19001b);
        C29X c29xA0R = AbstractC165637oT.A0R(C61672qw.A00(C61692qy.A01(null, num3, C28u.STRETCH, 1), num, this.A00, 1), C0RG.A0u, 2, true);
        boolean z = this.A07 != null;
        C22370AkW c22370AkW = new C22370AkW(this, 29);
        if (!z) {
            c22370AkW = null;
        }
        C29X c29xA012 = C61692qy.A01(c29xA0R, num2, c22370AkW, 2);
        if (this.A08 != null) {
            C24750yX.A0G(C0RG.A03, 1);
        }
        AbstractC165627oS.A1I(this.A03, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V2, c29xA012);
        AbstractC22353AkE.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0T(c41681s6A0N, c2h4A0V);
    }
}
