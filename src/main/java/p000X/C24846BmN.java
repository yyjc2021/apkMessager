package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmN */
/* loaded from: classes6.dex */
public final class C24846BmN extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public Function2 A0A;
    public C0WF A0B;
    public C0WF A0C;
    public C0WF A0D;

    /* JADX WARN: Removed duplicated region for block: B:66:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0208  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        BSW bsw = (BSW) AbstractC51082Nu.A00(c479229a, this.A0D);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29447Dsm.A00);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29140Dnn.A00, new Object[]{new Object[0]});
        C22608AoS c22608AoS = new C22608AoS(24, c479229a, this, c57162hE);
        C0WF c0wf = bsw.A07 ? this.A0C : this.A0B;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        MigColorScheme migColorScheme = this.A02;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2Q();
        c93934aXA05.A2b(true);
        c93934aXA05.A2a(false);
        AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V, 2132027524);
        c93934aXA05.A2V(new C28262DSi(this.A03, 12));
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C0WF c0wf2 = this.A0D;
        if (!((BSW) c0wf2.getValue()).A06 && !((BSW) c0wf2.getValue()).A05) {
            C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c2h4A0V, 2132027500);
            c141436jZA0W.A00 = c45761zkA0O.A03(EnumC34141dR.A1I, C2JK.SIZE_32);
            c141436jZA0W.A00(migColorScheme);
            c93934aXA05.A2W(AbstractC22354AkF.A0m(new C28950DjQ(this.A07), c141436jZA0W));
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme2 = this.A02;
        Function1 function1 = this.A08;
        C22690Apq c22690ApqA01 = C22690Apq.A01(c2jgA00, 26);
        AbstractC165637oT.A11(1, fbUserSession, migColorScheme2, function1);
        C24535BhM c24535BhM = new C24535BhM();
        c24535BhM.A00 = fbUserSession;
        c24535BhM.A02 = migColorScheme2;
        c24535BhM.A01 = c57162hE;
        c24535BhM.A04 = function1;
        c24535BhM.A03 = c22690ApqA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(c24535BhM, c41681s62, c2h4A0V);
        Function1 function12 = this.A09;
        int iA03 = AbstractC22357AkI.A03(c0wf, function12, 2);
        C24534BhL c24534BhL = new C24534BhL();
        c24534BhL.A01 = migColorScheme2;
        c24534BhL.A04 = c0wf;
        c24534BhL.A00 = bsw;
        c24534BhL.A03 = c22608AoS;
        c24534BhL.A02 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22359AkK.A1H(c24534BhL, c41681s62, c2h4A0P, c2h4A0V);
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            C29Y c29y = C29X.A02;
            int iAw9 = migColorScheme2.Aw9();
            Integer numValueOf = Integer.valueOf(iAw9);
            long jA07 = AbstractC22356AkH.A07();
            C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c2h4A0V, anonymousClass277, numValueOf, iAw9), anonymousClass277, jA07);
            C29X c29xA01 = C61692qy.A01(null, C0RG.A01, c1287564uA0K.A01(), 1);
            int i = bsw.A00;
            int i2 = 0;
            int i3 = (i > 1 ? 32 : 0) + 60;
            boolean z = bsw.A05;
            if (!z && i > 1) {
                i2 = 52;
            }
            long jA05 = AbstractC22352AkD.A05(i3 + i2);
            Integer num = C0RG.A0u;
            C29X c29xA00 = C61682qx.A00(c29xA01, num, 0, jA05);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            if (z) {
                if (i > 1) {
                    MigColorScheme migColorScheme3 = this.A02;
                    String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132027523);
                    c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0L(AbstractC165637oT.A0R(AbstractC165637oT.A0O(null, num, 32.0d, 0), C0RG.A08, 0, true), AbstractC165607oQ.A0r(0, AbstractC22359AkK.A07()), 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A04, migColorScheme3, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
                }
                C29X c29xA0O = AbstractC165637oT.A0O(AbstractC22362AkN.A0G(null, AbstractC22354AkF.A00(), 0), num, 60.0d, 0);
                String strA0t = AbstractC22355AkG.A0t(c2h4A0V2, i, 2132027508);
                String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132027508);
                MigColorScheme migColorScheme4 = this.A02;
                DSI dsiA01 = DSI.A01(this, 82);
                Integer num2 = bsw.A01;
                AbstractC165627oS.A1I(new C25098BqR(c29xA0O, C29V.A0B, dsiA01, num2 != C0RG.A0C ? EnumC94054aj.A03 : EnumC94054aj.A02, migColorScheme4, strA0t, strA082, null, null, AbstractC93744aC.A1X(num2, C0RG.A00)), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            } else {
                if (i > 1) {
                    C57162hE c57162hE2 = this.A01;
                    Function1 function13 = this.A05;
                    Function1 function14 = this.A06;
                    C24750yX.A0G(c57162hE2, 4);
                    C18O.A1O(function13, iA03, function14);
                    C24632Biv c24632Biv = new C24632Biv();
                    c24632Biv.A00 = fbUserSession;
                    c24632Biv.A03 = migColorScheme2;
                    c24632Biv.A02 = bsw;
                    c24632Biv.A01 = c57162hE2;
                    c24632Biv.A04 = function13;
                    c24632Biv.A05 = function14;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V2.A00(c24632Biv);
                    MigColorScheme migColorScheme32 = this.A02;
                    String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132027523);
                    c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0L(AbstractC165637oT.A0R(AbstractC165637oT.A0O(null, num, 32.0d, 0), C0RG.A08, 0, true), AbstractC165607oQ.A0r(0, AbstractC22359AkK.A07()), 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A04, migColorScheme32, null, strA083, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
                }
                C29X c29xA0O2 = AbstractC165637oT.A0O(AbstractC22362AkN.A0G(null, AbstractC22354AkF.A00(), 0), num, 60.0d, 0);
                String strA0t2 = AbstractC22355AkG.A0t(c2h4A0V2, i, 2132027508);
                String strA0822 = AbstractC480029j.A08(c2h4A0V2, 2132027508);
                MigColorScheme migColorScheme42 = this.A02;
                DSI dsiA012 = DSI.A01(this, 82);
                Integer num22 = bsw.A01;
                AbstractC165627oS.A1I(new C25098BqR(c29xA0O2, C29V.A0B, dsiA012, num22 != C0RG.A0C ? EnumC94054aj.A03 : EnumC94054aj.A02, migColorScheme42, strA0t2, strA0822, null, null, AbstractC93744aC.A1X(num22, C0RG.A00)), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            }
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
