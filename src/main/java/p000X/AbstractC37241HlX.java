package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.Choreographer;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.util.Random;

/* renamed from: X.HlX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37241HlX extends View implements LifecycleOwner {
    public static final RadialGradient A0L;
    public static final RadialGradient A0M;
    public static final RadialGradient A0N;
    public static final RadialGradient A0O;
    public static final RadialGradient A0P;
    public static final RadialGradient A0Q;
    public static final RadialGradient A0R;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public long A07;
    public Paint A08;
    public RectF A09;
    public RectF A0A;
    public RectF A0B;
    public RectF A0C;
    public RectF A0D;
    public RectF A0E;
    public RectF A0F;
    public Lifecycle A0G;
    public LifecycleRegistry A0H;
    public ChoreographerFrameCallbackC42171Jyq A0I;
    public Random A0J;
    public boolean A0K;

    static {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        A0Q = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-16738616, 38600}, new float[]{0.0f, 1.0f}, tileMode);
        A0P = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-5902106, 10875110}, new float[]{0.0f, 1.0f}, tileMode);
        A0R = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-14298266, 2478950}, new float[]{0.0f, 1.0f}, tileMode);
        A0L = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-9546271, 7230945}, new float[]{0.0f, 1.0f}, tileMode);
        A0O = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-7900161, 8877055}, new float[]{0.0f, 1.0f}, tileMode);
        A0N = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-353321, 16423895}, new float[]{0.0f, 1.0f}, tileMode);
        A0M = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-7691, 1090511349, 16769525}, new float[]{0.0f, 0.4f, 1.0f}, tileMode);
    }

    public static final void A00(Canvas canvas, RadialGradient radialGradient, AbstractC37241HlX abstractC37241HlX, float f, float f2, float f3, float f4) {
        abstractC37241HlX.A08.setShader(radialGradient);
        int[] iArr = AbstractC37238Hl8.A0d;
        C43386KeY c43386KeY = new C43386KeY(canvas, abstractC37241HlX, f, f2, f3, f4);
        AbstractC36437HSs.A1C(canvas);
        c43386KeY.invoke();
        canvas.restore();
    }

    public static void A01(RectF rectF, View view, float f, float f2) {
        float f3 = f2 / 2.0f;
        rectF.set((view.getWidth() / 2.0f) - f, view.getHeight() - f3, (view.getWidth() / 2.0f) + f, view.getHeight() + f3);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A0G;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        int[] iArr = AbstractC37238Hl8.A0d;
        C43751KkZ c43751KkZA00 = C43751KkZ.A00(canvas, this, 22);
        AbstractC36437HSs.A1C(canvas);
        c43751KkZA00.invoke();
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1507169481);
        super.onSizeChanged(i, i2, i3, i4);
        float fA04 = (AbstractC36435HSq.A04(this) * 4.0f) / 5.0f;
        float fA05 = (AbstractC36435HSq.A05(this) * 0.5f) / 2.0f;
        float f = (fA04 * 2.0f) / 3.0f;
        this.A0E.set((-fA04) / 3.0f, AbstractC36435HSq.A05(this) - fA05, f, AbstractC36435HSq.A05(this) + fA05);
        float f2 = fA04 / 2.0f;
        this.A0D.set((AbstractC36435HSq.A04(this) / 2.0f) - f2, AbstractC36435HSq.A05(this) - fA05, (AbstractC36435HSq.A04(this) / 2.0f) + f2, AbstractC36435HSq.A05(this) + fA05);
        this.A0F.set(AbstractC36435HSq.A04(this) - f, AbstractC36435HSq.A05(this) - fA05, AbstractC36435HSq.A04(this) + ((fA04 * 1.0f) / 3.0f), AbstractC36435HSq.A05(this) + fA05);
        float fA042 = AbstractC36435HSq.A04(this) * 1.2f;
        float f3 = fA042 / 2.0f;
        float fA052 = ((AbstractC36435HSq.A05(this) * 5.0f) / 10.0f) / 2.0f;
        this.A09.set((AbstractC36435HSq.A04(this) / 2.0f) - f3, AbstractC36435HSq.A05(this) - fA052, (AbstractC36435HSq.A04(this) / 2.0f) + f3, AbstractC36435HSq.A05(this) + fA052);
        A01(this.A0C, this, f3, (AbstractC36435HSq.A05(this) * 4.0f) / 10.0f);
        A01(this.A0B, this, f3, AbstractC36435HSq.A05(this) * 0.18f);
        A01(this.A0A, this, f3, AbstractC36435HSq.A05(this) * 0.083f);
        C0DX.A0C(2081272947, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        boolean z = false;
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (isShown()) {
            if (this.A0K) {
                return;
            }
            Choreographer.getInstance().postFrameCallback(this.A0I);
            z = true;
        } else if (!this.A0K) {
            return;
        } else {
            Choreographer.getInstance().removeFrameCallback(this.A0I);
        }
        this.A0K = z;
    }
}
