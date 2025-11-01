package p000X;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;

/* renamed from: X.KCs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42572KCs implements InterfaceC44524Ky6 {
    public float A00;
    public float A01;
    public int A02;
    public Drawable A03;

    @Override // p000X.InterfaceC44524Ky6
    public void APR(Canvas canvas, C41675JlZ c41675JlZ) {
        C24750yX.A0I(canvas, c41675JlZ);
        float f = this.A00 / 2.0f;
        RectF rectF = null;
        for (PointF pointF : c41675JlZ.A02) {
            float f2 = pointF.x;
            float f3 = pointF.y;
            RectF rectF2 = new RectF(f2 - f, f3 - f, f2 + f, f3 + f);
            if (rectF == null || !rectF.intersect(rectF2)) {
                Drawable drawable = this.A03;
                AbstractC36440HSv.A0q(rectF2, drawable);
                drawable.draw(canvas);
                rectF = rectF2;
            }
        }
    }

    @Override // p000X.InterfaceC44524Ky6
    public CompositionInfo AYs() {
        Integer num = C0RG.A0u;
        Integer num2 = C0RG.A0N;
        String strA00 = JEL.A00(C0RG.A01);
        int i = this.A02;
        int i2 = (int) this.A01;
        Preconditions.checkArgument(C18O.A1S(i2));
        return new CompositionInfo(num, num2, strA00, "EMOJI", null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, i, i2, -1, 0, -1);
    }

    @Override // p000X.InterfaceC44524Ky6
    public float BEE() {
        return this.A00;
    }
}
