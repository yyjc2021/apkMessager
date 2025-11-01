package p000X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;

/* renamed from: X.Hcj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36753Hcj {
    public final Paint A00;
    public final Path A01;
    public final RectF A02;

    public C36753Hcj() {
        Path pathA0W = AbstractC36435HSq.A0W();
        this.A01 = pathA0W;
        this.A02 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        Paint paintA0T = AbstractC36437HSs.A0T();
        this.A00 = paintA0T;
        paintA0T.setColor(0);
        AbstractC36437HSs.A1E(paintA0T, PorterDuff.Mode.CLEAR);
        pathA0W.setFillType(Path.FillType.EVEN_ODD);
    }
}
