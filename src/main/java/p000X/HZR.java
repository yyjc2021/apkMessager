package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HZR {
    public int A00;
    public int A01;
    public int A02;
    public Rect A03;
    public final Bitmap A04;
    public final List A05;
    public final List A06;

    public HZR(Bitmap bitmap) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A06 = arrayListA0t;
        this.A00 = 16;
        this.A01 = 12544;
        this.A02 = -1;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        this.A05 = arrayListA0t2;
        if (bitmap == null || bitmap.isRecycled()) {
            throw AnonymousClass001.A0L("Bitmap is not valid");
        }
        arrayListA0t2.add(HZS.A05);
        this.A04 = bitmap;
        arrayListA0t.add(HZT.A06);
        arrayListA0t.add(HZT.A08);
        arrayListA0t.add(HZT.A04);
        arrayListA0t.add(HZT.A05);
        arrayListA0t.add(HZT.A07);
        arrayListA0t.add(HZT.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HZS A00() {
        int iMax;
        int i;
        double dSqrt;
        Bitmap bitmap = this.A04;
        if (bitmap == null) {
            throw new AssertionError();
        }
        Bitmap bitmapCreateScaledBitmap = bitmap;
        if (this.A01 > 0) {
            int width = bitmap.getWidth() * bitmap.getHeight();
            int i2 = this.A01;
            if (width > i2) {
                dSqrt = Math.sqrt(i2 / width);
                if (dSqrt > 0.0d) {
                    int iA07 = AbstractC36435HSq.A07(bitmap.getWidth() * dSqrt);
                    int iA072 = AbstractC36435HSq.A07(bitmap.getHeight() * dSqrt);
                    AbstractC11090Sv.A00(bitmap);
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iA07, iA072, false);
                }
            }
        } else if (this.A02 > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i = this.A02)) {
            dSqrt = i / iMax;
            if (dSqrt > 0.0d) {
            }
        }
        Rect rect = this.A03;
        if (bitmapCreateScaledBitmap != bitmap && rect != null) {
            double width2 = bitmapCreateScaledBitmap.getWidth() / bitmap.getWidth();
            rect.left = (int) Math.floor(rect.left * width2);
            rect.top = (int) Math.floor(rect.top * width2);
            rect.right = Math.min(AbstractC36435HSq.A07(rect.right * width2), bitmapCreateScaledBitmap.getWidth());
            rect.bottom = Math.min(AbstractC36435HSq.A07(rect.bottom * width2), bitmapCreateScaledBitmap.getHeight());
        }
        int width3 = bitmapCreateScaledBitmap.getWidth();
        int height = bitmapCreateScaledBitmap.getHeight();
        int[] iArr = new int[width3 * height];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width3, 0, 0, width3, height);
        Rect rect2 = this.A03;
        if (rect2 != null) {
            int iWidth = rect2.width();
            int iHeight = this.A03.height();
            int[] iArr2 = new int[iWidth * iHeight];
            for (int i3 = 0; i3 < iHeight; i3++) {
                Rect rect3 = this.A03;
                System.arraycopy(iArr, ((rect3.top + i3) * width3) + rect3.left, iArr2, i3 * iWidth, iWidth);
            }
            iArr = iArr2;
        }
        int i4 = this.A00;
        List list = this.A05;
        HZW hzw = new HZW(iArr, list.isEmpty() ? null : (InterfaceC44076Kqh[]) list.toArray(new InterfaceC44076Kqh[list.size()]), i4);
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        HZS hzs = new HZS(hzw.A00, this.A06);
        List list2 = hzs.A03;
        int size = list2.size();
        for (int i5 = 0; i5 < size; i5++) {
            HZT hzt = (HZT) list2.get(i5);
            float[] fArr = hzt.A02;
            int i6 = 0;
            int i7 = 0;
            float f = 0.0f;
            do {
                float f2 = fArr[i7];
                if (f2 > 0.0f) {
                    f += f2;
                }
                i7++;
            } while (i7 < 3);
            if (f != 0.0f) {
                do {
                    float f3 = fArr[i6];
                    if (f3 > 0.0f) {
                        fArr[i6] = f3 / f;
                    }
                    i6++;
                } while (i6 < 3);
            }
            Map map = hzs.A04;
            List list3 = hzs.A02;
            int size2 = list3.size();
            float f4 = 0.0f;
            C41791Jne c41791Jne = null;
            for (int i8 = 0; i8 < size2; i8++) {
                C41791Jne c41791Jne2 = (C41791Jne) list3.get(i8);
                float[] fArrA01 = c41791Jne2.A01();
                float f5 = fArrA01[1];
                float[] fArr2 = hzt.A01;
                if (f5 >= fArr2[0] && f5 <= fArr2[2]) {
                    float f6 = fArrA01[2];
                    float[] fArr3 = hzt.A00;
                    if (f6 >= fArr3[0] && f6 <= fArr3[2] && !hzs.A00.get(c41791Jne2.A05)) {
                        float[] fArrA012 = c41791Jne2.A01();
                        C41791Jne c41791Jne3 = hzs.A01;
                        int i9 = c41791Jne3 != null ? c41791Jne3.A04 : 1;
                        float[] fArr4 = hzt.A02;
                        float f7 = fArr4[0];
                        float fA01 = f7 > 0.0f ? f7 * (1.0f - AbstractC165607oQ.A01(fArrA012[1], fArr2[1])) : 0.0f;
                        float f8 = fArr4[1];
                        float fA012 = f8 > 0.0f ? f8 * (1.0f - AbstractC165607oQ.A01(fArrA012[2], fArr3[1])) : 0.0f;
                        float f9 = fArr4[2];
                        float f10 = fA01 + fA012 + (f9 > 0.0f ? f9 * (c41791Jne2.A04 / i9) : 0.0f);
                        if (c41791Jne == null || f10 > f4) {
                            c41791Jne = c41791Jne2;
                            f4 = f10;
                        }
                    }
                }
            }
            if (c41791Jne != null) {
                hzs.A00.append(c41791Jne.A05, true);
            }
            map.put(hzt, c41791Jne);
        }
        hzs.A00.clear();
        return hzs;
    }

    public void A01(int i, int i2, int i3, int i4) {
        Bitmap bitmap = this.A04;
        if (bitmap != null) {
            Rect rectA0Y = this.A03;
            if (rectA0Y == null) {
                rectA0Y = AbstractC36435HSq.A0Y();
                this.A03 = rectA0Y;
            }
            rectA0Y.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
            if (!this.A03.intersect(i, i2, i3, i4)) {
                throw AnonymousClass001.A0L("The given region must intersect with the Bitmap's dimensions.");
            }
        }
    }
}
