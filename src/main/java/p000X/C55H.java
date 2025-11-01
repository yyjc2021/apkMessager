package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.55H */
/* loaded from: classes4.dex */
public final class C55H extends C49x {
    public C55P A00;

    public final C55P A00() {
        C55P c55p = this.A00;
        if (c55p != null) {
            return c55p;
        }
        C55P c55p2 = (C55P) this.A02.A06();
        this.A00 = c55p2;
        return c55p2;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C55F(this);
    }
}
