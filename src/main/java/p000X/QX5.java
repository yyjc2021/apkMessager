package p000X;

import android.animation.ValueAnimator;
import java.util.List;

/* loaded from: classes10.dex */
public final class QX5 {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public final List A04 = AnonymousClass001.A0t();
    public final /* synthetic */ C52668PrL A05;

    public QX5(C52668PrL c52668PrL) {
        this.A05 = c52668PrL;
    }

    public static final void A00(QX5 qx5, float f, float f2, float f3, float f4) {
        float f5 = qx5.A02;
        float f6 = qx5.A03;
        float f7 = f5 + f3;
        float f8 = f6 + f4;
        qx5.A02 = f7;
        qx5.A03 = f8;
        float f9 = qx5.A00;
        float f10 = qx5.A01;
        float f11 = f9 + f;
        float f12 = f10 + f2;
        qx5.A00 = f11;
        qx5.A01 = f12;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addUpdateListener(new C54102QpA(qx5, qx5.A05, f9, f11, f10, f12, f5, f7, f6, f8));
        qx5.A04.add(valueAnimatorOfFloat);
    }
}
