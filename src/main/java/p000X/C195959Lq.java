package p000X;

import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.9Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195959Lq extends C1H4 {
    public float A00;
    public Photo A01;
    public Integer A02;
    public Function0 A03;
    public Function2 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        boolean z = this.A05;
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA0d, C0RG.A15, iA1b, z ? AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19009c) : AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190013)), C0RG.A0u, iA1b, z ? AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19009c) : AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190013));
        Integer num = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0P(c29xA00, num, iA1b), C0RG.A0Y, this.A00, 1);
        boolean zA1S = AnonymousClass001.A1S(this.A04);
        C187118rD c187118rDA00 = C187118rD.A00(this, 43);
        Integer num2 = C0RG.A04;
        if (!zA1S) {
            c187118rDA00 = null;
        }
        C29X c29xA01 = C61692qy.A01(c29xA002, num2, c187118rDA00, 2);
        Integer num3 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(c29xA01, num3, null, 2);
        Integer num4 = this.A02;
        if (num4 != null) {
            c29xA012 = AbstractC165637oT.A0Q(c29xA012, num, num4.intValue(), 2);
        }
        Object objA00 = C2J4.A00(c479229a, AZR.A00, new Object[iA1b]);
        C29X c29xA003 = C61682qx.A00(null, num, iA1b, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190043));
        long jA08 = AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190043);
        Integer num5 = C0RG.A0C;
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA003, AbstractC165607oQ.A0s(num5, iA1b, jA08), num, objA00, 2);
        boolean z2 = this.A03 != null;
        C187118rD c187118rDA002 = C187118rD.A00(this, 42);
        if (!z2) {
            c187118rDA002 = null;
        }
        C29X c29xA0U = AbstractC165637oT.A0U(C61692qy.A01(c29xA0N, num3, c187118rDA002, 2), AbstractC480029j.A08(c479229a, 2132031828), iA1b);
        float[] fArr = (float[]) C2J4.A00(c479229a, new C187728sQ(c479229a, 27), new Object[iA1b]);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA004 = C61692qy.A01(null, num, objA00, 2).A00(c29xA0U);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(new C78673l8(null, EnumC78663l7.A18, num5, C0RG.A0T));
        return new C169417vu(AbstractC165607oQ.A0a(C2H5.A0C(c41681s62, c2h4A0V2, c29xA004), c41681s6, c2h4A0V, c29xA012), null, fArr);
    }
}
