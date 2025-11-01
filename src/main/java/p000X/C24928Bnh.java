package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.StringLocaleUtil;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bnh */
/* loaded from: classes6.dex */
public final class C24928Bnh extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("AttachmentPreviewItemComponent");
    public BQA A00;
    public Function1 A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        BQA bqa = this.A00;
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C22688Apo(44, c479229a, this), new Object[]{bqa.A01, bqa.A00});
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(64.0d);
        Integer num = C0RG.A00;
        C2IK c2ikA0Z = null;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6);
        ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
        shapeDrawableA0G.getPaint().setColor(16777215);
        shapeDrawableA0G.getPaint().setAlpha(178);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, num, 0, jA0E), num2, 0, jA0E), num, C28u.FLEX_END, 1);
        long jA05 = AbstractC22357AkI.A05();
        C29X c29xA003 = C61682qx.A00(c29xA01, C0RG.A08, 0, jA05);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA012 = C61692qy.A01(c29xA003, num3, c2gd, 1);
        long jA07 = AbstractC22356AkH.A07();
        Integer num4 = C0RG.A0N;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22361AkM.A0K(C61692qy.A01(C61682qx.A00(C61682qx.A00(c29xA012, num4, 1, jA07), num3, 1, jA07), num4, AbstractC480029j.A08(c2h4A0O, 2132018759), 0), 0), new C22611AoV(this, 27), 2);
        LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(shapeDrawableA0G, c45761zkA0O.A0A(EnumC34131dQ.A2L, -16777216));
        C41681s6 c41681s62 = c2h4A0O.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        c2ggA05.A2T(layerDrawableA0F);
        AbstractC49322Fi.A00(c2ggA05, c29xA0W);
        c2h4A0O.A00(AbstractC165617oR.A0C(c2ggA05));
        Long l = bqa.A02;
        if (l != null) {
            long jLongValue = l.longValue();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long minutes = timeUnit.toMinutes(jLongValue);
            String strA00 = StringLocaleUtil.A00("%01d:%02d", Long.valueOf(minutes), Long.valueOf(timeUnit.toSeconds(jLongValue) - TimeUnit.MINUTES.toSeconds(minutes)));
            C29X c29xA004 = C61682qx.A00(AbstractC165637oT.A0I(C61692qy.A01(null, num3, c2gd, 1), 4.0d, 1), C0RG.A15, 1, jA05);
            long jA0A = AbstractC165637oT.A0A(10.0f);
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
            Typeface typeface = Typeface.DEFAULT;
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s62, strA00, 0);
            c2imA0h.A2z(null);
            c2imA0h.A2o(-1);
            AbstractC165637oT.A1D(c2h4A0O, c2imA0h, 0, jA0A);
            AbstractC165647oU.A0r(typeface, c2h4A0O, c2imA0h, jA04);
            c2imA0h.A2Q();
            c2imA0h.A2k(0);
            c2imA0h.A31(enumC49722Gy);
            c2imA0h.A2V();
            c2imA0h.A37(false);
            c2imA0h.A2m(0);
            c2imA0h.A2T();
            c2imA0h.A33(null);
            AbstractC165647oU.A17(c2imA0h, AbstractC165627oS.A07(c2h4A0O, c2imA0h, jA04), true, false);
            c2ikA0Z = AbstractC165627oS.A0Z(c29xA004, c2imA0h);
        }
        return AbstractC165607oQ.A0Y(c2ikA0Z, c41681s6, c2h4A0O, c29xA002);
    }
}
