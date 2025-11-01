package p000X;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.ILk */
/* loaded from: classes8.dex */
public final class C38439ILk extends C1H4 {
    public C29X A00;
    public C40318J9n A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Bitmap bitmap = this.A01.A01;
        Paint paint = (Paint) C2J4.A00(c479229a, C43750KkY.A00(this, 32), new Object[]{Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight())});
        Paint paint2 = (Paint) C2J4.A00(c479229a, C43750KkY.A00(this, 33), AnonymousClass001.A1Z(bitmap.getHeight()));
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C43764Kkm(paint, c479229a, this, 5), new Object[]{bitmap, paint});
        Drawable drawable2 = (Drawable) C2J4.A00(c479229a, new C43764Kkm(paint2, c479229a, this, 4), new Object[]{bitmap});
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (drawable2 != null) {
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
            C29Y c29y = C29X.A02;
            c2h4A0V.A00(new C38525IOs(drawable2, scaleType, AbstractC120875mq.A00(AbstractC22363AkO.A0Q(AbstractC22361AkM.A0L(null, 1), C0RG.A00, 100.0f, 0), 0.4f)));
        }
        if (drawable != null) {
            C29Y c29y2 = C29X.A02;
            c2h4A0V.A00(new C38525IOs(drawable, ImageView.ScaleType.CENTER_CROP, AbstractC22362AkN.A0N(AbstractC22361AkM.A0O(C61672qw.A00(null, C0RG.A00, 75.0f, 0), C0RG.A0Y, 1), 8.0d, 0)));
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29x);
    }
}
