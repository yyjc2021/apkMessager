package p000X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* renamed from: X.2FY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2FY extends C49x {
    public Bitmap A00() {
        Bitmap bitmap;
        C2D5 c2d5 = ((C2FX) this.A02).A04;
        if (c2d5 == null || (bitmap = c2d5.A04) == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C2FW(this);
    }
}
