package p000X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;

/* renamed from: X.IOh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38514IOh extends C1H4 {
    public int A00;
    public C53V A01;
    public static final RectF A03 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public static final Rect A02 = new Rect(0, 0, 0, 0);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A01;
        C29X c29xA05 = AbstractC36441HSw.A05(C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.ABSOLUTE, 1));
        Integer num3 = C0RG.A0j;
        C29X c29xA01 = C61692qy.A01(c29xA05, num3, true, 2);
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A1x, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(this.A01.A04, A03, null));
        shapeDrawable.setPadding(A02);
        shapeDrawable.getPaint().setColor(iA03);
        C29X c29xA012 = C61692qy.A01(c29xA01, num, shapeDrawable, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA013 = C61692qy.A01(AbstractC22363AkO.A0P(null, num2, 0.0f), num3, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA09 = AbstractC480029j.A09(c2h4A0V2, Integer.valueOf(this.A00), 2132026596);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0k;
        AbstractC165627oS.A1I(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2S, enumC40028Iys, C39687ItF.A00, strA09, null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA013);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA012);
    }
}
