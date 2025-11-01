package p000X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bpx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25068Bpx extends C1H4 {
    public CJ1 A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public Map A04;
    public Function0 A05;
    public C08Q A06;
    public C08R A07;

    private final C26T A05(ShapeDrawable shapeDrawable, C1GB c1gb, InterfaceC881248q interfaceC881248q, Function2 function2, long j, long j2, long j3, boolean z) {
        C23950we c23950we = new C23950we();
        C23950we c23950we2 = new C23950we();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0M = AbstractC165637oT.A0M(AbstractC165647oU.A0P(null, num, 0, j), AbstractC22353AkE.A0m(0, j2), 0, j3);
        Paint paint = shapeDrawable.getPaint();
        MigColorScheme migColorScheme = this.A01;
        paint.setColor(z ? migColorScheme.B7M() : migColorScheme.Arx());
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(C61692qy.A01(c29xA0M, num, shapeDrawable, 2), C0RG.A04, new C29707Dx0(4, c23950we, c23950we2), 2), new C22667ApT(14, c23950we, c23950we2, function2), 2);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return C2H5.A0B(c41681s6AgU, AbstractC22360AkL.A0O(c1gb, c41681s6AgU), c29xA0W);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190027);
        long jA052 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190014);
        long jA053 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190061);
        C271818c c271818cA00 = C271818c.A00(66287);
        ShapeDrawable shapeDrawable = (ShapeDrawable) C2J4.A00(c479229a, C29446Dsl.A00, new Object[0]);
        CJ1 cj1 = this.A00;
        if ((cj1 == CJ1.A02 && this.A03.length() == 0) || cj1 == CJ1.A03) {
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A00;
            C29X c29xA0M = AbstractC165637oT.A0M(AbstractC165647oU.A0P(null, num, 0, jA05), AbstractC22353AkE.A0m(0, jA052), 0, jA053);
            C41681s6 c41681s6AgU = c2h4A0V2.AgU();
            c2h4A0V2.A00(C2H5.A0F(c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA0M));
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A68;
            MigColorScheme migColorScheme = this.A01;
            EnumC45781zm enumC45781zm = EnumC45781zm.A05;
            C1GB c4a4 = new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, EnumC45771zl.SIZE_36, null, enumC45781zm, migColorScheme, C0RG.A01);
            Function2 function2A00 = C22595AoE.A00(this, 22);
            long jA04 = AbstractC165617oR.A04();
            c2h4A0V2.A00(A05(shapeDrawable, c4a4, c2h4A0V2, function2A00, jA05, jA04, jA053, true));
            C29X c29xA0M2 = AbstractC165637oT.A0M(AbstractC165647oU.A0P(null, num, 0, jA05), AbstractC22353AkE.A0m(0, jA052), 0, jA04);
            C41681s6 c41681s6AgU2 = c2h4A0V2.AgU();
            c2h4A0V2.A00(C2H5.A0F(c41681s6AgU2, AbstractC165627oS.A0V(c41681s6AgU2), c29xA0M2));
            return AbstractC165617oR.A0H(C2H5.A0U(c41681s62, c2h4A0V2), c41681s6, c2h4A0V);
        }
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        String str = this.A02;
        String str2 = this.A03;
        Map map = this.A04;
        Function2 e44 = new E44(this, str, str2, AnonymousClass001.A0c("emoji_placeholder_1", map));
        C29Y c29y2 = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(26.0d);
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jDoubleToRawLongBits);
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jDoubleToRawLongBits);
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c271818cA00.get();
        String strA0c = AnonymousClass001.A0c("emoji_placeholder_1", map);
        int i = AbstractC143086mX.A00;
        Drawable drawableAlc = ((C2IP) interfaceC77103i2).Alc(strA0c, i);
        if (drawableAlc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41681s6 c41681s65 = c2h4A0V4.A00;
        c2h4A0V4.A00(A05(shapeDrawable, AbstractC22354AkF.A0e(c29xA002, AbstractC165637oT.A0X(drawableAlc, c41681s65)), c2h4A0V4, e44, jA05, jA052, jA053, false));
        Function2 e442 = new E44(this, str, str2, AnonymousClass001.A0c("emoji_placeholder_2", map));
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num2, 0, jDoubleToRawLongBits), num3, 0, jDoubleToRawLongBits);
        Drawable drawableAlc2 = ((C2IP) ((InterfaceC77103i2) c271818cA00.get())).Alc(AnonymousClass001.A0c("emoji_placeholder_2", map), i);
        if (drawableAlc2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C1GB c1gbA0e = AbstractC22354AkF.A0e(c29xA003, AbstractC165637oT.A0X(drawableAlc2, c41681s65));
        long jA042 = AbstractC165617oR.A04();
        c2h4A0V4.A00(A05(shapeDrawable, c1gbA0e, c2h4A0V4, e442, jA05, jA042, jA053, false));
        Function2 function2A002 = C22595AoE.A00(this, 23);
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A5n;
        MigColorScheme migColorScheme2 = this.A01;
        EnumC45781zm enumC45781zm2 = EnumC45781zm.A04;
        c2h4A0V4.A00(A05(shapeDrawable, new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ2, EnumC45771zl.SIZE_32, null, enumC45781zm2, migColorScheme2, C0RG.A01), c2h4A0V4, function2A002, jA05, jA052, jA042, false));
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0U(c41681s64, c2h4A0V4), c41681s64, c2h4A0V3);
        Function2 e443 = new E44(this, str, str2, AnonymousClass001.A0c("emoji_placeholder_3", map));
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num2, 0, jDoubleToRawLongBits), num3, 0, jDoubleToRawLongBits);
        Drawable drawableAlc3 = ((C2IP) ((InterfaceC77103i2) c271818cA00.get())).Alc(AnonymousClass001.A0c("emoji_placeholder_3", map), i);
        if (drawableAlc3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41681s6 c41681s66 = c2h4A0P.A00;
        c2h4A0P.A00(A05(shapeDrawable, AbstractC22354AkF.A0e(c29xA004, AbstractC165637oT.A0X(drawableAlc3, c41681s66)), c2h4A0P, e443, jA05, jA042, jA052, false));
        Function2 e444 = new E44(this, str, str2, AnonymousClass001.A0c("emoji_placeholder_4", map));
        C29X c29xA005 = C61682qx.A00(C61682qx.A00(null, num2, 0, jDoubleToRawLongBits), num3, 0, jDoubleToRawLongBits);
        Drawable drawableAlc4 = ((C2IP) ((InterfaceC77103i2) c271818cA00.get())).Alc(AnonymousClass001.A0c("emoji_placeholder_4", map), i);
        if (drawableAlc4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c2h4A0P.A00(A05(shapeDrawable, AbstractC22354AkF.A0e(c29xA005, AbstractC165637oT.A0X(drawableAlc4, c41681s66)), c2h4A0P, e444, jA05, jA042, jA042, false));
        return AbstractC165617oR.A0H(C2H5.A0U(c41681s64, c2h4A0P), c41681s63, c2h4A0V3);
    }
}
