package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.6Sr */
/* loaded from: classes4.dex */
public final class C134436Sr extends C4CK {
    public int A00;
    public final Paint A01;
    public final C0M4 A02;

    public C134436Sr() {
        Paint paint = new Paint(1);
        this.A01 = paint;
        this.A02 = new C271918d(67267);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
    }

    @Override // p000X.C4CK
    public void A05(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.A01);
    }
}
