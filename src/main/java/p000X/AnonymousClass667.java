package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;

/* renamed from: X.667, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass667 {
    public Bitmap A00;
    public final int A01;
    public final Paint A02;
    public final Rect A05;
    public final InterfaceC164937n0 A06;
    public final C110695Gz A07;
    public final C54L A08;
    public final boolean A09;
    public final int[] A0A;
    public final AnonymousClass668[] A0B;
    public final Rect A04 = new Rect();
    public final Rect A03 = new Rect();

    public AnonymousClass667(Rect rect, C110695Gz c110695Gz, C54L c54l, boolean z) {
        this.A08 = c54l;
        this.A07 = c110695Gz;
        InterfaceC164937n0 interfaceC164937n0 = c110695Gz.A04;
        this.A06 = interfaceC164937n0;
        int[] frameDurations = interfaceC164937n0.getFrameDurations();
        this.A0A = frameDurations;
        C24750yX.A0G(frameDurations, 0);
        int length = frameDurations.length;
        for (int i = 0; i < length; i++) {
            if (frameDurations[i] < 11) {
                frameDurations[i] = 100;
            }
        }
        int i2 = 0;
        for (int i3 : frameDurations) {
            i2 += i3;
        }
        this.A01 = i2;
        for (int i4 = 0; i4 < length; i4++) {
        }
        this.A05 = A01(rect, interfaceC164937n0);
        this.A09 = z;
        this.A0B = new AnonymousClass668[interfaceC164937n0.getFrameCount()];
        for (int i5 = 0; i5 < this.A06.getFrameCount(); i5++) {
            this.A0B[i5] = this.A06.getFrameInfo(i5);
        }
        Paint paint = new Paint();
        this.A02 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.667) */
    public static synchronized Bitmap A00(AnonymousClass667 anonymousClass667, int i, int i2) {
        Bitmap bitmap;
        synchronized (anonymousClass667) {
            Bitmap bitmap2 = anonymousClass667.A00;
            if (bitmap2 != null && (bitmap2.getWidth() < i || anonymousClass667.A00.getHeight() < i2)) {
                Bitmap bitmap3 = anonymousClass667.A00;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    anonymousClass667.A00 = null;
                }
            }
            Bitmap bitmapCreateBitmap = anonymousClass667.A00;
            if (bitmapCreateBitmap == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                anonymousClass667.A00 = bitmapCreateBitmap;
            }
            bitmapCreateBitmap.eraseColor(0);
            bitmap = anonymousClass667.A00;
        }
        return bitmap;
    }

    public static Rect A01(Rect rect, InterfaceC164937n0 interfaceC164937n0) {
        int iMin;
        int iMin2;
        if (rect == null) {
            iMin = interfaceC164937n0.getWidth();
            iMin2 = interfaceC164937n0.getHeight();
        } else {
            iMin = Math.min(rect.width(), interfaceC164937n0.getWidth());
            iMin2 = Math.min(rect.height(), interfaceC164937n0.getHeight());
        }
        return new Rect(0, 0, iMin, iMin2);
    }

    public static void A02(Canvas canvas, AnonymousClass668 anonymousClass668, AnonymousClass667 anonymousClass667, float f, float f2) {
        if (anonymousClass668.A04 == AnonymousClass669.DISPOSE_TO_BACKGROUND) {
            int iA00 = AbstractC93754aD.A00(anonymousClass668.A01, f);
            int iA002 = AbstractC93754aD.A00(anonymousClass668.A00, f2);
            int iA003 = AbstractC93754aD.A00(anonymousClass668.A02, f);
            int iA004 = AbstractC93754aD.A00(anonymousClass668.A03, f2);
            canvas.drawRect(new Rect(iA003, iA004, iA00 + iA003, iA002 + iA004), anonymousClass667.A02);
        }
    }

    public void A03(Canvas canvas, int i) {
        int width;
        int height;
        int xOffset;
        int yOffset;
        InterfaceC164937n0 interfaceC164937n0 = this.A06;
        InterfaceC164717me frame = interfaceC164937n0.getFrame(i);
        try {
            if (frame.getWidth() > 0 && frame.getHeight() > 0) {
                if (interfaceC164937n0.doesRenderSupportScaling()) {
                    Rect rect = this.A05;
                    double dWidth = rect.width() / interfaceC164937n0.getWidth();
                    double dHeight = rect.height() / interfaceC164937n0.getHeight();
                    int iRound = (int) Math.round(frame.getWidth() * dWidth);
                    int iRound2 = (int) Math.round(frame.getHeight() * dHeight);
                    int xOffset2 = (int) (frame.getXOffset() * dWidth);
                    int yOffset2 = (int) (frame.getYOffset() * dHeight);
                    synchronized (this) {
                        try {
                            int iWidth = rect.width();
                            int iHeight = rect.height();
                            A00(this, iWidth, iHeight);
                            Bitmap bitmap = this.A00;
                            if (bitmap != null) {
                                frame.renderFrame(iRound, iRound2, bitmap);
                            }
                            Rect rect2 = this.A04;
                            rect2.set(0, 0, iWidth, iHeight);
                            Rect rect3 = this.A03;
                            rect3.set(xOffset2, yOffset2, iWidth + xOffset2, iHeight + yOffset2);
                            Bitmap bitmap2 = this.A00;
                            if (bitmap2 != null) {
                                canvas.drawBitmap(bitmap2, rect2, rect3, (Paint) null);
                            }
                        } finally {
                        }
                    }
                } else {
                    if (this.A09) {
                        float fMax = Math.max(frame.getWidth() / Math.min(frame.getWidth(), canvas.getWidth()), frame.getHeight() / Math.min(frame.getHeight(), canvas.getHeight()));
                        width = (int) (frame.getWidth() / fMax);
                        height = (int) (frame.getHeight() / fMax);
                        xOffset = (int) (frame.getXOffset() / fMax);
                        yOffset = (int) (frame.getYOffset() / fMax);
                    } else {
                        width = frame.getWidth();
                        height = frame.getHeight();
                        xOffset = frame.getXOffset();
                        yOffset = frame.getYOffset();
                    }
                    synchronized (this) {
                        try {
                            Bitmap bitmapA00 = A00(this, width, height);
                            this.A00 = bitmapA00;
                            frame.renderFrame(width, height, bitmapA00);
                            canvas.save();
                            canvas.translate(xOffset, yOffset);
                            canvas.drawBitmap(this.A00, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } finally {
            frame.dispose();
        }
    }
}
