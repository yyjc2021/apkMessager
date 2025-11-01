package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Hkt */
/* loaded from: classes8.dex */
public final class C37229Hkt extends View {
    public ViewOnTouchListenerC37125Hiw A00;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = this.A00;
        if (viewOnTouchListenerC37125Hiw == null) {
            C24750yX.A0O("doodleDrawable");
            throw C0RU.createAndThrow();
        }
        viewOnTouchListenerC37125Hiw.draw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1883265624);
        super.onSizeChanged(i, i2, i3, i4);
        ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = this.A00;
        if (viewOnTouchListenerC37125Hiw == null) {
            C24750yX.A0O("doodleDrawable");
            throw C0RU.createAndThrow();
        }
        viewOnTouchListenerC37125Hiw.setBounds(getLeft(), getTop(), getRight(), getBottom());
        C0DX.A0C(-750638933, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA09 = AbstractC165627oS.A09(motionEvent, 560247748);
        boolean z = false;
        if (isEnabled()) {
            ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = this.A00;
            if (viewOnTouchListenerC37125Hiw == null) {
                C24750yX.A0O("doodleDrawable");
                throw C0RU.createAndThrow();
            }
            viewOnTouchListenerC37125Hiw.onTouch(this, motionEvent);
            z = true;
        }
        C0DX.A0B(1538077916, iA09);
        return z;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = this.A00;
        if (viewOnTouchListenerC37125Hiw != null) {
            return drawable == viewOnTouchListenerC37125Hiw || super.verifyDrawable(drawable);
        }
        C24750yX.A0O("doodleDrawable");
        throw C0RU.createAndThrow();
    }
}
