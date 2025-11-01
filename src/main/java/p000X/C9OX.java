package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9OX */
/* loaded from: classes5.dex */
public final class C9OX extends C1H4 {
    public final FbUserSession A00;
    public final C9YD A01;
    public final C194919Hg A02;
    public final InterfaceC22548AnS A03;
    public final C51R A04;
    public final EBF A05;
    public final Integer A06;
    public final String A07;
    public final List A08;
    public final Function1 A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final InterfaceC30163EAx A0F;
    public final CharSequence A0G;
    public final boolean A0H;
    public final boolean A0I;

    public C9OX(FbUserSession fbUserSession, C9YD c9yd, C194919Hg c194919Hg, InterfaceC22548AnS interfaceC22548AnS, InterfaceC30163EAx interfaceC30163EAx, C51R c51r, EBF ebf, CharSequence charSequence, Integer num, String str, List list, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A08 = list;
        this.A03 = interfaceC22548AnS;
        this.A0B = z;
        this.A01 = c9yd;
        this.A06 = num;
        this.A0G = charSequence;
        this.A0I = z2;
        this.A0H = z3;
        this.A04 = c51r;
        this.A02 = c194919Hg;
        this.A05 = ebf;
        this.A07 = str;
        this.A0A = z4;
        this.A0E = z5;
        this.A0D = z6;
        this.A0C = z7;
        this.A0F = interfaceC30163EAx;
        this.A09 = function1;
    }

