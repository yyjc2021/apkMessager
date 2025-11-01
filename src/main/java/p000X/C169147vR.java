package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: X.7vR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169147vR extends C4CK {
    public List A00;
    public final Paint A01;

    public C169147vR() {
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.A01 = paint;
        this.A00 = C17700kr.A00;
    }

    @Override // p000X.C4CK
    public void A05(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0G(canvas, 0);
        if (this.A00.size() >= 2) {
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.A01);
        }
    }
}
