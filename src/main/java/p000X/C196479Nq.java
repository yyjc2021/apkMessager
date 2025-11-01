package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.9Nq */
/* loaded from: classes5.dex */
public final class C196479Nq extends C1H4 {
    public final int A00;
    public final int A01;
    public final Drawable A02;
    public final C4H5 A03;
    public final EnumC134246Ry A04;
    public final Integer A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final C1GB A09;
    public final Integer A0A;
    public final boolean A0B;

    public C196479Nq(Drawable drawable, C1GB c1gb, C4H5 c4h5, EnumC134246Ry enumC134246Ry, Integer num, Integer num2, int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A08 = i;
        this.A0A = num;
        this.A07 = i2;
        this.A06 = i3;
        this.A01 = i4;
        this.A00 = i5;
        this.A04 = enumC134246Ry;
        this.A05 = num2;
        this.A02 = drawable;
        this.A03 = c4h5;
        this.A0B = z;
        this.A09 = c1gb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC480029j.A01(c479229a)), 0, AbstractC480029j.A03(c479229a)), C0RG.A0u, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190039)), C0RG.A1G, new C22405Al5(this, 11), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C1GB c1gbA0C = this.A09;
        if (c1gbA0C == null) {
            if (this.A0B) {
                C9JV c9jvA05 = C9PX.A05(c2h4A0V.A00);
                C9PX c9px = c9jvA05.A00;
                c9px.A05 = fbUserSessionA0G;
                BitSet bitSet = c9jvA05.A02;
                bitSet.set(1);
                c9px.A04 = this.A02;
                bitSet.set(2);
                c9px.A02 = this.A01;
                c9px.A00 = this.A00;
                c9px.A01 = ((AbstractC88894Cm) c9jvA05).A02.A05(C01882._name_removed__res_0x7f190014);
                c9jvA05.A02.set(0);
                c9jvA05.A0H();
                c9jvA05.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f19000d);
                c9jvA05.A1P(2132344832);
                c9jvA05.A1K(C01882._name_removed__res_0x7f19001a);
                c9jvA05.A1A(C01882._name_removed__res_0x7f19001a);
                c1gbA0C = c9jvA05.A2N();
                C24750yX.A0C(c1gbA0C);
            } else {
                C2GG c2ggA05 = C2GF.A05(c2h4A0V.A00);
                c2ggA05.A2T(this.A02);
                c2ggA05.A0H();
                c2ggA05.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f19000d);
                c2ggA05.A1K(C01882._name_removed__res_0x7f19001a);
                c2ggA05.A1A(C01882._name_removed__res_0x7f19001a);
                c1gbA0C = AbstractC165617oR.A0C(c2ggA05);
            }
        }
        c2h4A0V.A00(c1gbA0C);
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, this.A08);
        long jA05 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190031);
        int i = this.A07;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA08, 0, i);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA05);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c2h4A0V2, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        Integer num = this.A0A;
        if (num != null) {
            String strA082 = AbstractC480029j.A08(c2h4A0V2, num.intValue());
            long jA052 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190017);
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s63, strA082, 0, this.A06);
            AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, 0, jA052);
            AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y2, jA04);
            c2imA0Y2.A30(null);
            AbstractC165647oU.A18(c2imA0Y2, false);
            AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y2, jA04), true, false);
            AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y2);
        }
        return AbstractC165607oQ.A0c(C2H5.A0P(c41681s62, c2h4A0V2, c28u), c41681s6, c2h4A0V, c29xA01);
    }
}
