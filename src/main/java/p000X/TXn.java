package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes11.dex */
public final class TXn implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ C59143Tj7 A00;

    public TXn(C59143Tj7 c59143Tj7) {
        this.A00 = c59143Tj7;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107 A[PHI: r1
      0x0107: PHI (r1v20 float) = (r1v16 float), (r1v21 float) binds: [B:89:0x0105, B:85:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        C24750yX.A0G(scaleGestureDetector, 0);
        C59143Tj7 c59143Tj7 = this.A00;
        Integer num = c59143Tj7.A0R;
        if (num == C0RG.A00 || num == C0RG.A0Y) {
            if (c59143Tj7.A0Z) {
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                c59143Tj7.A0H.getLocationInWindow(iArrA1Z);
                c59143Tj7.A0B = iArrA1Z[0];
                c59143Tj7.A0C = iArrA1Z[1];
                Context context = c59143Tj7.A0D;
                C24750yX.A0G(context, 1);
                C56366S3k c56366S3k = new C56366S3k(context);
                FrameLayout.LayoutParams layoutParams = C59143Tj7.A0b;
                c56366S3k.setLayoutParams(layoutParams);
                c56366S3k.setBackground(c59143Tj7.A0F);
                Drawable drawable = c59143Tj7.A0F;
                if (drawable != null) {
                    drawable.setAlpha(0);
                }
                c56366S3k.setVisibility(8);
                ViewGroup viewGroup = c59143Tj7.A0J;
                if (viewGroup == null) {
                    throw AnonymousClass001.A0O();
                }
                viewGroup.addView(c56366S3k);
                c59143Tj7.A0Q = c56366S3k;
                c59143Tj7.A07(C0RG.A0C);
                SKU sku = c59143Tj7.A0L;
                if (sku == null) {
                    throw AnonymousClass001.A0O();
                }
                C56366S3k c56366S3k2 = c59143Tj7.A0Q;
                if (c56366S3k2 == null) {
                    throw AnonymousClass001.A0O();
                }
                View view = c59143Tj7.A0H;
                c59143Tj7.A0I = view.getLayoutParams();
                sku.detachViewFromParent(view);
                c56366S3k2.attachViewToParent(view, 0, layoutParams);
                c56366S3k2.bringToFront();
                sku.requestLayout();
                sku.invalidate();
                c56366S3k2.setVisibility(0);
            } else {
                c59143Tj7.A07(C0RG.A0N);
            }
            c59143Tj7.A0H.setHasTransientState(true);
            PointF pointF = c59143Tj7.A0E;
            boolean z = c59143Tj7.A0Y;
            float focusX = scaleGestureDetector.getFocusX();
            if (z) {
                focusX -= c59143Tj7.A0B;
            }
            pointF.x = focusX;
            boolean z2 = c59143Tj7.A0Y;
            float focusY = scaleGestureDetector.getFocusY();
            if (z2) {
                focusY -= c59143Tj7.A0C;
            }
            pointF.y = focusY;
        }
        Integer num2 = c59143Tj7.A0R;
        if (num2 != C0RG.A0C && num2 != C0RG.A0N) {
            return true;
        }
        float focusX2 = scaleGestureDetector.getFocusX();
        float focusY2 = scaleGestureDetector.getFocusY();
        PointF pointF2 = c59143Tj7.A0E;
        float f = focusX2 - pointF2.x;
        float f2 = focusY2 - pointF2.y;
        float f3 = c59143Tj7.A04 + f;
        c59143Tj7.A04 = f3;
        c59143Tj7.A05 += f2;
        c59143Tj7.A0N.A01(f3);
        c59143Tj7.A0O.A01(c59143Tj7.A05);
        float f4 = c59143Tj7.A04;
        float f5 = c59143Tj7.A05;
        View view2 = c59143Tj7.A0H;
        view2.setTranslationX(f4);
        view2.setTranslationY(f5);
        PointF pointF3 = c59143Tj7.A0E;
        pointF3.x = focusX2;
        pointF3.y = focusY2;
        float scaleFactor = c59143Tj7.A02 * scaleGestureDetector.getScaleFactor();
        if (scaleFactor > c59143Tj7.A06) {
            float f6 = c59143Tj7.A02;
            if (scaleFactor <= f6) {
                if (scaleFactor < 1.0f) {
                    f6 = c59143Tj7.A02;
                    if (scaleFactor < f6) {
                        scaleFactor = ((scaleFactor - f6) * 0.5f) + f6;
                    }
                }
            }
        }
        c59143Tj7.A06(scaleFactor);
        c59143Tj7.A0P.A01(scaleFactor);
        float f7 = c59143Tj7.A02;
        if (Float.isNaN(f7)) {
            f7 = 1.0f;
        }
        View view3 = c59143Tj7.A0H;
        view3.setScaleX(f7);
        view3.setScaleY(f7);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }
}
