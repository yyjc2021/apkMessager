package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class HWU extends C111655Li implements InterfaceC44084Kqp {
    public Drawable A00;
    public InterfaceC44419KwN A01;

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isVisible()) {
            InterfaceC44419KwN interfaceC44419KwN = this.A01;
            if (interfaceC44419KwN != null) {
                interfaceC44419KwN.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.A00;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.A00.draw(canvas);
            }
        }
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        InterfaceC44419KwN interfaceC44419KwN = this.A01;
        if (interfaceC44419KwN != null) {
            interfaceC44419KwN.CeN(z);
        }
        return super.setVisible(z, z2);
    }
}
