package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24588BiD extends C1H4 {
    public long A00;
    public C0X0 A01;
    public FbUserSession A02;
    public BR0 A03;
    public MigColorScheme A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0F;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "CommunityHighlightsModuleComponent_root");
        c51932RwA00.A03(C2IU.A01);
        C2S1.A00(c479229a, c51932RwA00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29269Dpu.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C29270Dpv.A00);
        Long lValueOf = Long.valueOf(this.A00);
        int i = 0;
        BR0 br0 = this.A03;
        C2JI.A00(c479229a, new C22368AkU(24, c1075453gA00, c479229a, this, c1075453gA002), new Object[]{lValueOf, br0});
        BQ7 bq7 = br0.A00;
        int i2 = bq7.A00;
        int i3 = bq7.A01;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, 0));
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A08, 0, jA0G);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, c29xA00, EnumC51922Rv.LOCAL, "CommunityHighlightsModuleComponent_root");
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        while (i < i2) {
            Map map = (Map) AbstractC93744aC.A0h(this.A03.A00.A02, i);
            if (map == null) {
                c26tA0F = null;
            } else {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(i > 0 ? 12.0d : 0.0d);
                int iA02 = i2 <= 0 ? 0 : ((AbstractC22358AkJ.A0J(c2h4A0V.A00).widthPixels - (AbstractC165617oR.A02(c2h4A0V, jA0G) * 2)) - (AbstractC165617oR.A02(c2h4A0V, jA0G) * (i2 - 1))) / i2;
                C29X c29xA0I = AbstractC22361AkM.A0I(C61682qx.A00(null, C0RG.A1G, 0, jDoubleToRawLongBits));
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                int i4 = 0;
                while (i4 < i3) {
                    BRP brp = (BRP) AbstractC93744aC.A0h(map, i4);
                    if (brp != null) {
                        C29X c29xA002 = C61682qx.A00(null, C0RG.A1O, 0, i4 > 0 ? jA0G : AbstractC165617oR.A04());
                        C41681s6 c41681s63 = c2h4A0V2.A00;
                        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                        MigColorScheme migColorScheme = this.A04;
                        String str = this.A05;
                        FbUserSession fbUserSession = this.A02;
                        C0X0 c0x0 = this.A01;
                        C24750yX.A0G(migColorScheme, 1);
                        AbstractC22360AkL.A1P(fbUserSession, c0x0);
                        C196009Lv c196009Lv = new C196009Lv();
                        c196009Lv.A05 = migColorScheme;
                        c196009Lv.A04 = brp;
                        c196009Lv.A06 = str;
                        c196009Lv.A00 = (i4 * i2) + i;
                        c196009Lv.A01 = iA02;
                        c196009Lv.A03 = fbUserSession;
                        c196009Lv.A02 = c0x0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC165627oS.A1H(c196009Lv, c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
                    }
                    i4++;
                }
                c26tA0F = C2H5.A0F(c41681s62, c2h4A0V2, c29xA0I);
            }
            c2h4A0V.A00(c26tA0F);
            i++;
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0X);
    }
}
