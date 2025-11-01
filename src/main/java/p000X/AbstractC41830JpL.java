package p000X;

import android.content.Context;
import android.graphics.Color;
import android.util.LruCache;

/* renamed from: X.JpL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41830JpL {
    public static final LruCache A00 = new LruCache(100);

    public static final int A00(float f, float f2, float f3, int i) {
        float[] fArr = new float[3];
        AbstractC43351vP.A08(Color.red(i), Color.green(i), Color.blue(i), fArr);
        return AbstractC43351vP.A07(new float[]{fArr[0], fArr[1], fArr[2] * ((float) Math.max(Math.min((((r0 / 255.0f) * 0.299f) + ((r1 / 255.0f) * 0.587f) + ((r6 / 255.0f) * 0.114f)) * f, f3), f2))});
    }

    public static final C62O A01(C41681s6 c41681s6, float[] fArr) {
        C62O c62oA0T = AbstractC22353AkE.A0T();
        Context contextA00 = C41681s6.A00(c41681s6);
        float fA02 = AbstractC36435HSq.A02(contextA00, fArr[0]);
        float fA022 = AbstractC36435HSq.A02(contextA00, fArr[1]);
        float[] fArr2 = {fA02, fA02, fA022, fA022, 0.0f, 0.0f, 0.0f, 0.0f};
        AbstractC36439HSu.A1Y(fArr2, AbstractC36435HSq.A02(contextA00, fArr[2]), AbstractC36435HSq.A02(contextA00, fArr[3]));
        c62oA0T.setCornerRadii(fArr2);
        return c62oA0T;
    }
}
