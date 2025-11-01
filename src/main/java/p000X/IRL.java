package p000X;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.widget.TextView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IRL extends C1H4 {
    public TextView.OnEditorActionListener A00;
    public C29X A01;
    public C36894Hf4 A02;
    public EnumC22924Atw A03;
    public InterfaceC44799L6d A04;
    public EnumC39844Ivp A05;
    public CharSequence A06;
    public CharSequence A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public boolean A0C;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r2 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        if (r12 != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C26T A05(InterfaceC44222Kt4 interfaceC44222Kt4, InterfaceC881248q interfaceC881248q, C29X c29x, InterfaceC44489KxW interfaceC44489KxW, C42757KKe c42757KKe, Integer num, boolean z, boolean z2, boolean z3) {
        int iIntValue;
        EnumC49622Gn enumC49622Gn;
        if (interfaceC44489KxW != null) {
            boolean z4 = !z2;
            if (!z2) {
                boolean z5 = z3 ? false : true;
                switch (interfaceC44489KxW.BOH().intValue()) {
                    case 0:
                        AbstractC480329m.A00(interfaceC881248q);
                        C1GB c1gb = (C1GB) interfaceC44489KxW.BOf(interfaceC44222Kt4, c42757KKe);
                        iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            enumC49622Gn = EnumC49622Gn.FLEX_START;
                        } else if (iIntValue == 1) {
                            enumC49622Gn = EnumC49622Gn.CENTER;
                        } else {
                            if (iIntValue != 2) {
                                throw C18N.A16();
                            }
                            enumC49622Gn = EnumC49622Gn.FLEX_END;
                        }
                        C29X c29xA00 = C61672qw.A00(c29x, C0RG.A0C, 0.0f, 1);
                        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                        return C2H5.A0M(c41681s6AgU, AbstractC22360AkL.A0O(c1gb, c41681s6AgU), c29xA00, enumC49622Gn);
                    case 1:
                        if (!z2) {
                        }
                        break;
                    case 2:
                        if (z5) {
                        }
                        break;
                    case 3:
                        if (z2) {
                        }
                        AbstractC480329m.A00(interfaceC881248q);
                        C1GB c1gb2 = (C1GB) interfaceC44489KxW.BOf(interfaceC44222Kt4, c42757KKe);
                        iIntValue = num.intValue();
                        if (iIntValue == 0) {
                        }
                        C29X c29xA002 = C61672qw.A00(c29x, C0RG.A0C, 0.0f, 1);
                        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
                        return C2H5.A0M(c41681s6AgU2, AbstractC22360AkL.A0O(c1gb2, c41681s6AgU2), c29xA002, enumC49622Gn);
                    case 4:
                        if (!z5) {
                        }
                        AbstractC480329m.A00(interfaceC881248q);
                        C1GB c1gb22 = (C1GB) interfaceC44489KxW.BOf(interfaceC44222Kt4, c42757KKe);
                        iIntValue = num.intValue();
                        if (iIntValue == 0) {
                        }
                        C29X c29xA0022 = C61672qw.A00(c29x, C0RG.A0C, 0.0f, 1);
                        C41681s6 c41681s6AgU22 = interfaceC881248q.AgU();
                        return C2H5.A0M(c41681s6AgU22, AbstractC22360AkL.A0O(c1gb22, c41681s6AgU22), c29xA0022, enumC49622Gn);
                    case 5:
                        break;
                    default:
                        z4 = z5;
                        break;
                }
            }
        }
        return null;
    }

    @NeverInline
    public static final boolean A06(IRL irl) {
        C36894Hf4 c36894Hf4 = irl.A02;
        c36894Hf4.A01();
        return AbstractC18130li.A0Q(c36894Hf4.A01());
    }

    @NeverInline
    public static final boolean A07(IRL irl) {
        C36894Hf4 c36894Hf4 = irl.A02;
        c36894Hf4.A01();
        return c36894Hf4.A01().length() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0446  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Integer numValueOf;
        int iIntValue;
        C29X c29x;
        Float fValueOf;
        EnumC39844Ivp enumC39844Ivp;
        EnumC36892Hf1 enumC36892Hf1;
        Integer num;
        EnumC49622Gn enumC49622Gn;
        int iIntValue2;
        C24750yX.A0G(c479229a, 0);
        DisplayMetrics displayMetricsA08 = C18O.A08(AbstractC480329m.A00(c479229a));
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = AbstractC41986JtH.A03(c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43748KkW.A00(this, 2));
        C36894Hf4 c36894Hf4 = this.A02;
        C42757KKe c42757KKe = (C42757KKe) C2J4.A00(c479229a, HUP.A00(c2jgA00, this, 23), new Object[]{c36894Hf4, c2jgA00.A00()});
        JB0 jb0 = (JB0) AbstractC41986JtH.A04(c479229a, this.A04);
        InterfaceC44798L6c interfaceC44798L6c = jb0.A0M;
        InterfaceC44798L6c interfaceC44798L6c2 = jb0.A0K;
        C0K4 c0k4 = (C0K4) C2J4.A00(c479229a, new HU8(33, interfaceC44798L6c, interfaceC44222Kt4A03, c479229a), new Object[]{interfaceC44798L6c, interfaceC44222Kt4A03});
        C0K4 c0k42 = (C0K4) C2J4.A00(c479229a, new HU8(31, interfaceC44798L6c2, interfaceC44222Kt4A03, c479229a), new Object[]{interfaceC44798L6c2, interfaceC44222Kt4A03});
        boolean z = this.A0C;
        JAQ jaq = (JAQ) (z ? c0k4.getValue() : c0k42.getValue());
        C4J2 c4j2 = jaq.A04;
        if (c4j2 instanceof C49932Hw) {
            float f = ((C49932Hw) c4j2).A00;
            numValueOf = Float.valueOf(f) != null ? Integer.valueOf(AbstractC165637oT.A05(c479229a, f)) : null;
            int i = jb0.A09;
            JZ0 jz0 = jb0.A0P;
            Object objA00 = C2J4.A00(c479229a, new C43756Kke(c479229a, jz0, this, i, 6), new Object[]{Integer.valueOf(i), jz0});
            int i2 = jb0.A0J;
            JZ0 jz02 = jb0.A0Q;
            Object objA002 = C2J4.A00(c479229a, new C43756Kke(c479229a, jz02, this, i2, 7), new Object[]{Integer.valueOf(i2), jz02});
            int i3 = jb0.A02;
            JZ0 jz03 = jb0.A0O;
            C0K4 c0k43 = (C0K4) C2J4.A00(c479229a, new C43756Kke(c479229a, jz03, this, i3, 5), new Object[]{Integer.valueOf(i3), jz03});
            Integer num2 = jb0.A0W;
            Rect rect = new Rect(0, 0, 0, 0);
            C24750yX.A0F(displayMetricsA08);
            float fA02 = jaq.A01 / (AbstractC165617oR.A02(c479229a, AbstractC165637oT.A0A(jaq.A00)) / displayMetricsA08.scaledDensity);
            C2JG c2jgA002 = C2JB.A00(c479229a, C43508Kgb.A00);
            C2JG c2jgA003 = C2JB.A00(c479229a, HUP.A00(jb0, this, 21));
            C2JG c2jgA004 = C2JB.A00(c479229a, HUP.A00(jb0, this, 22));
            C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, AbstractC165627oS.A1Y(c2jgA004) ? 0.0f : 1.0f);
            C45441zC c45441zCA0J2 = AbstractC22355AkG.A0J(c479229a, AbstractC165627oS.A1Y(c2jgA004) ? 1.0f : 0.0f);
            iIntValue = num2.intValue();
            boolean z2 = iIntValue == 0;
            Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C22427AlR(8, c45441zCA0J2, this, c45441zCA0J, c2jgA002, z2));
            Function0 function0A002 = AbstractC76923hg.A00(c479229a, new C22413AlD(5, this, c45441zCA0J2, c2jgA002, c45441zCA0J, c2jgA004, z2));
            Function0 function0A003 = AbstractC76923hg.A00(c479229a, new C22687Apn(36, c2jgA004, this, c2jgA003, jb0));
            if (!z) {
                if (AbstractC165627oS.A1Y(c2jgA002)) {
                }
                c29x = this.A01;
                long jA05 = AbstractC22352AkD.A05(jb0.A0H);
                long jA052 = AbstractC22352AkD.A05(jb0.A0I);
                long jA053 = AbstractC22352AkD.A05(jb0.A04);
                long jA054 = AbstractC22352AkD.A05(jb0.A00);
                Integer num3 = C0RG.A1G;
                C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num3, 0, jA05);
                if (c29x == C29X.A02) {
                    c29x = null;
                }
                C29X c29xA0M = AbstractC22362AkN.A0M(AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29x, c61682qxA0s, 0, jA052), AbstractC165607oQ.A0s(C0RG.A02, 0, jA053), 0, jA054), jb0.A0F, 0);
                Integer num4 = C0RG.A00;
                C29X c29xA0d = AbstractC165607oQ.A0d(c29xA0M, AbstractC165607oQ.A0t(num4, objA002, 2));
                CharSequence charSequence = iIntValue != 0 ? this.A07 : null;
                int i4 = jb0.A0A;
                boolean zA1P = AnonymousClass001.A1P(i4, 1);
                CharSequence charSequence2 = this.A06;
                C22891AtO c22891AtO = new C22891AtO(2, 1, jaq.A00);
                int i5 = jaq.A02;
                int i6 = jb0.A01;
                Typeface typeface = jaq.A03;
                Float fValueOf2 = numValueOf != null ? Float.valueOf(numValueOf.intValue()) : null;
                if (c4j2 instanceof C49932Hw) {
                    fValueOf = null;
                } else {
                    if (!(c4j2 instanceof C36996Hgl)) {
                        throw C18N.A16();
                    }
                    fValueOf = Float.valueOf(((C36996Hgl) c4j2).A00);
                }
                enumC39844Ivp = (EnumC39844Ivp) c2jgA00.A00();
                if (enumC39844Ivp != null) {
                    switch (enumC39844Ivp.ordinal()) {
                        case 0:
                            enumC36892Hf1 = EnumC36892Hf1.A0C;
                            break;
                        case 1:
                            enumC36892Hf1 = EnumC36892Hf1.A08;
                            break;
                        case 2:
                            enumC36892Hf1 = EnumC36892Hf1.A07;
                            break;
                        case 3:
                            enumC36892Hf1 = EnumC36892Hf1.A0B;
                            break;
                        case 4:
                            enumC36892Hf1 = EnumC36892Hf1.A0A;
                            break;
                        case 5:
                            enumC36892Hf1 = EnumC36892Hf1.A09;
                            break;
                        case 6:
                            enumC36892Hf1 = EnumC36892Hf1.A02;
                            break;
                        case 7:
                            enumC36892Hf1 = EnumC36892Hf1.A06;
                            break;
                        case 8:
                            enumC36892Hf1 = EnumC36892Hf1.A05;
                            break;
                        case 9:
                            enumC36892Hf1 = EnumC36892Hf1.A04;
                            break;
                        case 10:
                            enumC36892Hf1 = EnumC36892Hf1.A03;
                            break;
                        case 11:
                            enumC36892Hf1 = EnumC36892Hf1.A0D;
                            break;
                        default:
                            throw C18N.A16();
                    }
                } else {
                    enumC36892Hf1 = null;
                }
                C22893AtQ c22893AtQ = new C22893AtQ(rect, typeface, this.A00, c22891AtO, null, EnumC22923Atv.A02, this.A03, enumC36892Hf1, charSequence2, charSequence, Float.valueOf(fA02), fValueOf2, fValueOf, Integer.valueOf(i5), null, jb0.A0V, jb0.A0U, null, null, Integer.valueOf(i6), Integer.valueOf(i4), null, null, null, function0A00, function0A002, function0A003, null, zA1P, z, false, !zA1P);
                if (this.A08 != null) {
                    c29xA0d = c29xA0d.A00(C61692qy.A01(null, num3, new C36872Heh(this, 46), 2));
                }
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                c2h4A0V.A00(A05(interfaceC44222Kt4A03, c2h4A0V, AbstractC22362AkN.A0O(null, jb0.A0G, 0), jb0.A0S, c42757KKe, jb0.A0X, AbstractC165627oS.A1Y(c2jgA002), AbstractC165627oS.A1Y(c2jgA004), AbstractC165627oS.A1Y(c2jgA003)));
                num = jb0.A0Y;
                if (num == null || (iIntValue2 = num.intValue()) == -1) {
                    enumC49622Gn = null;
                } else if (iIntValue2 == 0) {
                    enumC49622Gn = EnumC49622Gn.FLEX_START;
                } else if (iIntValue2 == 1) {
                    enumC49622Gn = EnumC49622Gn.CENTER;
                } else {
                    if (iIntValue2 != 2) {
                        throw C18N.A16();
                    }
                    enumC49622Gn = EnumC49622Gn.FLEX_END;
                }
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                if (iIntValue != 0) {
                    c2h4A0V2.A00(new C25267BtN(c36894Hf4, c22893AtQ));
                } else {
                    InterfaceC44798L6c interfaceC44798L6c3 = jb0.A0N;
                    CharSequence charSequence3 = this.A07;
                    c2h4A0V2.A00((charSequence3 == null || interfaceC44798L6c3 == null) ? null : new IQW(null, AbstractC22359AkK.A0O(c45441zCA0J, C61682qx.A00(null, C0RG.A0D, 0, AbstractC22352AkD.A05(jb0.A0B)), num4), EnumC65342xb.TEXT_START, null, EnumC36706Hbu.TOP, interfaceC44798L6c3, new C39409IoZ(AbstractC22352AkD.A05(jb0.A0D), AbstractC22352AkD.A05(jb0.A0C)), charSequence3, null, null, jb0.A0E, 0, false));
                    c2h4A0V2.A00(new C25267BtN(c36894Hf4, c22893AtQ));
                    InterfaceC44798L6c interfaceC44798L6c4 = jb0.A0L;
                    CharSequence charSequence4 = this.A07;
                    c2h4A0V2.A00((charSequence4 == null || interfaceC44798L6c4 == null) ? null : new IQW(null, AbstractC22359AkK.A0O(c45441zCA0J2, C61682qx.A00(AbstractC36438HSt.A0i(AbstractC22361AkM.A0L(null, 1), 1, AbstractC165617oR.A04()), C0RG.A0N, 1, AbstractC22352AkD.A05(jb0.A08)), num4), EnumC65342xb.TEXT_START, null, EnumC36706Hbu.TOP, interfaceC44798L6c4, new C39409IoZ(AbstractC22352AkD.A05(jb0.A06), AbstractC22352AkD.A05(jb0.A05)), charSequence4, null, null, jb0.A07, 0, false));
                }
                C26T c26tA0M = C2H5.A0M(c41681s62, c2h4A0V2, null, enumC49622Gn);
                AbstractC138016dJ.A01(c26tA0M, "ti_col");
                c2h4A0V.A00(c26tA0M);
                return AbstractC165617oR.A0J(A05(interfaceC44222Kt4A03, c2h4A0V, AbstractC22362AkN.A0H(null, jb0.A03, 0), jb0.A0R, c42757KKe, jb0.A0T, AbstractC165627oS.A1Y(c2jgA002), AbstractC165627oS.A1Y(c2jgA004), AbstractC165627oS.A1Y(c2jgA003)), c41681s6, c2h4A0V, c29xA0d);
            }
            objA00 = c0k43.getValue();
            objA002 = objA00;
            c29x = this.A01;
            long jA055 = AbstractC22352AkD.A05(jb0.A0H);
            long jA0522 = AbstractC22352AkD.A05(jb0.A0I);
            long jA0532 = AbstractC22352AkD.A05(jb0.A04);
            long jA0542 = AbstractC22352AkD.A05(jb0.A00);
            Integer num32 = C0RG.A1G;
            C61682qx c61682qxA0s2 = AbstractC165607oQ.A0s(num32, 0, jA055);
            if (c29x == C29X.A02) {
            }
            C29X c29xA0M2 = AbstractC22362AkN.A0M(AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29x, c61682qxA0s2, 0, jA0522), AbstractC165607oQ.A0s(C0RG.A02, 0, jA0532), 0, jA0542), jb0.A0F, 0);
            Integer num42 = C0RG.A00;
            C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA0M2, AbstractC165607oQ.A0t(num42, objA002, 2));
            if (iIntValue != 0) {
            }
            int i42 = jb0.A0A;
            boolean zA1P2 = AnonymousClass001.A1P(i42, 1);
            CharSequence charSequence22 = this.A06;
            C22891AtO c22891AtO2 = new C22891AtO(2, 1, jaq.A00);
            int i52 = jaq.A02;
            int i62 = jb0.A01;
            Typeface typeface2 = jaq.A03;
            if (numValueOf != null) {
            }
            if (c4j2 instanceof C49932Hw) {
            }
            enumC39844Ivp = (EnumC39844Ivp) c2jgA00.A00();
            if (enumC39844Ivp != null) {
            }
            C22893AtQ c22893AtQ2 = new C22893AtQ(rect, typeface2, this.A00, c22891AtO2, null, EnumC22923Atv.A02, this.A03, enumC36892Hf1, charSequence22, charSequence, Float.valueOf(fA02), fValueOf2, fValueOf, Integer.valueOf(i52), null, jb0.A0V, jb0.A0U, null, null, Integer.valueOf(i62), Integer.valueOf(i42), null, null, null, function0A00, function0A002, function0A003, null, zA1P2, z, false, !zA1P2);
            if (this.A08 != null) {
            }
            C41681s6 c41681s63 = c479229a.A06;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            c2h4A0V3.A00(A05(interfaceC44222Kt4A03, c2h4A0V3, AbstractC22362AkN.A0O(null, jb0.A0G, 0), jb0.A0S, c42757KKe, jb0.A0X, AbstractC165627oS.A1Y(c2jgA002), AbstractC165627oS.A1Y(c2jgA004), AbstractC165627oS.A1Y(c2jgA003)));
            num = jb0.A0Y;
            if (num == null) {
                enumC49622Gn = null;
            }
            C41681s6 c41681s622 = c2h4A0V3.A00;
            C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s622);
            if (iIntValue != 0) {
            }
            C26T c26tA0M2 = C2H5.A0M(c41681s622, c2h4A0V22, null, enumC49622Gn);
            AbstractC138016dJ.A01(c26tA0M2, "ti_col");
            c2h4A0V3.A00(c26tA0M2);
            return AbstractC165617oR.A0J(A05(interfaceC44222Kt4A03, c2h4A0V3, AbstractC22362AkN.A0H(null, jb0.A03, 0), jb0.A0R, c42757KKe, jb0.A0T, AbstractC165627oS.A1Y(c2jgA002), AbstractC165627oS.A1Y(c2jgA004), AbstractC165627oS.A1Y(c2jgA003)), c41681s63, c2h4A0V3, c29xA0d2);
        }
        if (!(c4j2 instanceof C36996Hgl)) {
            throw C18N.A16();
        }
        int i7 = jb0.A09;
        JZ0 jz04 = jb0.A0P;
        Object objA003 = C2J4.A00(c479229a, new C43756Kke(c479229a, jz04, this, i7, 6), new Object[]{Integer.valueOf(i7), jz04});
        int i22 = jb0.A0J;
        JZ0 jz022 = jb0.A0Q;
        Object objA0022 = C2J4.A00(c479229a, new C43756Kke(c479229a, jz022, this, i22, 7), new Object[]{Integer.valueOf(i22), jz022});
        int i32 = jb0.A02;
        JZ0 jz032 = jb0.A0O;
        C0K4 c0k432 = (C0K4) C2J4.A00(c479229a, new C43756Kke(c479229a, jz032, this, i32, 5), new Object[]{Integer.valueOf(i32), jz032});
        Integer num22 = jb0.A0W;
        Rect rect2 = new Rect(0, 0, 0, 0);
        C24750yX.A0F(displayMetricsA08);
        float fA022 = jaq.A01 / (AbstractC165617oR.A02(c479229a, AbstractC165637oT.A0A(jaq.A00)) / displayMetricsA08.scaledDensity);
        C2JG c2jgA0022 = C2JB.A00(c479229a, C43508Kgb.A00);
        C2JG c2jgA0032 = C2JB.A00(c479229a, HUP.A00(jb0, this, 21));
        C2JG c2jgA0042 = C2JB.A00(c479229a, HUP.A00(jb0, this, 22));
        C45441zC c45441zCA0J3 = AbstractC22355AkG.A0J(c479229a, AbstractC165627oS.A1Y(c2jgA0042) ? 0.0f : 1.0f);
        C45441zC c45441zCA0J22 = AbstractC22355AkG.A0J(c479229a, AbstractC165627oS.A1Y(c2jgA0042) ? 1.0f : 0.0f);
        iIntValue = num22.intValue();
        if (iIntValue == 0) {
        }
        Function0 function0A004 = AbstractC76923hg.A00(c479229a, new C22427AlR(8, c45441zCA0J22, this, c45441zCA0J3, c2jgA0022, z2));
        Function0 function0A0022 = AbstractC76923hg.A00(c479229a, new C22413AlD(5, this, c45441zCA0J22, c2jgA0022, c45441zCA0J3, c2jgA0042, z2));
        Function0 function0A0032 = AbstractC76923hg.A00(c479229a, new C22687Apn(36, c2jgA0042, this, c2jgA0032, jb0));
        if (!z) {
        }
        objA0022 = objA003;
        c29x = this.A01;
        long jA0552 = AbstractC22352AkD.A05(jb0.A0H);
        long jA05222 = AbstractC22352AkD.A05(jb0.A0I);
        long jA05322 = AbstractC22352AkD.A05(jb0.A04);
        long jA05422 = AbstractC22352AkD.A05(jb0.A00);
        Integer num322 = C0RG.A1G;
        C61682qx c61682qxA0s22 = AbstractC165607oQ.A0s(num322, 0, jA0552);
        if (c29x == C29X.A02) {
        }
        C29X c29xA0M22 = AbstractC22362AkN.A0M(AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29x, c61682qxA0s22, 0, jA05222), AbstractC165607oQ.A0s(C0RG.A02, 0, jA05322), 0, jA05422), jb0.A0F, 0);
        Integer num422 = C0RG.A00;
        C29X c29xA0d22 = AbstractC165607oQ.A0d(c29xA0M22, AbstractC165607oQ.A0t(num422, objA0022, 2));
        if (iIntValue != 0) {
        }
        int i422 = jb0.A0A;
        boolean zA1P22 = AnonymousClass001.A1P(i422, 1);
        CharSequence charSequence222 = this.A06;
        C22891AtO c22891AtO22 = new C22891AtO(2, 1, jaq.A00);
        int i522 = jaq.A02;
        int i622 = jb0.A01;
        Typeface typeface22 = jaq.A03;
        if (numValueOf != null) {
        }
        if (c4j2 instanceof C49932Hw) {
        }
        enumC39844Ivp = (EnumC39844Ivp) c2jgA00.A00();
        if (enumC39844Ivp != null) {
        }
        C22893AtQ c22893AtQ22 = new C22893AtQ(rect2, typeface22, this.A00, c22891AtO22, null, EnumC22923Atv.A02, this.A03, enumC36892Hf1, charSequence222, charSequence, Float.valueOf(fA022), fValueOf2, fValueOf, Integer.valueOf(i522), null, jb0.A0V, jb0.A0U, null, null, Integer.valueOf(i622), Integer.valueOf(i422), null, null, null, function0A004, function0A0022, function0A0032, null, zA1P22, z, false, !zA1P22);
        if (this.A08 != null) {
        }
        C41681s6 c41681s632 = c479229a.A06;
        C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s632);
        c2h4A0V32.A00(A05(interfaceC44222Kt4A03, c2h4A0V32, AbstractC22362AkN.A0O(null, jb0.A0G, 0), jb0.A0S, c42757KKe, jb0.A0X, AbstractC165627oS.A1Y(c2jgA0022), AbstractC165627oS.A1Y(c2jgA0042), AbstractC165627oS.A1Y(c2jgA0032)));
        num = jb0.A0Y;
        if (num == null) {
        }
        C41681s6 c41681s6222 = c2h4A0V32.A00;
        C2H4 c2h4A0V222 = AbstractC165627oS.A0V(c41681s6222);
        if (iIntValue != 0) {
        }
        C26T c26tA0M22 = C2H5.A0M(c41681s6222, c2h4A0V222, null, enumC49622Gn);
        AbstractC138016dJ.A01(c26tA0M22, "ti_col");
        c2h4A0V32.A00(c26tA0M22);
        return AbstractC165617oR.A0J(A05(interfaceC44222Kt4A03, c2h4A0V32, AbstractC22362AkN.A0H(null, jb0.A03, 0), jb0.A0R, c42757KKe, jb0.A0T, AbstractC165627oS.A1Y(c2jgA0022), AbstractC165627oS.A1Y(c2jgA0042), AbstractC165627oS.A1Y(c2jgA0032)), c41681s632, c2h4A0V32, c29xA0d22);
    }
}
