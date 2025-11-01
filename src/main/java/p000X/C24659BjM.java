package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BjM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24659BjM extends C1H4 {
    public EnumC40032Iyw A00;
    public EnumC40033Iyx A01;
    public EnumC40033Iyx A02;
    public EnumC40028Iys A03;
    public String A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long j = ((C2H6) C2J4.A00(c479229a, new C43750KkY(c479229a, 34), AbstractC22352AkD.A1b(c479229a))).A00;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        int iA02 = AbstractC165617oR.A02(c479229a, j);
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0Q(AbstractC22360AkL.A0W(AbstractC22362AkN.A0N(AbstractC165637oT.A0R(C61692qy.A01(c29xA0P, C0RG.A05, new C37262Hm3(iA02, iA02, iA02, iA02), 2), C0RG.A0N, 2, true), 12.0d, 0), new C43992Kon(this, 29), 2), num, AbstractC42038JuL.A03(c479229a, this.A01, null), 2), C0RG.A01, null, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Drawable drawableA09 = AbstractC42038JuL.A09(c2h4A0V2, this.A00, null, Integer.valueOf(AbstractC42038JuL.A03(c2h4A0V2, this.A02, null)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        long jA03 = AbstractC165617oR.A03();
        Integer num2 = C0RG.A0A;
        C29X c29xA0O = AbstractC22363AkO.A0O(C61682qx.A00(null, num2, 0, jA03), num, 24.0d, 0);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA09, c2h4A0V2.A00, 0);
        AbstractC22357AkI.A19(scaleType, c29xA0O, c49312FhA0g);
        AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA0g);
        String str = this.A04;
        EnumC40028Iys enumC40028Iys = this.A03;
        c2h4A0V2.A00(new IQY(null, AbstractC165637oT.A0O(null, num2, 4.0d, 0), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39687ItF.A00, str, null, null, null, 1, 0, false));
        return AbstractC22354AkF.A0b(C2H5.A02(c41681s62, c2h4A0V2), c41681s6, c2h4A0V, c29xA01);
    }
}
