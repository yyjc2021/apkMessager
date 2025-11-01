package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: X.7Bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C152637Bz extends Drawable.ConstantState {
    public Drawable.ConstantState A00;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        return this.A00.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.A00.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        AnonymousClass522 anonymousClass522 = new AnonymousClass522();
        ((AbstractC37094HiR) anonymousClass522).A00 = this.A00.newDrawable(resources);
        return anonymousClass522;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        AnonymousClass522 anonymousClass522 = new AnonymousClass522();
        ((AbstractC37094HiR) anonymousClass522).A00 = this.A00.newDrawable(resources, theme);
        return anonymousClass522;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        AnonymousClass522 anonymousClass522 = new AnonymousClass522();
        ((AbstractC37094HiR) anonymousClass522).A00 = this.A00.newDrawable();
        return anonymousClass522;
    }
}
