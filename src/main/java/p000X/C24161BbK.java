package p000X;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BbK */
/* loaded from: classes6.dex */
public final class C24161BbK extends C1H4 {
    public InterfaceC22548AnS A00;
    public Function1 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0h, c45761zkA0K);
        InterfaceC22548AnS interfaceC22548AnS = this.A00;
        InterfaceC22548AnS.A01(c2ggA05, interfaceC22548AnS, C0RG.A0Q);
        C29Y c29y = C29X.A02;
        AbstractC22361AkM.A1D(c2ggA05, C61682qx.A00(null, C0RG.A08, 0, Float.floatToRawIntBits(12.0f) | 9221683186994511872L), C0RG.A1G, this.A01, 2);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018330);
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0c);
        long jA04 = AbstractC22363AkO.A04(16.0f);
        Typeface typefaceA01 = C43911wQ.A01(c41681s62.A0C, C0RG.A0C);
        long jA042 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, 0, iCsH);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA04);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V, c2imA0Y, jA042);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c2h4A0V, c2imA0Y, jA042);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0V(c41681s6, c2h4A0V);
    }
}
