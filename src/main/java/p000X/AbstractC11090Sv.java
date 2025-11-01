package p000X;

import android.graphics.Bitmap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11090Sv {
    @NeverInline
    public static void A00(Bitmap bitmap) {
        if (bitmap != null && bitmap.isRecycled()) {
            throw AnonymousClass001.A0P(AnonymousClass001.A0Z(bitmap, "Bitmap is recycled: ", AnonymousClass001.A0k()));
        }
    }
}
