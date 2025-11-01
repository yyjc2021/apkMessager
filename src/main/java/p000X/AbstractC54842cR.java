package p000X;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeRoundingFilter;

/* renamed from: X.2cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC54842cR {
    public static final boolean A00(C2D2 c2d2, C5K8 c5k8) {
        if (c5k8 == null || c2d2 == null) {
            return false;
        }
        Bitmap bitmap = (Bitmap) c2d2.A09();
        bitmap.setHasAlpha(true);
        boolean z = c5k8.A01;
        boolean z2 = c5k8.A00;
        if (z) {
            NativeRoundingFilter.toCircleFast(bitmap, z2);
            return true;
        }
        NativeRoundingFilter.toCircle(bitmap, z2);
        return true;
    }
}
