package p000X;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;

/* renamed from: X.TaT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58656TaT implements U9C {
    public AbstractC57097Sdo A02;
    public Paint A01 = AbstractC36435HSq.A0V(7);
    public int A00 = 3;

    @Override // p000X.U9C
    public void Cw7(float f) {
        this.A01.setAlpha((int) Math.rint(f * 255.0f));
    }

    @Override // p000X.U9C
    public void Cwg(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            Paint paint = this.A01;
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC57399Smd.A00(i, paint);
            } else {
                paint.setXfermode(new PorterDuffXfermode(THg.A01(i)));
            }
        }
    }
}
