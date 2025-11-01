package p000X;

import android.graphics.Canvas;
import android.view.View;

/* renamed from: X.Hks, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37228Hks extends View {
    public IXI A00;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        this.A00.draw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A00.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        super.setContentDescription(charSequence);
        setAccessibilityDelegate(new HW7(this, 0));
    }
}
