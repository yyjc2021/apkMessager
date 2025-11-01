package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* renamed from: X.9O6 */
/* loaded from: classes5.dex */
public final class C9O6 extends C1H4 {
    public final C45761zk A00;
    public final C1282862g A01;
    public final boolean A02;
    public final boolean A03;

    public C9O6(C45761zk c45761zk, C1282862g c1282862g, boolean z, boolean z2) {
        C24750yX.A0G(c45761zk, 2);
        this.A01 = c1282862g;
        this.A00 = c45761zk;
        this.A03 = z;
        this.A02 = z2;
    }

    public static final C2IK A05(InterfaceC881248q interfaceC881248q, CharSequence charSequence, int i) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC165627oS.A0F());
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(interfaceC881248q.AgU(), charSequence, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(-1);
        AbstractC165627oS.A1M(c2imA0h, interfaceC881248q.BAl(), i, jA0A);
        AbstractC165647oU.A0s(typeface, c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A2Q();
        AbstractC165647oU.A18(c2imA0h, false);
        AbstractC165637oT.A1H(c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A2S();
        AbstractC165637oT.A1I(c2imA0h, false);
        return AbstractC165627oS.A0Z(c29xA00, c2imA0h);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequence;
        C1GB c1gbA05;
        C24750yX.A0G(c479229a, 0);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0B()), C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A01, 1, AbstractC165617oR.A04());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C1282862g c1282862g = this.A01;
        if (!c1282862g.A07) {
            EnumC34131dQ enumC34131dQ = c1282862g.A02;
            if (enumC34131dQ != null) {
                Drawable drawableA09 = this.A00.A09(enumC34131dQ);
                C29X c29xA0P = AbstractC165647oU.A0P(null, C0RG.A00, 0, Double.doubleToRawLongBits(36.0d));
                C49312Fh c49312FhA0X = AbstractC165637oT.A0X(drawableA09, c2h4A0V.A00);
                AbstractC49322Fi.A00(c49312FhA0X, c29xA0P);
                AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0X);
            }
            if (this.A03) {
                CharSequence charSequence2 = c1282862g.A05;
                if (charSequence2 != null) {
                    c2h4A0V.A00(A05(c2h4A0V, charSequence2, 0));
                }
                if (this.A02 && (charSequence = c1282862g.A04) != null) {
                    c1gbA05 = A05(c2h4A0V, charSequence, 1);
                }
            }
            return C2H5.A0H(c41681s6, c2h4A0V, c29xA00, null, null, c28u, enumC49622Gn, enumC25949CKv, false);
        }
        C29X c29xA0P2 = AbstractC165647oU.A0P(null, C0RG.A00, 0, Double.doubleToRawLongBits(36.0d));
        C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V.A00, 0);
        c1071951tA05.A2P(-1);
        AbstractC49322Fi.A00(c1071951tA05, c29xA0P2);
        c1071951tA05.A0D();
        c1gbA05 = c1071951tA05.A01;
        C24750yX.A0C(c1gbA05);
        c2h4A0V.A00(c1gbA05);
        return C2H5.A0H(c41681s6, c2h4A0V, c29xA00, null, null, c28u, enumC49622Gn, enumC25949CKv, false);
    }
}
