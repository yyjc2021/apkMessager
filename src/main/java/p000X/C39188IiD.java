package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.IiD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39188IiD extends CustomFrameLayout {
    public Path A00;

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.A00);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        int iA06 = C0DX.A06(969045392);
        super.onSizeChanged(i, i2, i3, i4);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
        Path path = this.A00;
        path.reset();
        float f = dimensionPixelSize;
        path.addRoundRect(new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight()), f, f, Path.Direction.CW);
        C0DX.A0C(-920612259, iA06);
    }
}
