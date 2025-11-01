package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* renamed from: X.AvY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23019AvY extends Drawable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public ValueAnimator A04;
    public Matrix A05;
    public Paint A06;
    public C41681s6 A07;
    public boolean A08;
    public boolean A09;
    public final C2KV A0A = new C2KV();

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[PHI: r8
      0x003e: PHI (r8v3 boolean) = (r8v1 boolean), (r8v4 boolean) binds: [B:20:0x003c, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:27:0x0071, B:29:0x0077, B:30:0x007e), top: B:61:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        boolean z;
        boolean z2;
        int iSave;
        Float fValueOf;
        C2KV c2kv;
        Shader shader;
        C24750yX.A0G(canvas, 0);
        ValueAnimator valueAnimator = this.A04;
        boolean zA1S = AnonymousClass001.A1S(valueAnimator);
        Integer numValueOf = null;
        Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
        Number number = animatedValue instanceof Float ? (Number) animatedValue : null;
        float fFloatValue = this.A00 * (number != null ? number.floatValue() : 0.0f);
        Paint paint = this.A06;
        Matrix matrix = this.A05;
        try {
            if (zA1S && paint != null && matrix != null) {
                z = true;
                if (valueAnimator != null) {
                    boolean zIsRunning = valueAnimator.isRunning();
                    z2 = true;
                    if (zIsRunning) {
                        numValueOf = Integer.valueOf(canvas.saveLayer(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, null));
                    }
                }
                iSave = canvas.save();
                fValueOf = Float.valueOf(fFloatValue);
                if (fValueOf != null) {
                    canvas.translate(fValueOf.floatValue(), 0.0f);
                }
                c2kv = this.A0A;
                c2kv.draw(canvas);
                if (zA1S && paint != null && matrix != null && this.A03 > 0) {
                    matrix.reset();
                    if (z2) {
                        Shader shader2 = paint.getShader();
                        if (shader2 != null) {
                            shader2.setLocalMatrix(matrix);
                        }
                        canvas.drawRect(0.0f, 0.0f, this.A03, c2kv.A09 != null ? r0.getHeight() : 0.0f, paint);
                    }
                    matrix.reset();
                    matrix.postTranslate(-this.A03, 0.0f);
                    matrix.postRotate(180.0f);
                    shader = paint.getShader();
                    if (shader != null) {
                        shader.setLocalMatrix(matrix);
                    }
                    canvas.translate(getBounds().right - this.A03, 0.0f);
                    canvas.drawRect(0.0f, 0.0f, this.A03, c2kv.A09 == null ? r0.getHeight() : 0.0f, paint);
                }
                if (numValueOf == null) {
                    canvas.restoreToCount(numValueOf.intValue());
                    return;
                }
                return;
            }
            z = false;
            fValueOf = Float.valueOf(fFloatValue);
            if (fValueOf != null) {
            }
            c2kv = this.A0A;
            c2kv.draw(canvas);
            if (zA1S) {
                matrix.reset();
                if (z2) {
                }
                matrix.reset();
                matrix.postTranslate(-this.A03, 0.0f);
                matrix.postRotate(180.0f);
                shader = paint.getShader();
                if (shader != null) {
                }
                canvas.translate(getBounds().right - this.A03, 0.0f);
                canvas.drawRect(0.0f, 0.0f, this.A03, c2kv.A09 == null ? r0.getHeight() : 0.0f, paint);
            }
            if (numValueOf == null) {
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
        z2 = false;
        if (z) {
        }
        iSave = canvas.save();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Layout layout = this.A0A.A09;
        return layout != null ? layout.getHeight() : this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Layout layout = this.A0A.A09;
        return layout != null ? layout.getWidth() : this.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        C41731sB c41731sB;
        super.setBounds(i, i2, i3, i4);
        C41681s6 c41681s6 = this.A07;
        int iA01 = (c41681s6 == null || (c41731sB = c41681s6.A0E) == null) ? 0 : c41731sB.A01(3.0f);
        this.A0A.setBounds(i + iA01, i2, i3 - iA01, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
