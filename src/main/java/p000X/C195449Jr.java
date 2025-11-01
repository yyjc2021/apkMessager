package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.9Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195449Jr extends C1H4 {
    public InterfaceC187048r6 A00;
    public AED A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, AbstractC480029j.A03(c2h4A0V));
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001f);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A0A, 0, jA05), C0RG.A0D, 0, AbstractC480029j.A03(c2h4A0V));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA13 = AbstractC93734aB.A13(this.A01.A01);
        int iBOW = this.A00.BOW();
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA13, C01942._name_removed__res_0x7f1f0013, iBOW);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A39(true);
        c2imA0Y.A35(false);
        c2imA0Y.A38(false);
        c2imA0Y.A36(false);
        c2imA0Y.A1m(null);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        return AbstractC165617oR.A0H(C2H5.A0E(c41681s62, c2h4A0V2, c29xA002), c41681s6, c2h4A0V);
    }
}
