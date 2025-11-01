package p000X;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hls, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37251Hls extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        boolean zA0U = C24750yX.A0U(view, outline);
        Path pathA0W = AbstractC36435HSq.A0W();
        float fA04 = AbstractC36435HSq.A04(view);
        float fA05 = AbstractC36435HSq.A05(view);
        float f = fA05 / 2.0f;
        float dimensionPixelSize = view.getResources().getDimensionPixelSize(2132344911);
        pathA0W.moveTo(0.0f, f);
        float f2 = 2.0f * f;
        pathA0W.arcTo(new RectF(0.0f, 0.0f, f2, f2), 180.0f, 90.0f, zA0U);
        pathA0W.lineTo(fA04 - dimensionPixelSize, 0.0f);
        float f3 = 2.0f * dimensionPixelSize;
        float f4 = fA04 - f3;
        pathA0W.arcTo(AbstractC36435HSq.A0b(f4, 0.0f, fA04, f3), 270.0f, 90.0f, zA0U);
        pathA0W.lineTo(fA04, fA05 - dimensionPixelSize);
        pathA0W.arcTo(AbstractC36435HSq.A0b(f4, fA05 - f3, fA04, fA05), 0.0f, 90.0f, zA0U);
        pathA0W.lineTo(f, fA05);
        pathA0W.arcTo(AbstractC36435HSq.A0b(0.0f, fA05 - f2, f2, fA05), 90.0f, 90.0f, zA0U);
        pathA0W.close();
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(pathA0W);
        } else {
            outline.setConvexPath(pathA0W);
        }
    }
}
