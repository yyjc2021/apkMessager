package org.webrtc.legacy.videoengine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import p000X.AbstractC13400bm;
import p000X.AbstractC36435HSq;

/* loaded from: classes10.dex */
public class ViESurfaceRenderer implements SurfaceHolder.Callback {
    public static final String TAG = "WEBRTC";
    public boolean mSurfaceCreated;
    public SurfaceHolder surfaceHolder;
    public Rect surfaceRect;
    public Bitmap bitmap = null;
    public ByteBuffer byteBuffer = null;
    public Rect srcRect = AbstractC36435HSq.A0Y();
    public Rect dstRect = AbstractC36435HSq.A0Y();
    public float dstTopScale = 0.0f;
    public float dstBottomScale = 1.0f;
    public float dstLeftScale = 0.0f;
    public float dstRightScale = 1.0f;

    public ViESurfaceRenderer(SurfaceView surfaceView) {
        this.surfaceRect = AbstractC36435HSq.A0Y();
        SurfaceHolder holder = surfaceView.getHolder();
        this.surfaceHolder = holder;
        if (holder != null) {
            holder.addCallback(this);
            this.surfaceRect = this.surfaceHolder.getSurfaceFrame();
        }
    }

    private void changeDestRect(int i, int i2) {
        Rect rect = this.surfaceRect;
        rect.right = rect.left + i;
        rect.bottom = rect.top + i2;
        Rect rect2 = this.dstRect;
        rect2.right = (int) (rect2.left + (this.dstRightScale * i));
        rect2.bottom = (int) (rect2.top + (this.dstBottomScale * i2));
    }

    private void saveBitmapToJPEG(int i, int i2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(String.format("/sdcard/render_%d.jpg", Long.valueOf(System.currentTimeMillis())));
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException | IOException unused) {
        }
    }

    public Bitmap CreateBitmap(int i, int i2) {
        if (this.bitmap == null) {
            try {
                AbstractC13400bm.A00(-4, -1657205925);
            } catch (Exception unused) {
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
        this.bitmap = bitmapCreateBitmap;
        Rect rect = this.srcRect;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = i2;
        rect.right = i;
        return bitmapCreateBitmap;
    }

    public ByteBuffer CreateByteBuffer(int i, int i2) {
        this.bitmap = CreateBitmap(i, i2);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * i2 * 2);
        this.byteBuffer = byteBufferAllocateDirect;
        return byteBufferAllocateDirect;
    }

    public void DrawBitmap() {
        Canvas canvasLockCanvas;
        if (this.bitmap == null || !this.mSurfaceCreated || (canvasLockCanvas = this.surfaceHolder.lockCanvas()) == null || !this.mSurfaceCreated) {
            return;
        }
        canvasLockCanvas.drawBitmap(this.bitmap, this.srcRect, this.dstRect, (Paint) null);
        this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
    }

    public void DrawByteBuffer() {
        ByteBuffer byteBuffer = this.byteBuffer;
        if (byteBuffer != null) {
            byteBuffer.rewind();
            this.bitmap.copyPixelsFromBuffer(this.byteBuffer);
            DrawBitmap();
        }
    }

    public void SetCoordinates(float f, float f2, float f3, float f4) {
        this.dstLeftScale = f;
        this.dstTopScale = f2;
        this.dstRightScale = f3;
        this.dstBottomScale = f4;
        this.dstRect.right = (int) (r2.left + (f3 * this.surfaceRect.height()));
        this.dstRect.bottom = (int) (r3.top + (this.dstBottomScale * this.surfaceRect.width()));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        changeDestRect(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Canvas canvasLockCanvas = this.surfaceHolder.lockCanvas();
        if (canvasLockCanvas != null) {
            Rect surfaceFrame = this.surfaceHolder.getSurfaceFrame();
            if (surfaceFrame != null) {
                changeDestRect(surfaceFrame.right - surfaceFrame.left, surfaceFrame.bottom - surfaceFrame.top);
            }
            this.mSurfaceCreated = true;
            this.surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.bitmap = null;
        this.byteBuffer = null;
        this.mSurfaceCreated = false;
    }
}
