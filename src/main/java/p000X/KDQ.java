package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeRoundingFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KDQ implements InterfaceC44300KuL {
    public float A00;
    public int A01;
    public Context A02;
    public Paint A03;

    public static final void A00(Bitmap bitmap, Canvas canvas, float f, float f2, float f3) {
        Rect rectA0Z = AbstractC36435HSq.A0Z((int) Math.floor(f - f3), (int) Math.floor(f2 - f3), (int) Math.ceil(f + f3), (int) Math.ceil(f2 + f3));
        NativeRoundingFilter.toCircleFast(bitmap, true);
        bitmap.setHasAlpha(true);
        canvas.drawBitmap(bitmap, (Rect) null, rectA0Z, (Paint) null);
    }

    @Override // p000X.InterfaceC44300KuL
    public C2D2 AM2(C4KU c4ku, List list, int i) {
        C24750yX.A0G(c4ku, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36439HSu.A1X(arrayListA0t, it);
        }
        if (arrayListA0t.size() < 2) {
            return null;
        }
        Bitmap bitmap = (Bitmap) arrayListA0t.get(0);
        Bitmap bitmap2 = (Bitmap) arrayListA0t.get(1);
        C2D2 c2d2A03 = c4ku.A03(i, i);
        Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
        Rect clipBounds = canvasA0D.getClipBounds();
        Paint paint = this.A03;
        canvasA0D.drawRect(clipBounds, paint);
        float f = i;
        float f2 = f / this.A00;
        float f3 = f2 / 2.0f;
        float f4 = f / 2.0f;
        float f5 = f4 + f3;
        float f6 = f4 - f3;
        A00(bitmap2, canvasA0D, f5, f6, f2);
        canvasA0D.drawCircle(f6, f5, this.A01 + f2, paint);
        A00(bitmap, canvasA0D, f6, f5, f2);
        return C2D2.A03(AbstractC54852cS.A01(c2d2A03, C54572by.A03, 0, 0));
    }
}
