package p000X;

import android.graphics.Rect;
import android.graphics.drawable.RippleDrawable;

/* renamed from: X.S2j, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56354S2j extends RippleDrawable {
    public TVs A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        if (!this.A02) {
            this.A03 = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.A03 = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.A03;
    }
}
