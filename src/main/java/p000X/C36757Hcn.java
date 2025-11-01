package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hcn */
/* loaded from: classes8.dex */
public final class C36757Hcn extends Drawable {
    public final int A00;
    public final Paint A01;
    public final Path A02;
    public final Path A03;
    public final Path A04;
    public final Path A05;

    public C36757Hcn(int i, int i2) {
        this.A00 = i;
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A01 = paintA0U;
        paintA0U.setColor(i2);
        this.A04 = A00(C0RG.A00, i);
        this.A05 = A00(C0RG.A01, i);
        this.A02 = A00(C0RG.A0C, i);
        this.A03 = A00(C0RG.A0N, i);
    }

    public static final Path A00(Integer num, int i) {
        float f;
        float f2;
        float f3;
        float f4;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 0:
            case 2:
                f = 0.0f;
                break;
            case 1:
            default:
                f = 1.0f;
                break;
        }
        int i2 = ((int) f) * i;
        switch (iIntValue) {
            case 0:
            case 1:
                f2 = 0.0f;
                break;
            default:
                f2 = 1.0f;
                break;
        }
        int i3 = ((int) f2) * i;
        switch (iIntValue) {
            case 0:
            case 2:
                f3 = 1.0f;
                break;
            case 1:
            default:
                f3 = 2.0f;
                break;
        }
        int i4 = ((int) f3) * i;
        switch (iIntValue) {
            case 0:
            case 1:
                f4 = 1.0f;
                break;
            default:
                f4 = 2.0f;
                break;
        }
        Region region = new Region(i2, i3, i4, ((int) f4) * i);
        Path pathA0W = AbstractC36435HSq.A0W();
        float f5 = i;
        pathA0W.addCircle(f5, f5, f5, Path.Direction.CW);
        Region region2 = new Region();
        region2.setPath(pathA0W, region);
        region.op(region2, Region.Op.DIFFERENCE);
        Path boundaryPath = region.getBoundaryPath();
        C24750yX.A0C(boundaryPath);
        return boundaryPath;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int iA01 = AbstractC22355AkG.A01(this);
        int i = this.A00 * 2;
        float f = iA01 - i;
        float fA0C = AbstractC36437HSs.A0C(this) - i;
        Path path = this.A04;
        Paint paint = this.A01;
        canvas.drawPath(path, paint);
        path.close();
        canvas.translate(f, 0.0f);
        Path path2 = this.A05;
        canvas.drawPath(path2, paint);
        path2.close();
        canvas.translate(0.0f, fA0C);
        Path path3 = this.A03;
        canvas.drawPath(path3, paint);
        path3.close();
        canvas.translate(-f, 0.0f);
        Path path4 = this.A02;
        canvas.drawPath(path4, paint);
        path4.close();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
