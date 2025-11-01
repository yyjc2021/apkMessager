package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IKC extends C1H4 {
    public Function0 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(30.0d);
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num2 = C0RG.A00;
        C29X c29xA0J = AbstractC165637oT.A0J(C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0), 100.0d, zA1b ? 1 : 0);
        long jA08 = AbstractC22358AkJ.A08();
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0W = AbstractC22362AkN.A0W(c29xA0J, AbstractC165607oQ.A0r(zA1b ? 1 : 0, jA08), zA1b ? 1 : 0, jA0B);
        Integer num3 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(c29xA0W, num3, zA1b ? 1 : 0, jA0B);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA003 = C61672qw.A00(null, num2, 73.0f, zA1b ? 1 : 0);
        Integer num4 = C0RG.A01;
        C29X c29xA0M = AbstractC165637oT.A0M(C61672qw.A00(c29xA003, num4, 100.0f, zA1b ? 1 : 0), AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, jA08), zA1b ? 1 : 0, AbstractC165627oS.A0G());
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num3, 4.0d, zA1b ? 1 : 0);
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132018306);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A06;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V3.A00(new IQY(null, c29xA0O, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA08, null, null, null, 1, zA1b ? 1 : 0, zA1b));
        AbstractC165627oS.A1I(new IQY(null, null, enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A02, c39687ItF, AbstractC480029j.A08(c2h4A0V3, 2132018305), null, null, null, 2, zA1b ? 1 : 0, zA1b), c41681s63, c2h4A0V3, c2h4A0V2, c29xA0M);
        C29X c29xA0M2 = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num2, 27.0f, zA1b ? 1 : 0), num4, 100.0f, zA1b ? 1 : 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        Drawable drawableA07 = AbstractC480029j.A07(c2h4A0V4, R.drawable.ig_illustrations_illo_ai_studio_refresh);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA07, c2h4A0V4.A00, zA1b ? 1 : 0);
        c49312FhA0g.A2T(scaleType);
        c49312FhA0g.A2P();
        AbstractC165627oS.A1I(c49312FhA0g.A2N(), c41681s63, c2h4A0V4, c2h4A0V2, c29xA0M2);
        c2h4A0V.A00(C2H5.A0W(c41681s62, c2h4A0V2, c29xA002));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132018279);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A1O;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0G;
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A04;
        C29X c29xA004 = new C29X(null, null).A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0G, zA1b ? 1 : 0, AbstractC165617oR.A06()), num, zA1b ? 1 : 0, jA0B));
        Function0 function0 = this.A00;
        Integer numA0n = AbstractC36436HSr.A0n();
        return AbstractC165607oQ.A0Y(new C38563IQe(c29xA004, null, enumC40033Iyx2, null, null, enumC40024Iyo, enumC40028Iys2, strA082, num2, num2, num4, numA0n, numA0n, function0, true), c41681s6, c2h4A0V, c29xA00);
    }
}
