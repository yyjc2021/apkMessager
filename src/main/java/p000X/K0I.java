package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.messaging.media.editing.MultimediaEditorScrimOverlayView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K0I implements View.OnLayoutChangeListener {
    public final /* synthetic */ C53779Qay A00;

    public K0I(C53779Qay c53779Qay) {
        this.A00 = c53779Qay;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        float f;
        J3D j3d;
        InterfaceC44619Kzd interfaceC44619KzdA0V;
        C174378Ce c174378Ce;
        C24750yX.A0G(view, 0);
        if (view.getVisibility() == 0) {
            C53779Qay c53779Qay = this.A00;
            C52829Pu8 c52829Pu8 = c53779Qay.A09;
            if (c52829Pu8 == null || !((c174378Ce = c52829Pu8.A03.A03) == null || c174378Ce.A00 == 0 || c174378Ce.A01 == 0)) {
                CanvasEditorView canvasEditorView = c53779Qay.A0A;
                if (canvasEditorView.A0V() == null || (interfaceC44619KzdA0V = canvasEditorView.A0V()) == null || !interfaceC44619KzdA0V.BbF()) {
                    C52829Pu8 c52829Pu82 = c53779Qay.A09;
                    float f2 = 1.0f;
                    if (c52829Pu82 != null) {
                        C174378Ce c174378Ce2 = c52829Pu82.A03.A03;
                        f = c174378Ce2 == null ? 0 : c174378Ce2.A01;
                        f2 = c174378Ce2 == null ? 0 : c174378Ce2.A00;
                    } else {
                        f = 1.0f;
                    }
                    float f3 = f / f2;
                    int i9 = i3 - i;
                    int i10 = i4 - i2;
                    int i11 = (int) (i9 / f3);
                    if (i11 <= i10) {
                        j3d = new J3D();
                        j3d.A01 = i9;
                        j3d.A00 = i11;
                    } else {
                        int i12 = (int) (i10 * f3);
                        j3d = new J3D();
                        j3d.A01 = i12;
                        j3d.A00 = i10;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int i13 = j3d.A01;
                    int i14 = j3d.A00;
                    int iA0G = AbstractC36435HSq.A0G(i9, i13, view.getLeft());
                    int iA0G2 = AbstractC36435HSq.A0G(i10, i14, view.getTop());
                    int i15 = iA0G + i13;
                    int i16 = iA0G2 + i14;
                    Rect rect = canvasEditorView.A0K;
                    rect.set(iA0G, iA0G2, i15, i16);
                    MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView = canvasEditorView.A0T;
                    if (multimediaEditorScrimOverlayView != null && !multimediaEditorScrimOverlayView.A00.equals(rect)) {
                        multimediaEditorScrimOverlayView.A00.set(rect);
                        multimediaEditorScrimOverlayView.invalidate();
                    }
                    InterfaceC44619Kzd interfaceC44619KzdA0V2 = canvasEditorView.A0V();
                    if (interfaceC44619KzdA0V2 != null) {
                        interfaceC44619KzdA0V2.BNo().post(new RunnableC43120KYq(canvasEditorView, iA0G, iA0G2, i15, i16));
                    }
                }
            }
        }
    }
}
