package p000X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;

/* renamed from: X.IQq */
/* loaded from: classes8.dex */
public final class C38574IQq extends C1H4 {
    public final float[] A00;
    public final C2H6 A01;
    public final Float A02;
    public final Float A03;
    public static final RectF A05 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public static final Rect A04 = new Rect(0, 0, 0, 0);

    public C38574IQq(C2H6 c2h6, Float f, Float f2, float[] fArr) {
        this.A01 = c2h6;
        this.A03 = f;
        this.A02 = f2;
        this.A00 = fArr;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = C29X.A02;
        Float f = this.A03;
        C29X c29xA00 = f != null ? C61672qw.A00(null, C0RG.A00, f.floatValue(), 0) : c29x;
        C2H6 c2h6 = this.A01;
        C29X c29xA0i = c2h6 != null ? AbstractC36438HSt.A0i(null, 0, c2h6.A00) : c29x;
        Float f2 = this.A02;
        C29X c29xA002 = c29x.A00(c29x).A00(c29xA00).A00(c29xA0i).A00(f2 != null ? C61672qw.A00(null, C0RG.A01, f2.floatValue(), 0) : c29x);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        BZ9 bz9A05 = C25444Bwi.A05(c41681s62);
        C39015Ien c39015Ien = new C39015Ien();
        c39015Ien.A01(AbstractC41986JtH.A00(c2h4A0V, EnumC39837Ivi.A04));
        c39015Ien.A02(AbstractC41986JtH.A00(c2h4A0V, EnumC39837Ivi.A07));
        C40832JUj c40832JUj = c39015Ien.A00;
        c40832JUj.A0H = true;
        c40832JUj.A05 = (AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A33, null) & 16777215) | (c40832JUj.A05 & (-16777216));
        c40832JUj.A09 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A34, null);
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 1);
        c39015Ien.A04(C41837JqI.A00(AbstractC41986JtH.A03(c2h4A0V)).AQA(num));
        float fA00 = AbstractC41986JtH.A00(c2h4A0V, EnumC39837Ivi.A05);
        if (fA00 < 0.0f) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("Given invalid dropoff value: ", fA00));
        }
        c40832JUj.A00 = fA00;
        c40832JUj.A02 = 0.1f;
        c40832JUj.A0E = 300L;
        bz9A05.A2Q(c39015Ien.A00());
        bz9A05.A0q(100.0f);
        bz9A05.A0b(100.0f);
        Integer num2 = C0RG.A01;
        C29X c29xA0Q = AbstractC165647oU.A0Q(C61672qw.A00(AbstractC22361AkM.A0O(null, num2, 1), C0RG.A0C, 0.0f, 1), num, num2, 100.0f, 0);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(this.A00, A05, null));
        shapeDrawable.setPadding(A04);
        shapeDrawable.getPaint().setColor(AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A32, null));
        bz9A05.A2P(C2H5.A0Q(c41681s62, AbstractC165637oT.A0R(C61692qy.A01(c29xA0Q, num, shapeDrawable, 2), C0RG.A0j, 2, true)));
        C25444Bwi c25444BwiA2N = bz9A05.A2N();
        C24750yX.A0C(c25444BwiA2N);
        return AbstractC165607oQ.A0a(c25444BwiA2N, c41681s6, c2h4A0V, c29xA002);
    }
}
