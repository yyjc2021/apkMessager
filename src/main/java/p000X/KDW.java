package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Pair;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class KDW implements InterfaceC44578Kyy {
    public Pair A00;
    public WeakReference A01;

    @Override // p000X.InterfaceC44578Kyy
    public void APZ(Canvas canvas) {
        MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) this.A01.get();
        if (multimediaEditorVirtualVideoPlayerView == null) {
            throw AnonymousClass001.A0P("Error rendering canvas: vvp view is null");
        }
        float width = canvas.getWidth();
        float height = canvas.getHeight();
        Bitmap bitmapA0U = multimediaEditorVirtualVideoPlayerView.A0U();
        if (bitmapA0U == null) {
            throw AnonymousClass001.A0P("Error rendering canvas: bitmap is null");
        }
        canvas.save();
        canvas.translate((width - bitmapA0U.getWidth()) / 2.0f, (height - bitmapA0U.getHeight()) / 2.0f);
        canvas.drawBitmap(bitmapA0U, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        bitmapA0U.recycle();
    }

    @Override // p000X.InterfaceC44578Kyy
    public void APa(Canvas canvas) {
        MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) this.A01.get();
        if (multimediaEditorVirtualVideoPlayerView == null) {
            throw AnonymousClass001.A0P("Error rendering canvas: vvp view is null");
        }
        Bitmap bitmapA0U = multimediaEditorVirtualVideoPlayerView.A0U();
        if (bitmapA0U == null) {
            throw AnonymousClass001.A0P("Error rendering canvas: bitmap is null");
        }
        canvas.drawBitmap(bitmapA0U, 0.0f, 0.0f, (Paint) null);
        bitmapA0U.recycle();
    }

    @Override // p000X.InterfaceC44578Kyy
    public Bitmap.Config AbW() {
        return Bitmap.Config.ARGB_8888;
    }

    @Override // p000X.InterfaceC44578Kyy
    public int getHeight() {
        return AnonymousClass001.A01(this.A00.second);
    }

    @Override // p000X.InterfaceC44578Kyy
    public int getWidth() {
        return AnonymousClass001.A01(this.A00.first);
    }
}
