package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Bly, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24821Bly extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public InterfaceC30144EAe A02;
    public C27809D5j A03;
    public C477828k A04;
    public C21D A05;
    public InterfaceC30066E7d A06;
    public MigColorScheme A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public Function0 A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        DJZ djz = new DJZ(0);
        Function3 function3A03 = AbstractC76923hg.A03(c479229a, new C30002E4r(2, this, c479229a, c120855moA00));
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C29996E4l(this, 14));
        Function2 function2A022 = AbstractC76923hg.A02(c479229a, new C29996E4l(this, 13));
        Function3 function3A032 = AbstractC76923hg.A03(c479229a, new C30002E4r(3, this, c479229a, c120855moA00));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, E3Z.A00(this, 21));
        Function2 function2A023 = AbstractC76923hg.A02(c479229a, new C29996E4l(this, 15));
        Function2 function2A024 = AbstractC76923hg.A02(c479229a, E4U.A00);
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C29858Dzd.A00);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(C61682qx.A00(null, C0RG.A0C, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190158)), AbstractC165607oQ.A0s(C0RG.A0D, 0, AbstractC22358AkJ.A08()));
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), AbstractC22352AkD.A0f(jA05), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)));
        Float fValueOf = Float.valueOf(0.0f);
        long jA04 = AbstractC165617oR.A04();
        EnumC44251wz enumC44251wz = EnumC44251wz.A04;
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(this.A08), C29856Dzb.A00, new E49(10, function3A03, function2A02, this, function2A022));
        ImmutableList immutableList = this.A09;
        if (!immutableList.isEmpty()) {
            AnonymousClass655.A00(new C22721AqR(null, this.A07, 1), anonymousClass655A0Y, null, false);
        }
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(immutableList), C29857Dzc.A00, new E4H(0, this, function3A032, function1A01, function2A023, function2A024, function1A012));
        if (this.A0B) {
            C41681s6 c41681s62 = anonymousClass655A0Y.A00;
            C79063lu c79063luA05 = C79053lt.A05(c41681s62);
            c79063luA05.A2R(this.A01);
            MigColorScheme migColorScheme = this.A07;
            c79063luA05.A2Y(migColorScheme);
            c79063luA05.A2S(EnumC34141dR.A0J);
            c79063luA05.A2P();
            c79063luA05.A2L("");
            AbstractC165617oR.A1G(c79063luA05, enumC45451zD2);
            c79063luA05.A2W(EnumC44601xd.A0D);
            c79063luA05.A1A(C01882._name_removed__res_0x7f19001a);
            c79063luA05.A1K(C01882._name_removed__res_0x7f19001a);
            C79053lt c79053ltA2O = c79063luA05.A2O();
            C29X c29xA0P = AbstractC165637oT.A0P(AbstractC22362AkN.A0P(null, AbstractC22352AkD.A00(enumC45451zD), 0), C0RG.A01, 0);
            C2H4 c2h4A0O = AbstractC22360AkL.A0O(c79053ltA2O, c41681s62);
            String strA08 = AbstractC480029j.A08(c2h4A0O, 2132030346);
            C29T c29t = C29T.A03;
            C29V c29v = C29V.A09;
            C6G4 c6g4A0R = AbstractC22361AkM.A0R(AbstractC165607oQ.A0a(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s62, c2h4A0O, c29xA0P), c41681s62);
            AbstractC22362AkN.A1P(c6g4A0R, migColorScheme);
            c6g4A0R.A2U(0.0f);
            AbstractC165617oR.A1L(c6g4A0R, E3Z.A00(this, 20));
            AnonymousClass655.A00(c6g4A0R.A2N(), anonymousClass655A0Y, null, false);
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0d, djz, AnonymousClass657.A04(null, c41681s6, c77983jn, null, enumC44251wz, fValueOf, 0, Integer.MIN_VALUE, AbstractC165617oR.A02(c479229a, jA04), false, false, z), anonymousClass655A0Y.A01, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
