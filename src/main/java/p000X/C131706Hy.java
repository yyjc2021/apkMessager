package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.6Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131706Hy extends AbstractC36457HTv {
    public int A00;
    public int A01;
    public final Paint A02;
    public final float A03;
    public final int A04;
    public final C7Y0 A05;
    public final InterfaceC21874Abt A06;

    public C131706Hy(C7Y0 c7y0, InterfaceC21874Abt interfaceC21874Abt, float f, int i) {
        C24750yX.A0G(interfaceC21874Abt, 3);
        this.A03 = f;
        this.A05 = c7y0;
        this.A06 = interfaceC21874Abt;
        this.A04 = i;
        this.A02 = new Paint(1);
        this.A00 = MapboxConstants.ANIMATION_DURATION;
        this.A01 = 220;
    }

    public static final Bitmap A00(Bitmap bitmap, C4KU c4ku, int i) {
        C2D2 c2d2A05 = c4ku.A05(bitmap, 0, i, bitmap.getWidth(), bitmap.getHeight() - i);
        try {
            NativeBlurFilter.iterativeBoxBlur((Bitmap) c2d2A05.A09(), 2, 30);
            Object objA09 = c2d2A05.A07().A09();
            C24750yX.A0F(objA09);
            Bitmap bitmap2 = (Bitmap) objA09;
            c2d2A05.close();
            return bitmap2;
        } catch (Throwable th) {
            C2D2.A04(c2d2A05);
            throw th;
        }
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        if (this.A05 != null) {
            return null;
        }
        return new L7M(AbstractC10760Rg.A0U("MdsImmersiveProfileGradientBlurPostProcessor:contentHeightPct=", this.A03));
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        C2D2 c2d2A01;
        C2D2 c2d2A07;
        boolean zA0Q = C24750yX.A0Q(0, bitmap, c4ku);
        int height = bitmap.getHeight();
        float height2 = bitmap.getHeight();
        float f = this.A03;
        int i = height - ((int) (height2 * f));
        this.A00 = i;
        int i2 = i - 80;
        this.A01 = i2;
        try {
            if (i2 <= 0 || f >= 0.5f || f <= 0.05f) {
                C7Y0 c7y0 = this.A05;
                if (c7y0 != null) {
                    c7y0.A00.A03(CJG.A02);
                }
                c2d2A01 = C4KU.A01(bitmap, c4ku);
                c2d2A07 = c2d2A01.A07();
                C24750yX.A0F(c2d2A07);
            } else {
                c2d2A01 = c4ku.A03(bitmap.getWidth(), bitmap.getHeight());
                Bitmap bitmap2 = (Bitmap) c2d2A01.A09();
                Canvas canvas = new Canvas(bitmap2);
                Rect rectA0G = AbstractC93754aD.A0G(bitmap2, 0);
                Paint paint = this.A02;
                canvas.drawBitmap(bitmap, (Rect) null, rectA0G, paint);
                int height3 = (int) (bitmap.getHeight() * 0.2f);
                C2D2 c2d2A03 = c4ku.A03(bitmap.getWidth(), bitmap.getHeight());
                try {
                    Bitmap bitmap3 = (Bitmap) c2d2A03.A09();
                    Canvas canvas2 = new Canvas(bitmap3);
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight() - height3);
                    int width = bitmap.getWidth();
                    int height4 = bitmap.getHeight() - height3;
                    AbstractC11090Sv.A00(bitmap);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, height3, width, height4);
                    C24750yX.A0C(bitmapCreateBitmap);
                    canvas2.drawBitmap(bitmapCreateBitmap, (Rect) null, rect, paint);
                    Matrix matrix = new Matrix();
                    matrix.preScale(1.0f, -1.0f);
                    int height5 = bitmap.getHeight() - height3;
                    int width2 = bitmap3.getWidth();
                    AbstractC11090Sv.A00(bitmap);
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, height5, width2, height3, matrix, zA0Q);
                    C24750yX.A0C(bitmapCreateBitmap2);
                    canvas2.drawBitmap(bitmapCreateBitmap2, (Rect) null, new Rect(0, bitmap.getHeight() - height3, bitmap.getWidth(), bitmap.getHeight()), paint);
                    Bitmap bitmap4 = (Bitmap) c2d2A03.A07().A09();
                    c2d2A03.close();
                    Bitmap bitmapA00 = A00(bitmap4, c4ku, this.A00);
                    C7Y0 c7y02 = this.A05;
                    if (c7y02 != null) {
                        C24750yX.A0G(bitmapA00, 0);
                        int width3 = bitmapA00.getWidth() * bitmapA00.getHeight();
                        int[] iArr = new int[width3];
                        int i3 = 0;
                        bitmapA00.getPixels(iArr, 0, bitmapA00.getWidth(), 0, 0, bitmapA00.getWidth(), bitmapA00.getHeight());
                        int i4 = 0;
                        int i5 = 0;
                        for (int i6 = 0; i6 < width3; i6++) {
                            int i7 = iArr[i6];
                            i4 += (i7 >> 16) & 255;
                            i3 += (i7 >> 8) & 255;
                            i5 += 255 & i7;
                        }
                        int iArgb = Color.argb(255, i4 / width3, i3 / width3, i5 / width3);
                        c7y02.A01.A03(AbstractC43351vP.A01(C29V.A0G.AiN(), iArgb) >= AbstractC43351vP.A01(C29V.A04.Aw8(), iArgb) ? EnumC25883CId.A03 : EnumC25883CId.A02);
                    }
                    C2D2 c2d2A032 = c4ku.A03(bitmap.getWidth(), bitmap.getHeight() - this.A01);
                    Bitmap bitmap5 = (Bitmap) c2d2A032.A09();
                    Canvas canvas3 = new Canvas(bitmap5);
                    canvas3.drawBitmap(bitmapA00, (Rect) null, new Rect(0, this.A00 - this.A01, bitmap5.getWidth(), bitmap5.getHeight()), paint);
                    Bitmap bitmapA002 = A00(bitmap5, c4ku, 0);
                    Paint paint2 = new Paint(zA0Q ? 1 : 0);
                    paint2.setColorFilter(new PorterDuffColorFilter(this.A04, PorterDuff.Mode.SRC_ATOP));
                    canvas3.drawBitmap(bitmapA002, (Rect) null, AbstractC93754aD.A0G(bitmap5, 0), paint2);
                    c2d2A032.close();
                    canvas.drawBitmap(bitmapA002, (Rect) null, new Rect(0, this.A01, bitmap.getWidth(), bitmap.getHeight()), paint2);
                    c2d2A07 = c2d2A01.A07();
                    C24750yX.A0F(c2d2A07);
                } catch (Throwable th) {
                    c2d2A03.close();
                    throw th;
                }
            }
            c2d2A01.close();
            return c2d2A07;
        } catch (Throwable th2) {
            C2D2.A04(c2d2A01);
            throw th2;
        }
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public String getName() {
        return "MdsImmersiveProfileGradientBlurPostProcessor";
    }
}
