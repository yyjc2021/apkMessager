package p000X;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.JkU */
/* loaded from: classes8.dex */
public final class C41614JkU {
    public View A00;
    public Map A01;
    public Map A02;
    public static final TypeEvaluator A03 = C42054Juf.A00;
    public static final Property A05 = new C37203HkL(6);
    public static final Matrix A04 = new C37049Hhi();

    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(View view, C41614JkU c41614JkU, boolean z) {
        Matrix matrix;
        ImageView.ScaleType scaleType;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                A00(AbstractC36436HSr.A0L(i, viewGroup), c41614JkU, z);
            }
        }
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (imageView.getVisibility() != 0 || imageView.getDrawable() == null) {
                return;
            }
            Rect rectA0Z = AbstractC36435HSq.A0Z(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            Map map = z ? c41614JkU.A02 : c41614JkU.A01;
            Drawable drawable = imageView.getDrawable();
            if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0 || (scaleType = imageView.getScaleType()) == null) {
                matrix = new Matrix(imageView.getImageMatrix());
            } else {
                int i2 = AbstractC40552JIt.A00[scaleType.ordinal()];
                if (i2 == 1) {
                    Drawable drawable2 = imageView.getDrawable();
                    matrix = AbstractC36435HSq.A0T();
                    matrix.postScale(AbstractC36435HSq.A04(imageView) / drawable2.getIntrinsicWidth(), AbstractC36435HSq.A05(imageView) / drawable2.getIntrinsicHeight());
                } else if (i2 == 2) {
                    Drawable drawable3 = imageView.getDrawable();
                    int intrinsicWidth = drawable3.getIntrinsicWidth();
                    float fA04 = AbstractC36435HSq.A04(imageView);
                    float f = intrinsicWidth;
                    int intrinsicHeight = drawable3.getIntrinsicHeight();
                    float fA05 = AbstractC36435HSq.A05(imageView);
                    float f2 = intrinsicHeight;
                    float fMax = Math.max(fA04 / f, fA05 / f2);
                    int iRound = Math.round((fA04 - (f * fMax)) / 2.0f);
                    int iRound2 = Math.round((fA05 - (f2 * fMax)) / 2.0f);
                    matrix = AbstractC36435HSq.A0T();
                    matrix.postScale(fMax, fMax);
                    matrix.postTranslate(iRound, iRound2);
                }
            }
            J3R j3r = new J3R();
            j3r.A01 = rectA0Z;
            j3r.A00 = matrix;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(view, j3r);
        }
    }
}
