package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes10.dex */
public class QQ8 {
    public int A00;
    public int A01;
    public int A02;
    public C53997QlF A05 = null;
    public C53997QlF A04 = null;
    public C53997QlF[] A06 = new C53997QlF[4];
    public Paint A07 = new Paint(2);
    public int A03 = 0;
    public final Rect A08 = AbstractC36435HSq.A0Y();
    public final RectF A09 = AbstractC36435HSq.A0a();

    public void A00(Canvas canvas, float f, float f2) {
        Bitmap bitmapA02;
        C53997QlF c53997QlF = this.A05;
        Bitmap bitmapA022 = c53997QlF != null ? c53997QlF.A02() : null;
        Bitmap bitmap = C53997QlF.A0F;
        if (bitmapA022 != bitmap) {
            if (bitmapA022 != null) {
                Paint paint = this.A07;
                paint.setAlpha(255);
                canvas.drawBitmap(bitmapA022, f, f2, paint);
                return;
            }
            Paint paint2 = this.A07;
            paint2.setAlpha(255);
            C53997QlF[] c53997QlFArr = this.A06;
            int i = 0;
            int i2 = 0;
            do {
                C53997QlF c53997QlF2 = c53997QlFArr[i];
                if (c53997QlF2 != null && c53997QlF2.A04 == this.A02 + 1 && c53997QlFArr[i].A02() != null) {
                    i2++;
                }
                i++;
            } while (i < 4);
            C53997QlF c53997QlF3 = this.A04;
            Bitmap bitmapA023 = c53997QlF3 != null ? c53997QlF3.A02() : null;
            if (i2 != 4) {
                if (bitmapA023 != null && bitmapA023 != bitmap) {
                    int i3 = this.A02;
                    C53997QlF c53997QlF4 = this.A04;
                    int i4 = i3 - c53997QlF4.A04;
                    int i5 = 1 << i4;
                    int i6 = c53997QlF4.A00 >> i4;
                    int i7 = (this.A00 & (i5 - 1)) * i6;
                    int i8 = ((i5 - 1) & this.A01) * i6;
                    Rect rect = this.A08;
                    rect.set(i7, i8, i7 + i6, i6 + i8);
                    RectF rectF = this.A09;
                    C53997QlF c53997QlF5 = this.A04;
                    rectF.set(f, f2, c53997QlF5.A01 + f, c53997QlF5.A00 + f2);
                    canvas.drawBitmap(bitmapA023, rect, rectF, paint2);
                }
                if (i2 <= 0) {
                    return;
                }
            }
            int i9 = 0;
            do {
                int i10 = 0;
                do {
                    C53997QlF c53997QlF6 = c53997QlFArr[(i9 << 1) + i10];
                    if (c53997QlF6 != null && c53997QlF6.A04 == this.A02 + 1 && (bitmapA02 = c53997QlF6.A02()) != null && bitmapA02 != bitmap) {
                        int i11 = c53997QlF6.A00;
                        int i12 = i11 >> 1;
                        float f3 = (i12 * i9) + f;
                        float f4 = (i12 * i10) + f2;
                        Rect rect2 = this.A08;
                        rect2.set(0, 0, c53997QlF6.A01, i11);
                        RectF rectF2 = this.A09;
                        float f5 = i12;
                        rectF2.set(f3, f4, f5 + f3, f5 + f4);
                        canvas.drawBitmap(bitmapA02, rect2, rectF2, paint2);
                    }
                    i10++;
                } while (i10 < 2);
                i9++;
            } while (i9 < 2);
        }
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("{tile=");
        Object obj = this.A05;
        if (obj == null) {
            obj = "{x}";
        }
        sbA0p.append(obj);
        sbA0p.append(", mParentTile=");
        C53997QlF c53997QlF = this.A04;
        sbA0p.append(c53997QlF != null ? c53997QlF : "{x}");
        sbA0p.append(", status=");
        sbA0p.append(this.A03);
        return C18O.A0n(sbA0p);
    }
}
