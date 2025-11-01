package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R$color.C01872;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9KD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KD extends C1H4 {
    public C29X A00;
    public String A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A00;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = c29x.A00(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A1G, new C22399Akz(this, 48))));
        String str = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        Typeface typefaceA01 = C43911wQ.A01(c41681s6.A0C, C0RG.A0C);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        int iA03 = c479229a.BAl().A03(C01872._name_removed__res_0x7f180095);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, str, 0, iA03);
        AbstractC165637oT.A1D(c479229a, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c479229a, c2imA0Y, jA04);
        AbstractC165627oS.A1L(c2imA0Y, null, 0);
        c2imA0Y.A2V();
        c2imA0Y.A37(true);
        c2imA0Y.A2m(0);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c479229a, c2imA0Y, jA04), true, false);
        return AbstractC165627oS.A0Z(c29xA00, c2imA0Y);
    }
}
