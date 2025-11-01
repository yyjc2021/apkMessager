package p000X;

import android.graphics.Typeface;
import java.util.ArrayList;

/* renamed from: X.IMl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38466IMl extends C1H4 {
    public int A00;
    public int A01;
    public C1GB A02;
    public InterfaceC22548AnS A03;
    public Float A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        long jA05 = AbstractC22352AkD.A05(C8t6.A00(num));
        long jA052 = AbstractC22352AkD.A05(C8t6.A00(C0RG.A01));
        Float f = this.A04;
        long jA04 = AbstractC22352AkD.A04(f != null ? f.floatValue() : 18.0f);
        long jA042 = AbstractC165617oR.A04();
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, jA04), 0, jA052), C0RG.A04, 0, jA05), C0RG.A05, 0, jA042);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        String strA0C = c41731sB.A0C(this.A00);
        if (strA0C != null) {
            c29xA00 = AbstractC165637oT.A0U(c29xA00, strA0C, 0);
        }
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA00, AbstractC165617oR.A0S(C0RG.A0u, true), num, true, 0);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        String strA0C2 = c41731sB.A0C(this.A01);
        long jA0C = AbstractC165627oS.A0C();
        int iCsH = this.A03.CsH(C0RG.A0e);
        C29W c29w = C29W.A08;
        Typeface typeface = Typeface.DEFAULT;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, strA0C2, 0, iCsH);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 1, jA0C);
        AbstractC165647oU.A0t(typeface, c2imA0Y, c41731sB, jA042);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC36436HSr.A0C(c2imA0Y, c41731sB, jA042), true, false);
        arrayListA0t2.add(AbstractC165607oQ.A0i(null, c2imA0Y));
        AnonymousClass271 anonymousClass271 = new AnonymousClass271(null, null, null, null, null, arrayListA0t2, false);
        c29xA0N.A01(anonymousClass271.A0J(), c41681s6);
        arrayListA0t.add(anonymousClass271);
        C1GB c1gb = this.A02;
        if (c1gb != null) {
            arrayListA0t.add(c1gb);
        }
        return new AnonymousClass271(null, null, enumC49622Gn, null, null, arrayListA0t, false);
    }
}
