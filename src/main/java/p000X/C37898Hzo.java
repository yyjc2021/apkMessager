package p000X;

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hzo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37898Hzo extends HV5 implements C4E4 {
    public boolean A00;
    public final Rect A01;
    public final RenderNode A02;
    public final RenderNode A03;
    public final Object A04;

    public C37898Hzo(Drawable drawable, Float f, Float f2, Float f3, Object obj, float f4, int i) {
        super(drawable);
        this.A04 = obj;
        this.A00 = true;
        this.A03 = new RenderNode("content");
        RenderNode renderNode = new RenderNode("blur");
        this.A02 = renderNode;
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        this.A01 = rectA0Y;
        rectA0Y.set(drawable.getBounds());
        float fFloatValue = f != null ? f.floatValue() : 1.0f;
        float fFloatValue2 = f2 != null ? f2.floatValue() : 0.8f;
        float fFloatValue3 = f3 != null ? f3.floatValue() : 0.0f;
        float[] fArrA1a = AbstractC36436HSr.A1a(0.0f, 20);
        AbstractC22360AkL.A1U(fArrA1a, 0.0f);
        fArrA1a[4] = (i >>> 16) & 255;
        fArrA1a[5] = 0.0f;
        fArrA1a[6] = 0.0f;
        fArrA1a[7] = 0.0f;
        fArrA1a[8] = 0.0f;
        fArrA1a[9] = (i >>> 8) & 255;
        fArrA1a[10] = 0.0f;
        fArrA1a[11] = 0.0f;
        fArrA1a[12] = 0.0f;
        fArrA1a[13] = 0.0f;
        fArrA1a[14] = i & 255;
        fArrA1a[15] = 0.0f;
        fArrA1a[16] = 0.0f;
        fArrA1a[17] = 0.0f;
        fArrA1a[18] = fFloatValue2;
        fArrA1a[19] = fFloatValue3;
        float f5 = f4 * fFloatValue;
        renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(new ColorMatrix(fArrA1a))), RenderEffect.createBlurEffect(f5, f5, Shader.TileMode.CLAMP)));
    }

    @Override // p000X.C4BZ
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        Object obj;
        C24750yX.A0G(c4e4, 0);
        return (c4e4 instanceof C37898Hzo) && (obj = this.A04) != null && obj.equals(((C37898Hzo) c4e4).A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    @Override // p000X.HV5, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        RenderNode renderNode;
        RenderNode renderNode2;
        C24750yX.A0G(canvas, 0);
        if (!canvas.isHardwareAccelerated()) {
            super.draw(canvas);
            return;
        }
        if (!this.A00) {
            renderNode = this.A03;
            if (renderNode.hasDisplayList()) {
                renderNode2 = this.A02;
                if (!renderNode2.hasDisplayList()) {
                    renderNode = this.A03;
                    Rect rect = this.A01;
                    renderNode.setPosition(rect);
                    Rect rect2 = new Rect(rect);
                    rect2.inset(-(rect.width() / 8), -(rect.height() / 8));
                    renderNode2 = this.A02;
                    renderNode2.setPosition(rect2);
                    try {
                        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                        C24750yX.A0C(recordingCanvasBeginRecording);
                        super.draw(recordingCanvasBeginRecording);
                        try {
                            RecordingCanvas recordingCanvasBeginRecording2 = renderNode2.beginRecording();
                            C24750yX.A0C(recordingCanvasBeginRecording2);
                            recordingCanvasBeginRecording2.translate((AbstractC36435HSq.A03(rect2) / 2.0f) - (AbstractC36435HSq.A03(rect) / 2.0f), (rect2.height() / 2.0f) - (rect.height() / 2.0f));
                            recordingCanvasBeginRecording2.drawRenderNode(renderNode);
                            renderNode2.endRecording();
                            this.A00 = false;
                        } catch (Throwable th) {
                            renderNode2.endRecording();
                            throw th;
                        }
                    } finally {
                        renderNode.endRecording();
                    }
                }
            }
        }
        canvas.drawRenderNode(renderNode2);
        canvas.drawRenderNode(renderNode);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        C37053Hhm c37053Hhm = new C37053Hhm();
        c37053Hhm.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37053Hhm;
    }

    @Override // p000X.HV5, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        if ((drawable instanceof AnonymousClass486) && ((AnonymousClass486) drawable).A0A()) {
            this.A00 = true;
        }
        super.invalidateDrawable(drawable);
    }

    @Override // p000X.HV5, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A01.set(rect);
        this.A00 = true;
    }
}
