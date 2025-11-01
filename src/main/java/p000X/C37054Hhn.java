package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.Hhn */
/* loaded from: classes8.dex */
public final class C37054Hhn extends Drawable.ConstantState {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C37091HiO(this);
    }
}
