package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;

/* renamed from: X.KCw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42576KCw implements InterfaceC44524Ky6 {
    public final float A00;
    public final int A01;
    public final Paint A02;
    public final Path A03;

    public C42576KCw(int i, float f) {
        Paint paintA0T = AbstractC36437HSs.A0T();
        this.A02 = paintA0T;
        this.A03 = AbstractC36435HSq.A0W();
        this.A01 = i;
        this.A00 = f;
        paintA0T.setColor(i);
        AbstractC36439HSu.A14(paintA0T, f);
    }

    @Override // p000X.InterfaceC44524Ky6
    public void APR(Canvas canvas, C41675JlZ c41675JlZ) {
        C24750yX.A0I(canvas, c41675JlZ);
        Path path = this.A03;
        path.rewind();
        boolean z = true;
        for (PointF pointF : c41675JlZ.A02) {
            float f = pointF.x;
            float f2 = pointF.y;
            if (z) {
                path.moveTo(f, f2);
                z = false;
            } else {
                path.lineTo(f, f2);
            }
        }
        canvas.drawPath(path, this.A02);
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
        return new CompositionInfo(num, num2, strA00, "PEN", null, null, null, null, null, null, -1, 0, 0, 0, 0, i, -1, i2, -1, 0, -1);
    }

    @Override // p000X.InterfaceC44524Ky6
    public float BEE() {
        return this.A02.getStrokeWidth();
    }
}
