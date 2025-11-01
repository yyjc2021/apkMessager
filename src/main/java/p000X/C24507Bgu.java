package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bgu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24507Bgu extends C1H4 {
    public FbUserSession A00;
    public LithoView A01;
    public MemoryViewModel A02;
    public D9D A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0P;
        Object objA00 = C29680DwZ.A00(c479229a, this, AbstractC22352AkD.A1b(c479229a), 43);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29340Dr3.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29339Dr2.A00);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29965E3g.A00(c2jgA00, 12));
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, AbstractC165627oS.A0D()), 0, AbstractC22357AkI.A07());
        Object objA002 = C29680DwZ.A00(c479229a, this, new Object[0], 42);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0K, num, objA002, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0n(0, jA06), 0, Double.doubleToRawLongBits(22.0d));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA012 = C61692qy.A01(null, num, objA00, 2);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA012, num2, 1.0f, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA0L = AbstractC165637oT.A0L(C61672qw.A00(null, num2, 1.0f, 1), AbstractC165607oQ.A0r(0, jA06), 0, AbstractC165627oS.A0B());
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132025548);
        C29T c29t = C29T.A09;
        long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
        C2I4 c2i4A04 = AbstractC49822Hj.A04(c29t);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        Typeface typefaceA00 = c2i4A04.A00(C41681s6.A00(c41681s64));
        MigColorScheme migColorScheme = this.A04;
        int iB7S = migColorScheme.B7S();
        int iB5o = migColorScheme.B5o();
        C29965E3g c29965E3gA00 = C29965E3g.A00(c49332FjA0b, 11);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s64, 0);
        c169057vIA05.A2Y("");
        c169057vIA05.A2X(strA08);
        c169057vIA05.A2T(ColorStateList.valueOf(iB7S));
        c169057vIA05.A2S(ColorStateList.valueOf(iB5o));
        int iA02 = AbstractC165617oR.A02(c2h4A0V3, jA0A);
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A09 = iA02;
        c169037vG.A0C = typefaceA00;
        c169037vG.A08 = 1;
        c169037vG.A01 = 8388627;
        c169037vG.A0h = true;
        c169037vG.A0i = false;
        c169037vG.A06 = 1;
        c169057vIA05.A2R(Integer.MAX_VALUE);
        c169037vG.A04 = 1;
        c169037vG.A07 = 0;
        c169037vG.A02 = 0;
        c169037vG.A0D = null;
        c169057vIA05.A1m(c57162hE);
        AbstractC49322Fi.A00(c169057vIA05, c29xA0L);
        c169057vIA05.A01.A0j = false;
        c169057vIA05.A2W(AbstractC165607oQ.A0b(c29965E3gA00));
        C169037vG c169037vGA2O = c169057vIA05.A2O();
        C24750yX.A0C(c169037vGA2O);
        AbstractC165627oS.A1H(c169037vGA2O, c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            C2GG c2ggA05 = C2GF.A05(c41681s63);
            C22549AnT c22549AnT = new C22549AnT(25, c57162hE, c2h4A0V2, this);
            Integer num3 = C0RG.A1G;
            AbstractC49322Fi.A00(c2ggA05, C61682qx.A00(C61692qy.A01(C61692qy.A01(null, num3, c22549AnT, 2), num, C28u.CENTER, 1), num3, 0, jA06));
            AbstractC165607oQ.A1M(c2ggA05);
            c2ggA05.A0p(42.0f);
            c2ggA05.A0a(42.0f);
            c2ggA05.A2O();
            c2ggA05.A2M(AbstractC165627oS.A1Y(c2jgA00));
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
            MigColorScheme migColorScheme2 = this.A04;
            c2ggA05.A2P(zA1Y ? migColorScheme2.B7L() : migColorScheme2.Ak5());
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A6g, AbstractC93754aD.A0O());
            c1gbA0P = AbstractC165617oR.A0C(c2ggA05);
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        AbstractC165627oS.A1H(c1gbA0P, c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
