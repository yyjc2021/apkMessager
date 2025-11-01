package p000X;

import android.graphics.Bitmap;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class HXY implements C4AP {
    public static HXY A00;

    public static C2D2 A00(Object obj) {
        return C2D2.A00(C2D2.A05, A01(), obj);
    }

    @NeverInline
    public static HXY A01() {
        HXY hxy = A00;
        if (hxy != null) {
            return hxy;
        }
        HXY hxy2 = new HXY();
        A00 = hxy2;
        return hxy2;
    }

    @Override // p000X.C4AP
    public /* bridge */ /* synthetic */ void Cml(Object obj) {
        ((Bitmap) obj).recycle();
    }
}
