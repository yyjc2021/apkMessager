package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.KCt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42573KCt implements InterfaceC44524Ky6 {
    public float A00;
    public int A01;
    public Paint A02;
    public Paint A03;
    public Path A04;

    @Override // p000X.InterfaceC44524Ky6
    public void APR(Canvas canvas, C41675JlZ c41675JlZ) {
        boolean zA0U = C24750yX.A0U(canvas, c41675JlZ);
        List list = c41675JlZ.A02;
        if (list.isEmpty()) {
            return;
        }
        int iA05 = AnonymousClass001.A05(list);
        float f = ((PointF) list.get(zA0U ? 1 : 0)).x;
        float f2 = ((PointF) list.get(zA0U ? 1 : 0)).y;
        float f3 = ((PointF) list.get(iA05)).x;
        float f4 = ((PointF) list.get(iA05)).y;
        canvas.drawLine(f, f2, f3, f4, this.A03);
        double d = f3 - f;
        double d2 = f4 - f2;
        if (Math.hypot(d, d2) > this.A03.getStrokeWidth()) {
            Path path = this.A04;
            path.rewind();
            AbstractC36441HSw.A0M(path, f3, f4, (float) Math.atan2(d2, d), (float) Math.toRadians(60.0d));
            canvas.drawPath(path, this.A02);
        }
    }

    @Override // p000X.InterfaceC44524Ky6
    public CompositionInfo AYs() {
        Integer num = C0RG.A0u;
        Integer num2 = C0RG.A0N;
        String strA00 = JEL.A00(C0RG.A01);
        int i = this.A01;
        Preconditions.checkArgument(AnonymousClass001.A1N(i));
        int i2 = (int) this.A00;
        Preconditions.checkArgument(C18O.A1S(i2));
        return new CompositionInfo(num, num2, strA00, "ARROW", null, null, null, null, null, null, -1, 0, 0, 0, 0, i, -1, i2, -1, 0, -1);
    }

    @Override // p000X.InterfaceC44524Ky6
    public float BEE() {
        return this.A03.getStrokeWidth();
    }
}
