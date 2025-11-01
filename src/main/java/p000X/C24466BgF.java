package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgF */
/* loaded from: classes6.dex */
public final class C24466BgF extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C23098Ax4 A02;
    public MigColorScheme A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0J;
        C24750yX.A0G(c479229a, 0);
        BTG btg = (BTG) AbstractC51082Nu.A00(c479229a, this.A02.A08);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        Object objA05 = AbstractC272018e.A05(68401);
        Object objA00 = C2J4.A00(c479229a, C22782ArZ.A01(this, 43), new Object[0]);
        Object objA002 = C2J4.A00(c479229a, C29216Dp1.A00, new Object[0]);
        List list = (List) btg.A00;
        boolean zIsEmpty = list.isEmpty();
        boolean z = btg.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((C23944BRv) obj).A00) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C23944BRv) it.next()).A01);
        }
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C43995Koq(0, this, z));
        EnumC49622Gn enumC49622Gn = !zIsEmpty ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!zIsEmpty) {
            C29X c29xA00 = C61672qw.A00(null, num, 12.0f, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            MigColorScheme migColorScheme = this.A03;
            DBB dbbA00 = c27464CvYA0k.A00(c41681s63, migColorScheme);
            int i = D9Y.A01;
            LightColorScheme.A00();
            String strA0t = AbstractC22355AkG.A0t(c2h4A0V2, this.A00, 2132025635);
            C29T c29t = C29T.A04;
            C29V c29v = C29V.A0B;
            C24750yX.A0G(migColorScheme, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            int iA00 = enumC45451zD.A00();
            int iA002 = enumC45451zD.A00();
            AnonymousClass578 anonymousClass578 = new AnonymousClass578();
            anonymousClass578.A03 = -1L;
            anonymousClass578.A07 = strA0t;
            anonymousClass578.A05 = c29t;
            anonymousClass578.A04 = c29v;
            anonymousClass578.A01 = iA00;
            anonymousClass578.A02 = 0;
            anonymousClass578.A00 = iA002;
            anonymousClass578.A06 = migColorScheme;
            anonymousClass578.A08 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            DBB.A08(dbbA00, anonymousClass578);
            AbstractC165627oS.A1H(dbbA00.A0A(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0P(null, C0RG.A00, 0), C0RG.A0j, Math.min(3, Math.max(1, r11 / 3)) * 20.0f, 0);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z2 = anonymousClass050.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s62);
            C120895ms.A04(c120895ms, AbstractC12100Xa.A11(list), C29788DyV.A00, new E47(0, this, function2A02, z));
            c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA002, null, AnonymousClass657.A01(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
            long jA0G = AbstractC165627oS.A0G();
            Integer num2 = C0RG.A0G;
            C29X c29xA003 = C61682qx.A00(null, num2, 0, jA0G);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V3.A00);
            c22765ArHA05.A2T(AbstractC480029j.A08(c2h4A0V3, 2132025636));
            c22765ArHA05.A2R(migColorScheme);
            c22765ArHA05.A0Y(1.0f);
            AbstractC165627oS.A1H(C22765ArH.A06(new ViewOnClickListenerC27926DEz(0, objA05, objA002, objA00, this, c2h4A0V3), c22765ArHA05), c41681s62, c2h4A0V3, c2h4A0V, c29xA003);
            if (z) {
                C29X c29xA004 = C61672qw.A00(null, num, 1.0f, 1);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                C29X c29xA005 = C61682qx.A00(null, num2, 0, jA0G);
                C41681s6 c41681s64 = c2h4A0V4.A00;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
                AbstractC165627oS.A1H(new C25096BqP(null, AbstractC165607oQ.A0b(C22403Al3.A02(this, arrayListA1R, 45)), C61672qw.A00(null, num, 1.0f, 1), EnumC112645Ps.A02, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V5, 2132025631), null, AbstractC165607oQ.A1b(arrayListA1R)), c41681s64, c2h4A0V5, c2h4A0V4, c29xA005);
                c1gbA0J = C2H5.A05(c41681s62, c2h4A0V4, c29xA004);
            }
            return C2H5.A0M(c41681s6, c2h4A0V, c29xA0d, enumC49622Gn);
        }
        C41681s6 c41681s65 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s65, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132025634);
        c2heA05.A2a();
        c2heA05.A2U();
        MigColorScheme migColorScheme2 = this.A03;
        c2heA05.A2p(migColorScheme2);
        c2heA05.A2Q();
        c2heA05.A2D(true);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        C29X c29xA0Z = AbstractC22362AkN.A0Z(null, AbstractC22353AkE.A0n(0, AbstractC165627oS.A0G()), 0, AbstractC22358AkJ.A08());
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
        c1gbA0J = AbstractC165617oR.A0J(new C25096BqP(null, AbstractC165607oQ.A0b(C29962E3d.A00(this, 39)), C61672qw.A00(null, num, 1.0f, 1), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme2, AbstractC480029j.A08(c2h4A0V6, 2132025632), null, true), c41681s65, c2h4A0V6, c29xA0Z);
        c2h4A0V.A00(c1gbA0J);
        return C2H5.A0M(c41681s6, c2h4A0V, c29xA0d, enumC49622Gn);
    }
}
