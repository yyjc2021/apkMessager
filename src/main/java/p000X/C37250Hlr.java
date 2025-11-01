package p000X;

import android.graphics.Outline;
import android.graphics.Path;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.Hlr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37250Hlr extends ViewOutlineProvider {
    public float A00;
    public Integer A01;

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        float f;
        float f2;
        float[] fArr;
        boolean zA0Q = C24750yX.A0Q(0, view, outline);
        Integer num = this.A01;
        if (num == C0RG.A00) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.A00);
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        Path pathA0W = AbstractC36435HSq.A0W();
        int iIntValue = num.intValue();
        if (iIntValue == zA0Q) {
            f = width;
            f2 = height;
            fArr = new float[8];
            float f3 = this.A00;
            fArr[0] = f3;
            fArr[zA0Q ? 1 : 0] = f3;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
        } else {
            if (iIntValue != 2) {
                if (iIntValue == 3) {
                    f = width;
                    f2 = height;
                    fArr = new float[8];
                    AbstractC22353AkE.A1W(fArr, 0.0f, 0, zA0Q ? 1 : 0, 2);
                    AbstractC22353AkE.A1W(fArr, 0.0f, 3, 4, 5);
                    float f4 = this.A00;
                    fArr[6] = f4;
                    fArr[7] = f4;
                    pathA0W.addRoundRect(0.0f, 0.0f, f, f2, fArr, Path.Direction.CW);
                    outline.setConvexPath(pathA0W);
                }
                if (iIntValue == 4) {
                    f = width;
                    f2 = height;
                    fArr = new float[8];
                    AbstractC22353AkE.A1W(fArr, 0.0f, 0, zA0Q ? 1 : 0, 2);
                    fArr[3] = 0.0f;
                    float f5 = this.A00;
                    fArr[4] = f5;
                    fArr[5] = f5;
                    fArr[6] = 0.0f;
                    fArr[7] = 0.0f;
                    pathA0W.addRoundRect(0.0f, 0.0f, f, f2, fArr, Path.Direction.CW);
                }
                outline.setConvexPath(pathA0W);
            }
            f = width;
            f2 = height;
            fArr = new float[8];
            fArr[0] = 0.0f;
            fArr[zA0Q ? 1 : 0] = 0.0f;
            float f6 = this.A00;
            fArr[2] = f6;
            fArr[3] = f6;
        }
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        pathA0W.addRoundRect(0.0f, 0.0f, f, f2, fArr, Path.Direction.CW);
        outline.setConvexPath(pathA0W);
    }
}
