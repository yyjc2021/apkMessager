package p000X;

import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;

/* renamed from: X.2ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53922ag extends ShapeDrawable implements AnonymousClass465 {
    public final /* synthetic */ C53472Zx A00;

    public C53922ag(C53472Zx c53472Zx, int i) {
        this.A00 = c53472Zx;
        Paint paint = getPaint();
        paint.setColor(i);
        paint.setDither(true);
        paint.setFilterBitmap(true);
    }
}
