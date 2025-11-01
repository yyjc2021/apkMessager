package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class KDU implements InterfaceC44578Kyy {
    public WeakReference A00;

    @Override // p000X.InterfaceC44578Kyy
    public void APZ(Canvas canvas) {
        View viewA0h = AbstractC36435HSq.A0h(this.A00);
        if (viewA0h != null) {
            viewA0h.draw(canvas);
        }
    }

    @Override // p000X.InterfaceC44578Kyy
    public void APa(Canvas canvas) {
        View viewA0h = AbstractC36435HSq.A0h(this.A00);
        if (viewA0h != null) {
            int width = (canvas.getWidth() - viewA0h.getWidth()) / 2;
            int height = (canvas.getHeight() - viewA0h.getHeight()) / 2;
            canvas.save();
            Matrix matrixA0T = AbstractC36435HSq.A0T();
            matrixA0T.set(viewA0h.getMatrix());
            matrixA0T.postTranslate(width, height);
            canvas.setMatrix(matrixA0T);
            viewA0h.draw(canvas);
            canvas.restore();
        }
    }

    @Override // p000X.InterfaceC44578Kyy
    public Bitmap.Config AbW() {
        return Bitmap.Config.ARGB_8888;
    }

    @Override // p000X.InterfaceC44578Kyy
    public int getHeight() {
        View viewA0h = AbstractC36435HSq.A0h(this.A00);
        if (viewA0h == null) {
            return 0;
        }
        return viewA0h.getHeight();
    }

    @Override // p000X.InterfaceC44578Kyy
    public int getWidth() {
        View viewA0h = AbstractC36435HSq.A0h(this.A00);
        if (viewA0h == null) {
            return 0;
        }
        return viewA0h.getWidth();
    }
}
