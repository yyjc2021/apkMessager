package p000X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kp3 */
/* loaded from: classes8.dex */
public final class C44008Kp3 extends C0RQ implements Function2 {
    public final /* synthetic */ Drawable $iconDrawable;
    public final /* synthetic */ int $imageStrokeColor;
    public final /* synthetic */ int $itemGap;
    public final /* synthetic */ int $itemHeight;
    public final /* synthetic */ int $itemImageStrokeWidth;
    public final /* synthetic */ int $itemWidth;
    public final /* synthetic */ C120855mo $lazyCollectionController;
    public final /* synthetic */ float $ratio;
    public final /* synthetic */ List $ringAlphas;
    public final /* synthetic */ int $ringStrokeGap;
    public final /* synthetic */ int $ringStrokeWidth;
    public final /* synthetic */ List $scaleFactors;
    public final /* synthetic */ IM8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44008Kp3(Drawable drawable, C120855mo c120855mo, IM8 im8, List list, List list2, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(2);
        this.$ratio = f;
        this.$scaleFactors = list;
        this.$itemGap = i;
        this.$itemWidth = i2;
        this.$ringStrokeWidth = i3;
        this.$ringStrokeGap = i4;
        this.this$0 = im8;
        this.$itemHeight = i5;
        this.$imageStrokeColor = i6;
        this.$ringAlphas = list2;
        this.$iconDrawable = drawable;
        this.$itemImageStrokeWidth = i7;
        this.$lazyCollectionController = c120855mo;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C41681s6 c41681s6;
        C120955my c120955my = (C120955my) obj;
        C40333JAc c40333JAc = (C40333JAc) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c120955my, c40333JAc);
        float f = this.$ratio;
        float f2 = f / (f - 1.0f);
        List list = this.$scaleFactors;
        int i = c40333JAc.A00;
        float fA00 = C18N.A00(((C45441zC) list.get(i)).A00);
        float f3 = this.$itemGap + (this.$itemWidth * fA00) + (((fA00 * f2) - f2) * (this.$ringStrokeWidth + this.$ringStrokeGap) * 2);
        C43982KoZ c43982KoZA00 = C43982KoZ.A00(this.$lazyCollectionController, 30);
        C45441zC c45441zC = (C45441zC) this.$scaleFactors.get(i);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(AbstractC22361AkM.A0Q(num, 0, ((int) f3) | 9221401712017801216L), num2, 0, 9221401712017801216L | this.$itemHeight);
        int i2 = this.$itemWidth;
        int i3 = this.$imageStrokeColor;
        C45441zC c45441zC2 = (C45441zC) this.$ringAlphas.get(i);
        Drawable drawable = this.$iconDrawable;
        int i4 = this.$ringStrokeWidth;
        int i5 = this.$ringStrokeGap;
        int i6 = this.$itemImageStrokeWidth;
        long j = i2 | 9221401712017801216L;
        C29X c29xA002 = C61682qx.A00(null, num, 0, j);
        Integer num3 = C0RG.A0Y;
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC22361AkM.A0O(c29xA002, num3, zA0Q ? 1 : 0), C0RG.A01, 0);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, c28u, zA0Q ? 1 : 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA012 = C61692qy.A01(c29xA01, num3, c2gd, zA0Q ? 1 : 0);
        C43994Kop c43994Kop = new C43994Kop(10, c40333JAc, c43982KoZA00);
        Integer num4 = C0RG.A1G;
        C29X c29xA013 = C61692qy.A01(c29xA012, num4, c43994Kop, 2);
        C41681s6 c41681s62 = c120955my.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        long j2 = (i2 + ((i5 + i4) * 2)) | 9221401712017801216L;
        C29X c29xA0O = AbstractC22359AkK.A0O(c45441zC, AbstractC22359AkK.A0O(c45441zC, C61682qx.A00(C61682qx.A00(null, num2, 0, j2), num, 0, j2), num4), C0RG.A1O);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        String str = c40333JAc.A04;
        if (str == null || str.length() == 0) {
            ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
            Paint paint = shapeDrawableA0G.getPaint();
            Integer num5 = c40333JAc.A01;
            paint.setColor(num5 != null ? num5.intValue() : (c40333JAc.A05.hashCode() & 16777215) | (-16777216));
            C29X c29xA014 = C61692qy.A01(c29xA0P, num, shapeDrawableA0G, 2);
            c41681s6 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            long jA07 = AbstractC22357AkI.A07();
            AbstractC22358AkJ.A1B(new C25269BtP(drawable, ImageView.ScaleType.CENTER_CROP, C61682qx.A00(C61682qx.A00(null, num, 0, jA07), num2, 0, jA07)), c41681s6, c2h4A0V3, c2h4A0V2, c29xA014);
        } else {
            c41681s6 = c2h4A0V2.A00;
            AbstractC22358AkJ.A1B(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, C53V.A05, C5LL.A02(str, null), null, null, "MetaAIItemSelector", MapboxConstants.ANIMATION_DURATION_SHORT, false, zA0Q), c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V2, c29xA0P);
        }
        AbstractC22355AkG.A1J(c41681s6, null, c2h4A0V2, C61692qy.A01(C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num, c28u, zA0Q ? 1 : 0), num3, c2gd, zA0Q ? 1 : 0), num, 0, j), num2, 0, j), num, new C37138Hj9(i3, i6), 2));
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num, c28u, zA0Q ? 1 : 0), num3, c2gd, zA0Q ? 1 : 0), num, 0, j2), num2, 0, j2);
        Integer num6 = c40333JAc.A01;
        AbstractC22358AkJ.A1B(C2H5.A0Z(c41681s6, null, AbstractC22359AkK.A0O(c45441zC2, C61692qy.A01(c29xA003, num, new C37138Hj9(num6 != null ? num6.intValue() : (c40333JAc.A05.hashCode() & 16777215) | (-16777216), i4), 2), num)), c41681s63, c2h4A0V2, c2h4A0V, c29xA0O);
        return C2H5.A0Z(c41681s62, c2h4A0V, c29xA013);
    }
}
