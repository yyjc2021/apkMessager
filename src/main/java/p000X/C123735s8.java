package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* renamed from: X.5s8 */
/* loaded from: classes4.dex */
public final class C123735s8 extends Drawable.ConstantState {
    public final int A00;
    public final String A01;
    public final Typeface A02;

    public C123735s8(Typeface typeface, String str, int i) {
        this.A01 = str;
        this.A02 = typeface;
        this.A00 = i;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C123725s7(this.A02, this.A01, this.A00);
    }
}
