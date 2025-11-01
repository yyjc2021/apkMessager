package p000X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public final class ION extends C1H4 {
    public C53V A00;
    public static final RectF A02 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public static final Rect A01 = new Rect(0, 0, 0, 0);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A01;
        C29X c29xA05 = AbstractC36441HSw.A05(C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.ABSOLUTE, 1));
        Integer num3 = C0RG.A0j;
        C29X c29xA01 = C61692qy.A01(c29xA05, num3, true, 2);
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A1g, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(this.A00.A04, A02, null));
        shapeDrawable.setPadding(A01);
        shapeDrawable.getPaint().setColor(iA03);
        C29X c29xA012 = C61692qy.A01(c29xA01, num, shapeDrawable, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num2, 0.0f, 1);
        Integer num4 = C0RG.A0C;
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA00, AbstractC165607oQ.A0q(num4, 0.0f, 1), num3, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0O;
        C24750yX.A0I(c2h4A0V2, enumC40032Iyw);
        Drawable drawableA09 = AbstractC42038JuL.A09(c2h4A0V2, enumC40032Iyw, null, null);
        C24750yX.A0G(drawableA09, zA1b ? 1 : 0);
        AbstractC165627oS.A1I(new C38594IRl(new PorterDuffColorFilter(AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A1h, null), PorterDuff.Mode.SRC_IN), null, null, ImageView.ScaleType.CENTER_CROP, null, null, new C5M2(drawableA09), null, AbstractC36441HSw.A06(null, num, num4, zA1b ? 1 : 0), "MetaAIMediaGridFailedStateComponent", zA1b ? 1 : 0, zA1b, true), c41681s62, c2h4A0V2, c2h4A0V, c29xA0N);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA012);
    }
}