    private final C26T A05(InterfaceC881248q interfaceC881248q, CharSequence charSequence, Integer num, boolean z, boolean z2) {
        CharSequence charSequenceA08;
        String str;
        C1GB c1gbA06;
        if ((charSequence == null || charSequence.length() == 0) && num != null) {
            int iIntValue = num.intValue();
            if (z) {
                charSequenceA08 = C27828D8k.A00(AbstractC480329m.A00(interfaceC881248q), this.A00, "mux_label_automigration_greetings", C21727AYo.A00, this.A03.CsH(C0RG.A0a));
            } else {
                C9YZ c9yz = C9YZ.A07;
                C9HX c9hx = (C9HX) AbstractC12100Xa.A0V(this.A08);
                charSequenceA08 = (c9hx == null || c9yz != c9hx.A04 || (str = this.A07) == null) ? AbstractC480029j.A08(interfaceC881248q, iIntValue) : AbstractC480029j.A09(interfaceC881248q, str, iIntValue);
            }
            charSequence = charSequenceA08;
        }
        if (charSequence == null) {
            return null;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(C61682qx.A00(null, C0RG.A0G, 0, AbstractC165627oS.A0E()), C0RG.A0H, 0, AbstractC165617oR.A03()), this.A02.A07, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (z2) {
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V2.A00, 0);
            c49312FhA05.A2S(c45761zkA0O.A0A(EnumC34131dQ.A3u, this.A03.CsH(C0RG.A0e)));
            c49312FhA05.A0a(20.0f);
            c49312FhA05.A0p(20.0f);
            AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA05);
            c2h4A0V2.A00(A06(c2h4A0V2, charSequence));
            c1gbA06 = C2H5.A0U(c41681s6, c2h4A0V2);
        } else {
            c1gbA06 = A06(c2h4A0V, charSequence);
        }
        c2h4A0V.A00(c1gbA06);
        return C2H5.A0C(c41681s6AgU, c2h4A0V, c29xA0J);
    }

    private final C2IK A06(InterfaceC881248q interfaceC881248q, CharSequence charSequence) {
        C194919Hg c194919Hg = this.A02;
        C29W c29w = c194919Hg.A0L ? C29W.A02 : C29W.A08;
        long jFloatToRawIntBits = 9221683186994511872L | Float.floatToRawIntBits(c194919Hg.A0J != null ? r0.intValue() : 15.0f);
        int iCsH = this.A03.CsH(C0RG.A0e);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(interfaceC881248q.AgU(), charSequence, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(iCsH);
        AbstractC165627oS.A1M(c2imA0h, interfaceC881248q.BAl(), 0, jFloatToRawIntBits);
        AbstractC165647oU.A0s(typeface, c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A30(c29w);
        AbstractC165647oU.A16(c2imA0h, 2, false);
        AbstractC165637oT.A1H(c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A2S();
        AbstractC165637oT.A1I(c2imA0h, false);
        return AbstractC165607oQ.A0i(null, c2imA0h);
    }

    private final C120995n2 A07(InterfaceC881248q interfaceC881248q) {
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        AnonymousClass050 anonymousClass050 = c41681s6AgU.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s6AgU);
        AnonymousClass655.A02(anonymousClass655, this.A08, C21791AaS.A00, new C22595AoE(this, 7));
        return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A05(c41681s6AgU, c77983jn, AbstractC165617oR.A02(interfaceC881248q, jA04), z), anonymousClass655.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0066  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C51532Py c51532PyA2N;
        C1GB c1gbA0H;
        C2IK c2ikA0Z;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "QUICK_REPLY_COMPONENT_TRANSITION_KEY");
        c51932RwA00.A03(C2IU.A08);
        c51932RwA00.A04(new C125505vU(C0RG.A0N, 100.0f));
        c51932RwA00.A03(C2IU.A01);
        c51932RwA00.A01(0.0f);
        C2S1.A00(c479229a, c51932RwA00);
        List<C9HX> list = this.A08;
        if (list.isEmpty()) {
            return C2H5.A00(c479229a.A06);
        }
        C271918d c271918dA00 = C271918d.A00(68508);
        C9YZ c9yz = C9YZ.A07;
        C9HX c9hx = (C9HX) AbstractC12100Xa.A0V(list);
        if (c9hx == null || c9yz != c9hx.A04) {
            z = false;
        } else {
            z = true;
            if (!((C208469vO) c271918dA00.get()).A00(AbstractC480329m.A00(c479229a), this.A00)) {
            }
        }
        C2JI.A00(c479229a, new C22431AlV(13, c479229a, this, z), AbstractC93744aC.A1a(z));
        InterfaceC22548AnS interfaceC22548AnS = this.A03;
        Object objA00 = C2J4.A00(c479229a, new C22382Aki(this, 49), new Object[]{interfaceC22548AnS, list});
        C41681s6 c41681s6 = c479229a.A06;
        C2GO c2goA00 = C2GL.A00(c41681s6);
        C29Y c29y = C29X.A02;
        C187458rp c187458rp = new C187458rp(this, 7);
        Integer num = C0RG.A00;
        AbstractC49322Fi.A00(c2goA00, AbstractC165627oS.A0Y(null, num, c187458rp));
        int iOrdinal = this.A01.ordinal();
        if (iOrdinal == 0) {
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C194919Hg c194919Hg = this.A02;
            if (c194919Hg.A0M) {
                C51542Pz c51542PzA05 = C51532Py.A05(c2h4A0V.A00);
                c51542PzA05.A0q(100.0f);
                c51542PzA05.A2R(0);
                c51542PzA05.A2Q(interfaceC22548AnS.CsH(C0RG.A03));
                c51542PzA05.A00.A02 = 1;
                c51532PyA2N = c51542PzA05.A2N();
            } else {
                c51532PyA2N = null;
            }
            c2h4A0V.A00(c51532PyA2N);
            Integer num2 = this.A06;
            c2h4A0V.A00(A05(c2h4A0V, this.A0G, num2, z, this.A0H));
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0J(C61672qw.A00(null, num, 100.0f, 0), c194919Hg.A01, 0), C0RG.A0A, 0, AnonymousClass001.A1S(num2) ? AbstractC165617oR.A04() : Double.doubleToRawLongBits(c194919Hg.A05)), C0RG.A0D, 0, this.A0A ? AbstractC165617oR.A04() : Double.doubleToRawLongBits(c194919Hg.A04));
            if (this.A0D) {
                c29xA00 = c29xA00.A00(AbstractC165627oS.A0X(c2h4A0V2.A00, null, EnumC51922Rv.LOCAL, "QUICK_REPLY_COMPONENT_TRANSITION_KEY"));
            }
            C22862Asu c22862Asu = new C22862Asu(this, 11);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(c194919Hg.A0I != null ? r0.intValue() : 10.0d);
            C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V2, null, new C2H6(Double.doubleToRawLongBits(c194919Hg.A0G != null ? r0.intValue() : 10.0d)), new C2H6(jDoubleToRawLongBits), new C2H6(Double.doubleToRawLongBits(c194919Hg.A0H != null ? r0.intValue() : 24.0d)));
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s63 = c2h4A0V2.A00;
            AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z2 = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s63);
            AnonymousClass655.A02(anonymousClass655, AbstractC12100Xa.A11(list), C21790AaR.A00, new C22476AmG(46, this, objA00));
            c2h4A0V2.A00(new C120995n2(c4fk, c23198AyqA00, null, c22862Asu, null, c29xA00, null, AnonymousClass657.A07(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0V2, jA04), z2), anonymousClass655.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
            c1gbA0H = AbstractC165617oR.A0H(C2H5.A0T(c41681s62, c2h4A0V2), c41681s6, c2h4A0V);
        } else if (iOrdinal == 1) {
            c2goA00.A0y(4.0f);
            c2goA00.A15(0);
            c2goA00.A2F(false);
            if (this.A0I) {
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
                c2h4A0V3.A00(A05(c2h4A0V3, this.A0G, this.A06, z, this.A0H));
                c1gbA0H = AbstractC165617oR.A0H(A07(c2h4A0V3), c41681s6, c2h4A0V3);
            } else {
                c1gbA0H = A07(c479229a);
            }
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
            Integer num3 = this.A06;
            if (num3 != null) {
                String strA08 = AbstractC480029j.A08(c2h4A0V4, num3.intValue());
                long jA0A = AbstractC165637oT.A0A(16.0f);
                int i = this.A02.A0B;
                long jA0G = AbstractC165627oS.A0G();
                C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A1G, 0, jA0G), C0RG.A1O, 0, jA0G);
                Typeface typeface = Typeface.DEFAULT;
                long jA042 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V4.A00, strA08, 0, i);
                AbstractC165637oT.A1D(c2h4A0V4, c2imA0Y, 1, jA0A);
                AbstractC165647oU.A0r(typeface, c2h4A0V4, c2imA0Y, jA042);
                c2imA0Y.A30(null);
                AbstractC165647oU.A18(c2imA0Y, false);
                c2imA0Y.A2Y(AbstractC165627oS.A07(c2h4A0V4, c2imA0Y, jA042));
                c2imA0Y.A2Z(0.0f);
                AbstractC165637oT.A1I(c2imA0Y, false);
                c2ikA0Z = AbstractC165627oS.A0Z(c29xA002, c2imA0Y);
            } else {
                c2ikA0Z = null;
            }
            c2h4A0V4.A00(c2ikA0Z);
            C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, C0RG.A0G, 0, AbstractC165617oR.A05()), C0RG.A0A, 0, AbstractC165617oR.A03());
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            for (C9HX c9hx2 : list) {
                c2h4A0V5.A00(new C9OY(null, this.A00, this.A02, interfaceC22548AnS, this.A04, c9hx2, this.A05, this.A09, this.A0B, false, true, false));
            }
            c1gbA0H = AbstractC165617oR.A0H(C2H5.A0F(c41681s64, c2h4A0V5, c29xA003), c41681s6, c2h4A0V4);
        }
        c2goA00.A2P(c1gbA0H);
        return c2goA00.A2N();
    }
}
