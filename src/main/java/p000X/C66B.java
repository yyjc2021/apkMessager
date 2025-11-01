package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeRoundingFilter;

/* renamed from: X.66B */
/* loaded from: classes4.dex */
public final class C66B {
    public final AnonymousClass667 A00;
    public final InterfaceC162217iN A01;
    public final boolean A02;
    public final Paint A03;

    public C66B(AnonymousClass667 anonymousClass667, InterfaceC162217iN interfaceC162217iN, boolean z) {
        this.A00 = anonymousClass667;
        this.A01 = interfaceC162217iN;
        this.A02 = z;
        Paint paint = new Paint();
        this.A03 = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    private void A00(Canvas canvas, AnonymousClass668 anonymousClass668) {
        canvas.drawRect(anonymousClass668.A02, anonymousClass668.A03, r2 + anonymousClass668.A01, r1 + anonymousClass668.A00, this.A03);
    }

    private boolean A01(int i) {
        if (i != 0) {
            AnonymousClass668[] anonymousClass668Arr = this.A00.A0B;
            AnonymousClass668 anonymousClass668 = anonymousClass668Arr[i];
            AnonymousClass668 anonymousClass6682 = anonymousClass668Arr[i - 1];
            if (anonymousClass668.A05 != C0RG.A01 || !A02(anonymousClass668)) {
                return anonymousClass6682.A04 == AnonymousClass669.DISPOSE_TO_BACKGROUND && A02(anonymousClass6682);
            }
        }
        return true;
    }

    private boolean A02(AnonymousClass668 anonymousClass668) {
        if (anonymousClass668.A02 != 0 || anonymousClass668.A03 != 0) {
            return false;
        }
        int i = anonymousClass668.A01;
        Rect rect = this.A00.A05;
        return i == rect.width() && anonymousClass668.A00 == rect.height();
    }

    /* JADX WARN: Path cross not found for [B:225:0x019b, B:204:0x0164], limit reached: 137 */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x01e5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:245:0x01e2 -> B:235:0x01c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(int i, Bitmap bitmap) {
        int i2;
        C5K8 c5k8;
        Integer num;
        int iIntValue;
        float f;
        float f2;
        float f3;
        float f4;
        if (this.A02) {
            Canvas canvas = new Canvas(bitmap);
            AnonymousClass667 anonymousClass667 = this.A00;
            InterfaceC164937n0 interfaceC164937n0 = anonymousClass667.A06;
            InterfaceC164717me frame = interfaceC164937n0.getFrame(i);
            AnonymousClass668 frameInfo = interfaceC164937n0.getFrameInfo(i);
            AnonymousClass668 frameInfo2 = i == 0 ? null : interfaceC164937n0.getFrameInfo(i - 1);
            try {
                if (frame.getWidth() > 0 && frame.getHeight() > 0) {
                    if (interfaceC164937n0.doesRenderSupportScaling()) {
                        int width = interfaceC164937n0.getWidth();
                        int height = interfaceC164937n0.getHeight();
                        float f5 = width;
                        float f6 = height;
                        int width2 = frame.getWidth();
                        int height2 = frame.getHeight();
                        int xOffset = frame.getXOffset();
                        int yOffset = frame.getYOffset();
                        if (f5 > canvas.getWidth() || f6 > canvas.getHeight()) {
                            int iMin = Math.min(canvas.getWidth(), width);
                            int iMin2 = Math.min(canvas.getHeight(), height);
                            float f7 = f5 / f6;
                            if (iMin > iMin2) {
                                f2 = iMin;
                                f = f2 / f7;
                            } else {
                                f = iMin2;
                                f2 = f * f7;
                            }
                            f3 = f2 / f5;
                            f4 = f / f6;
                            width2 = AbstractC93754aD.A00(frame.getWidth(), f3);
                            height2 = AbstractC93754aD.A00(frame.getHeight(), f4);
                            xOffset = AbstractC93754aD.A00(frame.getXOffset(), f3);
                            yOffset = AbstractC93754aD.A00(frame.getYOffset(), f4);
                        } else {
                            f3 = 1.0f;
                            f4 = 1.0f;
                        }
                        Rect rect = new Rect(0, 0, width2, height2);
                        Rect rect2 = new Rect(xOffset, yOffset, xOffset + width2, yOffset + height2);
                        if (frameInfo2 != null && frameInfo2.A04 == AnonymousClass669.DISPOSE_TO_BACKGROUND) {
                            AnonymousClass667.A02(canvas, frameInfo2, anonymousClass667, f3, f4);
                        }
                        if (frameInfo.A05 == C0RG.A01) {
                            canvas.drawRect(rect2, anonymousClass667.A02);
                        }
                        synchronized (anonymousClass667) {
                            try {
                                Bitmap bitmapA00 = AnonymousClass667.A00(anonymousClass667, width2, height2);
                                frame.renderFrame(width2, height2, bitmapA00);
                                canvas.drawBitmap(bitmapA00, rect, rect2, (Paint) null);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        Rect rect3 = anonymousClass667.A05;
                        if (rect3.width() > 0 && rect3.height() > 0) {
                            float width3 = canvas.getWidth() / rect3.width();
                            if (frameInfo2 != null) {
                                AnonymousClass667.A02(canvas, frameInfo2, anonymousClass667, width3, width3);
                            }
                            int width4 = frame.getWidth();
                            int height3 = frame.getHeight();
                            Rect rect4 = new Rect(0, 0, width4, height3);
                            int xOffset2 = (int) (frame.getXOffset() * width3);
                            int yOffset2 = (int) (frame.getYOffset() * width3);
                            Rect rect5 = new Rect(xOffset2, yOffset2, ((int) (width4 * width3)) + xOffset2, ((int) (height3 * width3)) + yOffset2);
                            if (frameInfo.A05 == C0RG.A01) {
                                canvas.drawRect(rect5, anonymousClass667.A02);
                            }
                            synchronized (anonymousClass667) {
                                try {
                                    Bitmap bitmapA002 = AnonymousClass667.A00(anonymousClass667, width4, height3);
                                    frame.renderFrame(width4, height3, bitmapA002);
                                    canvas.drawBitmap(bitmapA002, rect4, rect5, (Paint) null);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                }
                return;
            } finally {
                frame.dispose();
            }
        }
        Canvas canvas2 = new Canvas(bitmap);
        canvas2.drawColor(0, PorterDuff.Mode.SRC);
        if (A01(i)) {
            i2 = i;
        } else {
            i2 = i - 1;
            while (true) {
                if (i2 < 0) {
                    i2 = 0;
                    break;
                }
                AnonymousClass668[] anonymousClass668Arr = this.A00.A0B;
                AnonymousClass668 anonymousClass668 = anonymousClass668Arr[i2];
                AnonymousClass669 anonymousClass669 = anonymousClass668.A04;
                if (anonymousClass669 != AnonymousClass669.DISPOSE_DO_NOT) {
                    if (anonymousClass669 != AnonymousClass669.DISPOSE_TO_BACKGROUND) {
                        num = anonymousClass669 == AnonymousClass669.DISPOSE_TO_PREVIOUS ? C0RG.A0C : C0RG.A0N;
                    } else if (A02(anonymousClass668)) {
                        num = C0RG.A01;
                    }
                    iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        AnonymousClass668 anonymousClass6682 = anonymousClass668Arr[i2];
                        C2D2 c2d2Ad8 = this.A01.Ad8(i2);
                        if (c2d2Ad8 != null) {
                            try {
                                canvas2.drawBitmap((Bitmap) c2d2Ad8.A09(), 0.0f, 0.0f, (Paint) null);
                                if (anonymousClass6682.A04 == AnonymousClass669.DISPOSE_TO_BACKGROUND) {
                                    A00(canvas2, anonymousClass6682);
                                }
                                i2++;
                            } finally {
                                c2d2Ad8.close();
                            }
                        } else if (A01(i2)) {
                            break;
                        } else {
                            i2--;
                        }
                    } else if (iIntValue != 1) {
                        if (iIntValue == 3) {
                            break;
                        } else {
                            i2--;
                        }
                    } else {
                        break;
                    }
                }
                num = C0RG.A00;
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                }
            }
        }
        AnonymousClass667 anonymousClass6672 = this.A00;
        AnonymousClass668[] anonymousClass668Arr2 = anonymousClass6672.A0B;
        if (i2 >= i) {
            AnonymousClass668 anonymousClass6683 = anonymousClass668Arr2[i];
            if (anonymousClass6683.A05 == C0RG.A01) {
                A00(canvas2, anonymousClass6683);
            }
            anonymousClass6672.A03(canvas2, i);
            C110695Gz c110695Gz = anonymousClass6672.A07;
            if (c110695Gz == null || (c5k8 = c110695Gz.A01) == null) {
                return;
            }
            C24750yX.A0G(bitmap, 0);
            boolean z = c5k8.A01;
            boolean z2 = c5k8.A00;
            if (z) {
                NativeRoundingFilter.toCircleFast(bitmap, z2);
                return;
            } else {
                NativeRoundingFilter.toCircle(bitmap, z2);
                return;
            }
        }
        AnonymousClass668 anonymousClass6684 = anonymousClass668Arr2[i2];
        AnonymousClass669 anonymousClass6692 = anonymousClass6684.A04;
        if (anonymousClass6692 != AnonymousClass669.DISPOSE_TO_PREVIOUS) {
            if (anonymousClass6684.A05 == C0RG.A01) {
                A00(canvas2, anonymousClass6684);
            }
            anonymousClass6672.A03(canvas2, i2);
            if (anonymousClass6692 == AnonymousClass669.DISPOSE_TO_BACKGROUND) {
                A00(canvas2, anonymousClass6684);
            }
        }
        i2++;
        AnonymousClass667 anonymousClass66722 = this.A00;
        AnonymousClass668[] anonymousClass668Arr22 = anonymousClass66722.A0B;
        if (i2 >= i) {
        }
    }
}
