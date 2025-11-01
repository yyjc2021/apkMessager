package p000X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125965wM {

    @Deprecated
    public float A00;

    @Deprecated
    public float A01;

    @Deprecated
    public float A02;

    @Deprecated
    public float A03;

    @Deprecated
    public float A04;
    public final List A05 = new ArrayList();
    public final List A06 = new ArrayList();

    public C125965wM() {
        A02(0.0f, 270.0f, 0.0f);
    }

    public static void A00(C125965wM c125965wM, float f) {
        float f2 = c125965wM.A00;
        if (f2 != f) {
            float f3 = ((f - f2) + 360.0f) % 360.0f;
            if (f3 <= 180.0f) {
                float f4 = c125965wM.A02;
                float f5 = c125965wM.A03;
                C126015wR c126015wR = new C126015wR();
                c126015wR.A01 = f4;
                c126015wR.A05 = f5;
                c126015wR.A02 = f4;
                c126015wR.A00 = f5;
                c126015wR.A03 = c125965wM.A00;
                c126015wR.A04 = f3;
                c125965wM.A06.add(new C126025wS(c126015wR));
                c125965wM.A00 = f;
            }
        }
    }

    public void A01(float f, float f2) {
        C126035wT c126035wT = new C126035wT();
        c126035wT.A00 = f;
        c126035wT.A01 = f2;
        this.A05.add(c126035wT);
        C126045wU c126045wU = new C126045wU(c126035wT, this.A02, this.A03);
        C126035wT c126035wT2 = c126045wU.A02;
        float degrees = ((float) Math.toDegrees(Math.atan((c126035wT2.A01 - c126045wU.A01) / (c126035wT2.A00 - c126045wU.A00)))) + 270.0f;
        A00(this, degrees);
        this.A06.add(c126045wU);
        this.A00 = degrees;
        this.A02 = f;
        this.A03 = f2;
    }

    public void A02(float f, float f2, float f3) {
        this.A04 = f;
        this.A02 = 0.0f;
        this.A03 = f;
        this.A00 = f2;
        this.A01 = (f2 + f3) % 360.0f;
        this.A05.clear();
        this.A06.clear();
    }

    public void A03(Matrix matrix, Path path) {
        List list = this.A05;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C7BN c7bn = (C7BN) list.get(i);
            if (c7bn instanceof C126015wR) {
                C126015wR c126015wR = (C126015wR) c7bn;
                Matrix matrix2 = ((C7BN) c126015wR).A00;
                matrix.invert(matrix2);
                path.transform(matrix2);
                RectF rectF = C126015wR.A06;
                rectF.set(c126015wR.A01, c126015wR.A05, c126015wR.A02, c126015wR.A00);
                path.arcTo(rectF, c126015wR.A03, c126015wR.A04, false);
            } else {
                C126035wT c126035wT = (C126035wT) c7bn;
                Matrix matrix3 = ((C7BN) c126035wT).A00;
                matrix.invert(matrix3);
                path.transform(matrix3);
                path.lineTo(c126035wT.A00, c126035wT.A01);
            }
            path.transform(matrix);
        }
    }
}
