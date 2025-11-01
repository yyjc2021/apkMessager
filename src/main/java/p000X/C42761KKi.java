package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.KKi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42761KKi implements InterfaceC44799L6d {
    public static final C42756KKd A02;
    public static final C42756KKd A03;
    public static final C42756KKd A04;
    public static final C42756KKd A05;
    public int A00;
    public InterfaceC44489KxW A01;

    static {
        Integer num = C0RG.A15;
        A03 = new C42756KKd(S2E.A2G, num);
        S2E s2e = S2E.A2o;
        A04 = new C42756KKd(s2e, num);
        A05 = new C42756KKd(s2e, C0RG.A0j);
        A02 = new C42756KKd(S2E.A1p, num);
    }

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        boolean zA0V = C24750yX.A0V(context, interfaceC44222Kt4);
        int iA01 = AbstractC41928Jrt.A01(S2E.A2G, interfaceC44222Kt4);
        int iA012 = AbstractC41928Jrt.A01(S2E.A2z, interfaceC44222Kt4);
        int iA013 = AbstractC41928Jrt.A01(S2E.A0A, interfaceC44222Kt4);
        Integer num = C0RG.A0A;
        C24750yX.A0I(interfaceC44222Kt4, num);
        int iAIi = S27.A00(AbstractC41928Jrt.A03(interfaceC44222Kt4)).AIi(num);
        JZ0 jz0 = new JZ0(zA0V ? 1 : 0, iAIi, AbstractC41928Jrt.A01(S2E.A0P, interfaceC44222Kt4));
        JZ0 jz02 = new JZ0(zA0V ? 1 : 0, iAIi, AbstractC41928Jrt.A01(S2E.A0Q, interfaceC44222Kt4));
        C42756KKd c42756KKd = A03;
        C42756KKd c42756KKd2 = A04;
        int i = this.A00;
        C42756KKd c42756KKd3 = A05;
        C42756KKd c42756KKd4 = A02;
        Integer num2 = C0RG.A01;
        InterfaceC44489KxW interfaceC44489KxW = this.A01;
        Integer num3 = C0RG.A00;
        C18P.A1I(c42756KKd, c42756KKd2);
        C24750yX.A0G(num3, 12);
        C24750yX.A0G(num2, 34);
        JB0 jb0 = new JB0();
        jb0.A0M = c42756KKd;
        jb0.A0K = c42756KKd2;
        jb0.A0A = i;
        jb0.A0V = null;
        jb0.A01 = iA01;
        jb0.A0U = null;
        jb0.A0N = c42756KKd3;
        jb0.A0D = 4;
        jb0.A0C = 4;
        jb0.A0E = zA0V ? 1 : 0;
        jb0.A0W = num3;
        jb0.A0Y = null;
        jb0.A0L = c42756KKd4;
        jb0.A06 = 4;
        jb0.A05 = 4;
        jb0.A07 = zA0V ? 1 : 0;
        jb0.A08 = 10;
        jb0.A0F = 60;
        jb0.A0H = 16;
        jb0.A0I = 10;
        jb0.A04 = 16;
        jb0.A00 = 10;
        jb0.A0B = zA0V ? 1 : 0;
        jb0.A09 = iA012;
        jb0.A0P = jz0;
        jb0.A0J = iA012;
        jb0.A0Q = jz02;
        jb0.A02 = iA013;
        jb0.A0O = jz02;
        jb0.A0S = null;
        jb0.A0G = 12;
        jb0.A0X = num2;
        jb0.A0R = interfaceC44489KxW;
        jb0.A03 = 12;
        jb0.A0T = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jb0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42761KKi) {
                C42761KKi c42761KKi = (C42761KKi) obj;
                if (this.A00 != c42761KKi.A00 || !C24750yX.areEqual(this.A01, c42761KKi.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31 * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsTextInputVariant(maxLines=");
        sbA0k.append(this.A00);
        AbstractC36440HSv.A1R(sbA0k, ", startAddOn=");
        sbA0k.append(", endAddOn=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
