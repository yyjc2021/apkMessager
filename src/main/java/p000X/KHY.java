package p000X;

import com.facebook.messaging.media.editing.MultimediaEditorScrimOverlayView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.photos.editing.layer.Layer;

/* loaded from: classes8.dex */
public final class KHY implements InterfaceC76263er {
    public final /* synthetic */ C53779Qay A00;

    public KHY(C53779Qay c53779Qay) {
        this.A00 = c53779Qay;
    }

    @Override // p000X.InterfaceC76263er
    public void C8L() {
        CanvasEditorView canvasEditorView = this.A00.A0A;
        InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
        if (interfaceC44619KzdA0V != null) {
            interfaceC44619KzdA0V.BNo().setVisibility(0);
        }
        MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView = canvasEditorView.A0T;
        if (multimediaEditorScrimOverlayView != null) {
            multimediaEditorScrimOverlayView.setVisibility(8);
        }
    }

    @Override // p000X.InterfaceC76263er
    public void CUX() {
        C53779Qay c53779Qay = this.A00;
        Layer layer = (Layer) c53779Qay.A0A.A0V();
        if (layer == null || !layer.A07()) {
            return;
        }
        CanvasEditorView canvasEditorView = c53779Qay.A0A;
        InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
        if (interfaceC44619KzdA0V != null) {
            interfaceC44619KzdA0V.BNo().setVisibility(8);
        }
        MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView = canvasEditorView.A0T;
        if (multimediaEditorScrimOverlayView != null) {
            multimediaEditorScrimOverlayView.setVisibility(0);
        }
    }
}
