package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* renamed from: X.AwA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23055AwA extends FrameLayout {
    public final Paint A00;
    public final /* synthetic */ C25250Bt5 A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23055AwA(Context context, C25250Bt5 c25250Bt5) {
        super(context);
        this.A01 = c25250Bt5;
        setLayerType(2, null);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.A00 = paint;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), new int[]{0, -16777216}, new float[]{0.0f, this.A01.A00}, Shader.TileMode.CLAMP);
        Paint paint = this.A00;
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        canvas.restoreToCount(iSaveLayer);
    }
}
