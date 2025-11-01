package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqh */
/* loaded from: classes6.dex */
public final class C25114Bqh extends C1H4 {
    public long A00;
    public EnumC81693qi A01;
    public EnumC131656Hr A02;
    public EnumC26022CNw A03;
    public FbUserSession A04;
    public InterfaceC82773sf A05;
    public MigColorScheme A06;
    public C27042Cnt A07;
    public EnumC25902CJa A08;
    public String A09;
    public List A0A;

    public C25114Bqh(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, EnumC26022CNw enumC26022CNw, FbUserSession fbUserSession, InterfaceC82773sf interfaceC82773sf, MigColorScheme migColorScheme, C27042Cnt c27042Cnt, EnumC25902CJa enumC25902CJa, String str, List list, long j) {
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A0u(2, list, str, migColorScheme, interfaceC82773sf);
        C24750yX.A0G(c27042Cnt, 7);
        this.A04 = fbUserSession;
        this.A0A = list;
        this.A00 = j;
        this.A09 = str;
        this.A06 = migColorScheme;
        this.A05 = interfaceC82773sf;
        this.A07 = c27042Cnt;
        this.A08 = enumC25902CJa;
        this.A02 = enumC131656Hr;
        this.A01 = enumC81693qi;
        this.A03 = enumC26022CNw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x001d  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(83212);
        if (this.A03 != EnumC26022CNw.A07) {
            z = AbstractC22361AkM.A1T();
        }
        InterfaceC82763se interfaceC82763se = (InterfaceC82763se) C2J4.A00(c479229a, new C22431AlV(18, c479229a, this, z), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29499Dtc.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29501Dte.A00);
        Object objA00 = c2jgA00.A00();
        Boolean bool = (Boolean) c2jgA002.A00();
        C2JI.A00(c479229a, new C22430AlU(19, objA00, bool.booleanValue()), new Object[]{objA00, bool});
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29502Dtf.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C29500Dtd.A00);
        C1075453g c1075453gA003 = C5EN.A00(c479229a, C29681Dwa.A01(this, 25));
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C29681Dwa.A01(c1075453gA002, 24));
        EnumC25902CJa enumC25902CJa = this.A08;
        C2JI.A00(c479229a, new C22534AnD(20, c1075453gA002, c120855moA00, c1075453gA003, this, c273418wA00), new Object[]{enumC25902CJa});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22667ApT(44, c2jgA002, this, c2jgA00));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, function1A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C28u c28u = C28u.CENTER;
        long jA08 = AbstractC22357AkI.A08();
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jA08);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA0W = AbstractC22360AkL.A0W(null, new C29977E3s(this, 35), 2);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C79063lu c79063luA05 = C79053lt.A05(c2h4A0V4.A00);
        FbUserSession fbUserSession = this.A04;
        c79063luA05.A2R(fbUserSession);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1I(c79063luA05, enumC45451zD);
        c79063luA05.A2S(EnumC34141dR.A0I);
        AbstractC165607oQ.A1M(c79063luA05);
        AbstractC22353AkE.A1P(c79063luA05, c2h4A0V4, 2132028854);
        c79063luA05.A2Q();
        c79063luA05.A1Q(AbstractC22352AkD.A06(0));
        MigColorScheme migColorScheme = this.A06;
        c79063luA05.A2Y(migColorScheme);
        AbstractC165627oS.A1H(c79063luA05.A2O(), c41681s64, c2h4A0V4, c2h4A0V3, c29xA0W);
        if (z) {
            String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132028851);
            C29T c29t = C29T.A0C;
            C29V c29v = C29V.A09;
            C29W c29w = C29W.A02;
            C29X c29xA0L = AbstractC22361AkM.A0L(null, 1);
            Integer num3 = C0RG.A00;
            c1gbA2N = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0N(c29xA0L, AbstractC22355AkG.A0f(num3, 0), num3, c28u, 1), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        } else {
            float fA00 = AbstractC165607oQ.A00();
            C480129k c480129kA05 = C29h.A05(c41681s64);
            c480129kA05.A2P(this.A04);
            c480129kA05.A1t(AnonymousClass277.START, fA00);
            C29h c29h = c480129kA05.A01;
            c29h.A0C = false;
            c480129kA05.A0K();
            c29h.A05 = interfaceC82763se;
            MigColorScheme migColorScheme2 = this.A06;
            C24750yX.A0G(migColorScheme2, 0);
            AbstractC22356AkH.A1I(c480129kA05, migColorScheme2);
            c1gbA2N = c480129kA05.A2N();
        }
        AbstractC22359AkK.A1J(c1gbA2N, c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        if (z) {
            C29X c29xA0O = AbstractC165637oT.A0O(null, num2, 60.0d, 0);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
            C41681s6 c41681s65 = c2h4A0V5.A00;
            float fA02 = AbstractC165607oQ.A02(enumC45451zD);
            C480129k c480129kA052 = C29h.A05(c41681s65);
            c480129kA052.A2P(this.A04);
            c480129kA052.A1t(AnonymousClass277.START, fA02);
            C29h c29h2 = c480129kA052.A01;
            c29h2.A0C = false;
            c480129kA052.A0K();
            c29h2.A05 = interfaceC82763se;
            MigColorScheme migColorScheme3 = this.A06;
            C24750yX.A0G(migColorScheme3, 0);
            AbstractC22356AkH.A1I(c480129kA052, migColorScheme3);
            AbstractC22359AkK.A1J(c480129kA052.A2N(), c41681s63, c2h4A0V5, c2h4A0V2, c29xA0O);
        }
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A03(c41681s62, c2h4A0V2), c41681s62, c2h4A0V);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 83213);
        C27096Con c27096Con = new C27096Con(C29681Dwa.A01(this, 23), 0);
        C22862Asu c22862Asu = new C22862Asu(this, 18);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s66 = c2h4A0P.A00;
        AnonymousClass050 anonymousClass050 = c41681s66.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s66);
        List list = this.A0A;
        AnonymousClass655.A02(anonymousClass655A0Y, list, C29921E1o.A00, new E4I(1, c273418wA02, fbUserSession, this, c2jgA002, c1075453gA00, c2jgA00, z));
        if (list.isEmpty() && enumC25902CJa == EnumC25902CJa.A02) {
            C29X c29xA0W2 = AbstractC22362AkN.A0W(C61672qw.A00(null, num, 1.0f, 1), AbstractC165607oQ.A0r(0, AbstractC480029j.A01(anonymousClass655A0Y)), 0, AbstractC480029j.A05(anonymousClass655A0Y, C01882._name_removed__res_0x7f19009a));
            C41681s6 c41681s67 = anonymousClass655A0Y.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s67);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V6, 0);
            c2heA0p.A2q(AbstractC480029j.A09(c2h4A0V6, this.A09, 2132028877));
            c2heA0p.A2Z();
            c2heA0p.A2n(C29V.A0C);
            AbstractC22358AkJ.A1H(c2h4A0V6, migColorScheme, c2heA0p);
            AnonymousClass655.A00(C2H5.A0Y(c41681s67, c2h4A0V6, c29xA0W2), anonymousClass655A0Y, null, false);
        }
        if (enumC25902CJa == EnumC25902CJa.A04) {
            C29X c29xA002 = C61682qx.A00(C61672qw.A00(null, num, 1.0f, 1), C0RG.A1O, 0, AbstractC480029j.A05(anonymousClass655A0Y, C01882._name_removed__res_0x7f19000b));
            C41681s6 c41681s68 = anonymousClass655A0Y.A00;
            C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s68);
            C57702iD c57702iDA05 = C57692iC.A05(c2h4A0V7.A00);
            c57702iDA05.A1o(c28u);
            c57702iDA05.A1K(C01882._name_removed__res_0x7f190015);
            c57702iDA05.A1A(C01882._name_removed__res_0x7f190015);
            c57702iDA05.A0D();
            c2h4A0V7.A00(c57702iDA05.A01);
            AnonymousClass655.A00(C2H5.A0a(c41681s68, c2h4A0V7, c29xA002), anonymousClass655A0Y, null, false);
        }
        c2h4A0P.A00(new C120995n2(c4fk, null, null, c22862Asu, null, null, null, AnonymousClass657.A06(c41681s66, c77983jn, AbstractC165617oR.A02(c2h4A0P, jA04), z2), anonymousClass655A0Y.A01, c120855moA00, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, function0A00, null, null, true, true, true, true, true, false, false));
        if (enumC25902CJa == EnumC25902CJa.A03) {
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num4 = C0RG.A0Y;
            C29X c29xA01 = C61692qy.A01(null, num4, c2gd, 1);
            Integer num5 = C0RG.A00;
            AbstractC22353AkE.A1K(c41681s66, c2h4A0P, AbstractC120875mq.A00(AbstractC165637oT.A0Q(AbstractC165647oU.A0Q(c29xA01, num5, num, 100.0f, 0), num5, migColorScheme.BHB(), 2), 0.25f));
            C29X c29xA003 = C61682qx.A00(C61692qy.A01(null, num4, c2gd, 1), num, 1, jA04);
            C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s66);
            C57702iD c57702iDA052 = C57692iC.A05(c2h4A0V8.A00);
            c57702iDA052.A1K(C01882._name_removed__res_0x7f190015);
            c57702iDA052.A1A(C01882._name_removed__res_0x7f190015);
            c57702iDA052.A1o(c28u);
            c57702iDA052.A0D();
            AbstractC22358AkJ.A1E(c57702iDA052.A01, c41681s66, c2h4A0V8, c2h4A0P, c29xA003);
        }
        return AbstractC165607oQ.A0Y(C2H5.A03(c41681s62, c2h4A0P), c41681s6, c2h4A0V, c29xA0Y);
    }
}
