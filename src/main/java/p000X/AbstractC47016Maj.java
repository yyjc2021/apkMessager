package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: X.Maj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC47016Maj {
    public static Drawable A00(Context context, int i) throws Resources.NotFoundException {
        Drawable drawable = context.getResources().getDrawable(i, null);
        if (drawable != null) {
            return drawable;
        }
        throw AnonymousClass001.A0O();
    }
}
