package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.Ij9 */
/* loaded from: classes8.dex */
public final class C39203Ij9 extends CustomFrameLayout implements InterfaceC44139Krj {
    public C37113Hik A00;
    public boolean A01;
    public float[] A02;
    public final int A03;
    public final Path A04;
    public final RectF A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39203Ij9(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2132344832);
        this.A03 = dimensionPixelOffset;
        float[] fArr = new float[8];
        float f = dimensionPixelOffset;
        fArr[0] = f;
        AbstractC22360AkL.A1U(fArr, f);
        AbstractC165637oT.A1U(fArr, f);
        this.A02 = fArr;
        this.A04 = AbstractC36435HSq.A0W();
        this.A05 = AbstractC36435HSq.A0a();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Path path = this.A04;
        path.reset();
        RectF rectF = this.A05;
        rectF.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        path.addRoundRect(rectF, this.A02, Path.Direction.CCW);
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(974197679);
        super.onAttachedToWindow();
        this.A01 = true;
        C0DX.A0C(-1594724502, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1112397847);
        super.onDetachedFromWindow();
        this.A01 = false;
        C0DX.A0C(1609347508, iA06);
    }
}
