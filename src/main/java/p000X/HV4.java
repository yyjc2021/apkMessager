package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class HV4 extends HV5 {
    public final boolean A00;
    public final boolean A01;

    public HV4(Drawable drawable, boolean z, boolean z2) {
        super(drawable);
        this.A01 = z;
        this.A00 = z2;
    }

    @NeverInline
    public static HV4 A00(Drawable drawable) {
        return new HV4(drawable, false, true);
    }

    @Override // p000X.HV5, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        canvas.scale(this.A00 ? -1.0f : 1.0f, this.A01 ? -1.0f : 1.0f, AbstractC22355AkG.A01(this) / 2.0f, AbstractC36437HSs.A0C(this) / 2.0f);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }
}
