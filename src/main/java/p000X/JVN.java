package p000X;

import android.graphics.Rect;
import com.facebook.messaging.media.editing.MultimediaEditorScrimOverlayView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.photos.editing.layer.Layer;

/* loaded from: classes8.dex */
public final class JVN {
    public final /* synthetic */ CanvasEditorView A00;

    public JVN(CanvasEditorView canvasEditorView) {
        this.A00 = canvasEditorView;
    }

    public void A00(C38285IEu c38285IEu) {
        int i;
        int i2;
        final int i3;
        final int i4;
        final int i5;
        CanvasEditorView canvasEditorView = this.A00;
        if (c38285IEu.equals(canvasEditorView.A06)) {
            return;
        }
        canvasEditorView.A06 = c38285IEu;
        int i6 = c38285IEu.A04;
        final int i7 = c38285IEu.A03;
        if (c38285IEu.A01 % 180 != 0) {
            i = c38285IEu.A00;
            i2 = c38285IEu.A02;
        } else {
            i = c38285IEu.A02;
            i2 = c38285IEu.A00;
        }
        float f = i;
        float f2 = i2;
        float f3 = i6;
        float f4 = i7;
        if (f3 / f4 > f / f2) {
            i4 = (int) ((f4 / f2) * f);
            i5 = (i6 - i4) / 2;
            i3 = 0;
        } else {
            int i8 = (int) ((f3 / f) * f2);
            i3 = (i7 - i8) / 2;
            i4 = i6;
            i7 = i8;
            i5 = 0;
        }
        final int i9 = i5 + i4;
        final int i10 = i3 + i7;
        if (c38285IEu.A05 == C0RG.A0C) {
            Object objA0W = canvasEditorView.A0W();
            if (objA0W instanceof Layer) {
                ((Layer) objA0W).A09(i4 / f3);
            }
        }
        final MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView = canvasEditorView.A0T;
        if (multimediaEditorScrimOverlayView == null || multimediaEditorScrimOverlayView.getVisibility() != 0) {
            return;
        }
        multimediaEditorScrimOverlayView.post(new Runnable() { // from class: X.Ka4
            public static final String __redex_internal_original_name = "MultimediaEditorView$MultimediaEditorMontageVVPMediaMetadataListener$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                JVN jvn = this;
                int i11 = i5;
                int i12 = i3;
                int i13 = i9;
                int i14 = i10;
                MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView2 = multimediaEditorScrimOverlayView;
                int i15 = i4;
                int i16 = i7;
                CanvasEditorView canvasEditorView2 = jvn.A00;
                Rect rect = canvasEditorView2.A0K;
                rect.set(i11, i12, i13, i14);
                if (!multimediaEditorScrimOverlayView2.A00.equals(rect)) {
                    multimediaEditorScrimOverlayView2.A00.set(rect);
                    multimediaEditorScrimOverlayView2.invalidate();
                }
                C40849JVb c40849JVb = canvasEditorView2.A0B;
                if (c40849JVb != null) {
                    c40849JVb.A00(0, 0, i15, i16);
                }
            }
        });
    }
}
