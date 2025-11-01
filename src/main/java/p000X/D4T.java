package p000X;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes6.dex */
public final class D4T {
    public float A00;
    public float A01;
    public int[] A02 = new int[2];
    public static final float A05 = AbstractC81593qX.A00(24.0f);
    public static final float A03 = AbstractC81593qX.A00(4.0f);
    public static final float A04 = AbstractC81593qX.A00(94.0f);
    public static final float A06 = AbstractC81593qX.A00(8.0f);
    public static final float A07 = AbstractC81593qX.A00(16.0f);

    /* JADX WARN: Removed duplicated region for block: B:36:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(MotionEvent motionEvent, View view, float[] fArr) {
        float rawY;
        C24750yX.A0G(view, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(fArr);
        float f = 0.0f;
        if (Build.VERSION.SDK_INT == 30) {
            float f2 = this.A00;
            if (f2 > 0.0f) {
                rawY = this.A01;
                if (rawY > 0.0f) {
                    f = f2;
                } else {
                    int[] iArr = this.A02;
                    if (iArr == null) {
                        throw AnonymousClass001.A0O();
                    }
                    view.getLocationOnScreen(iArr);
                    C24750yX.A0F(this.A02);
                    float x = r0[0] + motionEvent.getX();
                    C24750yX.A0F(this.A02);
                    float y = r0[zA1Z ? 1 : 0] + motionEvent.getY();
                    f = A03;
                    float f3 = x + f;
                    rawY = A04;
                    float f4 = A05;
                    float f5 = y + rawY + f4;
                    int[] iArr2 = this.A02;
                    C24750yX.A0F(iArr2);
                    float width = iArr2[0] + view.getWidth();
                    int[] iArr3 = this.A02;
                    C24750yX.A0F(iArr3);
                    float height = iArr3[zA1Z ? 1 : 0] + view.getHeight();
                    if (x <= width && y <= height && AbstractC165607oQ.A01(f3, motionEvent.getRawX()) <= A06 && AbstractC165607oQ.A01(f5, motionEvent.getRawY()) <= A07) {
                        this.A02 = null;
                        this.A00 = motionEvent.getRawX() - x;
                        rawY = (motionEvent.getRawY() - y) - f4;
                        this.A01 = rawY;
                        f2 = this.A00;
                        f = f2;
                    }
                }
            }
        } else {
            rawY = 0.0f;
        }
        fArr[0] = motionEvent.getRawX() - f;
        fArr[zA1Z ? 1 : 0] = motionEvent.getRawY() - rawY;
    }
}
